package com.ar.music.app.data.remote

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.net.UnknownHostException
import java.time.Year
import java.util.Collections
import java.util.IdentityHashMap
import java.util.Locale
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.ceil

/**
 * Blocking InnerTube (YouTube Music) client.
 *
 * All public calls perform network I/O on the calling thread, so callers are expected to invoke
 * them from a background dispatcher. Service failures are reported as [MusicException].
 */
@Singleton
class YtMusicClient @Inject constructor(
    private val client: OkHttpClient,
    @dagger.hilt.android.qualifiers.ApplicationContext private val appContext: android.content.Context,
) {

    // ---- The listener's own YouTube Music session (from the sign-in page's cookies) ----------

    private fun sessionPrefs() =
        appContext.getSharedPreferences(PREFS_NAME, android.content.Context.MODE_PRIVATE)

    /** The signed-in cookie header, when the listener has signed in. Never logged. */
    fun sessionCookie(): String? =
        sessionPrefs().getString(KEY_COOKIE, null)?.takeIf { it.isNotBlank() }

    fun saveSessionCookie(cookie: String?) {
        sessionPrefs().edit().apply {
            if (cookie.isNullOrBlank()) remove(KEY_COOKIE) else putString(KEY_COOKIE, cookie)
        }.apply()
    }

    /** Whether a usable session (one carrying an API secret) is held. */
    fun isSignedIn(): Boolean = sapiSid(sessionCookie()) != null

    private fun sapiSid(cookie: String?): String? {
        if (cookie.isNullOrBlank()) return null
        for (part in cookie.split(';')) {
            val eq = part.indexOf('=')
            if (eq <= 0) continue
            val name = part.substring(0, eq).trim()
            val value = part.substring(eq + 1).trim()
            if ((name == "SAPISID" || name == "__Secure-3PAPISID" || name == "__Secure-1PAPISID") &&
                value.isNotEmpty()
            ) {
                return value
            }
        }
        return null
    }

    /** The web player's per-request authorization: SHA-1 of time, API secret and origin. */
    private fun authorizationHeader(cookie: String?): String? {
        val secret = sapiSid(cookie) ?: return null
        val nowSeconds = System.currentTimeMillis() / 1000
        val digest = java.security.MessageDigest.getInstance("SHA-1")
            .digest("$nowSeconds $secret $ORIGIN".toByteArray(Charsets.UTF_8))
        val hex = digest.joinToString("") { "%02x".format(it) }
        return "SAPISIDHASH ${nowSeconds}_$hex"
    }

    private val browseCache = HashMap<String, BrowseEntry>()
    private val latestCache = HashMap<String, CacheEntry<LatestResult>>()
    private val trendingCache = HashMap<String, CacheEntry<TrendingResult>>()

    @Volatile
    private var config: PageConfig? = null

    @Volatile
    private var refusedLanguage: String? = null

    @Volatile
    private var refusedRegion: String? = null

    // ---------------------------------------------------------------- public API

    fun ping(): Boolean {
        val loaded = loadConfig() ?: return false
        config = loaded
        return true
    }

    fun getHome(): List<Shelf> =
        extractShelves(browseCached("home", JSONObject().put("browseId", "FEmusic_home")))

    fun searchSongs(query: String, limit: Int): List<RawTrack> {
        val q = query.trim().take(MAX_QUERY_LENGTH)
        if (q.isEmpty()) return emptyList()

        val payload = JSONObject()
            .put("query", q)
            .put("params", PARAM_SONGS)
        val json = call("search", payload)

        val renderers = ArrayList<JSONObject>()
        jWalk(json) { obj ->
            obj.optJSONObject("musicResponsiveListItemRenderer")?.let { renderers.add(it) }
        }

        val max = limit.coerceIn(1, 40)
        val seen = HashSet<String>()
        val out = ArrayList<RawTrack>()
        for (renderer in renderers) {
            val track = normalizeItem(renderer) ?: continue
            if (seen.add(track.videoId)) {
                out.add(track)
                if (out.size >= max) break
            }
        }
        return out
    }

    fun searchSuggestions(query: String): List<String> {
        val input = query.trim().take(MAX_SUGGESTION_INPUT_LENGTH)
        if (input.isEmpty()) return emptyList()

        val json = call("music/get_search_suggestions", JSONObject().put("input", input))
        val out = ArrayList<String>()
        jWalk(json) { obj ->
            val renderer = obj.optJSONObject("searchSuggestionRenderer") ?: return@jWalk
            val runs = renderer.optJSONObject("suggestion")
                ?.optJSONArray("runs")
                ?.objects()
                ?: return@jWalk
            val suggestion = runsText(runs).trim()
            if (suggestion.isNotEmpty() && !out.contains(suggestion)) {
                out.add(suggestion)
            }
        }
        return out.take(MAX_SUGGESTIONS)
    }

    /** The watch-next list: a song's details, the queue that follows it, its lyrics and related tabs. */
    fun next(videoId: String?, playlistId: String?, params: String? = null): JSONObject {
        val payload = JSONObject()
        if (videoId != null) payload.put("videoId", videoId)
        if (playlistId != null) payload.put("playlistId", playlistId)
        if (params != null) payload.put("params", params)
        payload.put("isAudioOnly", true)
        payload.put("enablePersistentPlaylistPanel", true)
        return call("next", payload)
    }

    /** Songs by their ids, as a queue takes them in. */
    fun queue(videoIds: List<String>): JSONObject {
        val payload = JSONObject()
        val array = JSONArray()
        videoIds.forEach { array.put(it) }
        payload.put("videoIds", array)
        return call("music/get_queue", payload)
    }

    fun like(videoId: String, liked: Boolean) {
        val payload = JSONObject().put("target", JSONObject().put("videoId", videoId))
        call(if (liked) "like/like" else "like/removelike", payload, auth = true)
    }

    fun accountMenu(): JSONObject = call("account/account_menu", JSONObject(), auth = true)

    /** Every song the account has liked (the "LM" playlist), most recent first. Signed in only. */
    fun likedSongs(): List<RawTrack> {
        val json = call("browse", JSONObject().put("browseId", "LM"), auth = true)
        return shelfTracks(extractShelves(json))
    }

    /** The signed-in account's display name, when the menu answer carries one. */
    fun accountName(): String? {
        if (!isSignedIn()) return null
        val json = runCatching { accountMenu() }.getOrNull() ?: return null
        var found: String? = null
        jWalk(json) { obj ->
            if (found == null) {
                val name = obj.optString("accountName").trim()
                if (name.isNotEmpty()) found = name
            }
        }
        return found
    }

    /** A new playlist in the signed-in account, as YouTube Music's own page makes one. */
    fun createPlaylist(title: String, description: String?, privacy: String, videoIds: List<String>): JSONObject {
        val payload = JSONObject()
            .put("title", title)
            .put("description", description.orEmpty())
            .put("privacyStatus", privacy)
        if (videoIds.isNotEmpty()) {
            val array = JSONArray()
            videoIds.forEach { array.put(it) }
            payload.put("videoIds", array)
        }
        return call("playlist/create", payload, auth = true)
    }

    /** Changes to one of the account's playlists ([playlistId] without "VL"), as the page editor sends them. */
    fun editPlaylist(playlistId: String, actions: List<JSONObject>) {
        val payload = JSONObject().put("playlistId", playlistId)
        val array = JSONArray()
        actions.forEach { array.put(it) }
        payload.put("actions", array)
        call("browse/edit_playlist", payload, auth = true)
    }

    fun deletePlaylist(playlistId: String) {
        call("playlist/delete", JSONObject().put("playlistId", playlistId), auth = true)
    }

    /**
     * What follows a song, as the service's own watch-next list reads it (AETHER's `upNext`):
     * the panel beside the song — its radio when no playlist is named, or the playlist from
     * where the song sits in it. Each song carries its own watch context onward.
     */
    fun upNext(videoId: String?, playlistId: String?, params: String?): List<RawTrack> {
        val json = next(videoId, playlistId, params)
        var panel: JSONObject? = null
        jWalk(json) { obj ->
            if (panel == null) {
                obj.optJSONObject("playlistPanelRenderer")?.let { panel = it }
            }
        }
        val contents = panel?.optJSONArray("contents") ?: return emptyList()
        val out = ArrayList<RawTrack>()
        for (item in contents.objects()) {
            val renderer = item.optJSONObject("playlistPanelVideoRenderer")
                ?: item.optJSONObject("playlistPanelVideoWrapperRenderer")
                    ?.optJSONObject("primaryRenderer")
                    ?.optJSONObject("playlistPanelVideoRenderer")
                ?: continue
            parsePanelItem(renderer)?.let { out.add(it) }
        }
        return out
    }

    /** One row of the watch-next panel: title, byline artists/album, length and watch context. */
    private fun parsePanelItem(r: JSONObject): RawTrack? {
        val watch = r.optJSONObject("navigationEndpoint")?.optJSONObject("watchEndpoint")
        val videoId = r.text("videoId").ifEmpty { watch?.text("videoId").orEmpty() }
        val title = textOf(r.optJSONObject("title")).trim()
        if (title.isEmpty() || videoId.isEmpty()) return null

        val byline = r.optJSONObject("longBylineText")?.optJSONArray("runs")?.objects()
            ?.takeIf { it.isNotEmpty() }
            ?: r.optJSONObject("shortBylineText")?.optJSONArray("runs")?.objects()
            ?: emptyList()
        val refs = refsFromRuns(byline)
        val segments = splitSegments(byline)
        val artistNames = refs.artists.map { it.name }.filter { it.isNotEmpty() }
        val artistLine = if (artistNames.isNotEmpty()) {
            artistNames.joinToString(", ")
        } else {
            segments.firstOrNull() ?: "Unknown artist"
        }
        var albumTitle = refs.album?.title?.takeIf { it.isNotBlank() } ?: "Single"
        if (albumTitle == "Single") {
            for (index in 1 until segments.size) {
                val segment = segments[index]
                if (!CLOCK_SEGMENT_RE.matches(segment) && !YEAR_RE.matches(segment)) {
                    albumTitle = segment
                    break
                }
            }
        }
        val playlistId = watch?.text("playlistId")?.takeIf { it.isNotEmpty() }
        val playParams = watch?.text("params")?.takeIf { it.isNotEmpty() }
        return RawTrack(
            videoId = videoId,
            title = title,
            artists = if (artistNames.isNotEmpty()) artistNames else splitArtists(artistLine),
            artistLine = artistLine,
            albumTitle = albumTitle,
            durationSec = parseClock(r.optJSONObject("lengthText")?.let { textOf(it) }),
            artworkUrl = pickThumb(r),
            explicit = explicitOf(r),
            mood = "normal",
            playPlaylistId = playlistId,
            playParams = playParams,
        )
    }

    /** A text object as the service writes it: `simpleText`, or its runs joined. */
    private fun textOf(obj: JSONObject?): String {
        if (obj == null) return ""
        val simple = obj.text("simpleText")
        if (simple.isNotEmpty()) return simple
        return runsText(obj.optJSONArray("runs")?.objects() ?: emptyList())
    }

    /** The playlist (and starting params) a list row's song is watched within, when it says. */
    private fun watchContextOf(renderer: JSONObject, vararg runsLists: List<JSONObject>): Pair<String?, String?> {
        val itemData = renderer.optJSONObject("playlistItemData")
        val watch = renderer.optJSONObject("navigationEndpoint")?.optJSONObject("watchEndpoint")
        var playlistId = (itemData?.text("playlistId").orEmpty())
            .ifEmpty { watch?.text("playlistId").orEmpty() }
            .takeIf { it.isNotEmpty() }
        var playParams = watch?.text("params")?.takeIf { it.isNotEmpty() }
        if (playlistId == null || playParams == null) {
            for (runs in runsLists) {
                for (run in runs) {
                    val endpoint = run.optJSONObject("navigationEndpoint")?.optJSONObject("watchEndpoint") ?: continue
                    if (playlistId == null) {
                        playlistId = endpoint.text("playlistId").takeIf { it.isNotEmpty() }
                    }
                    if (playParams == null) {
                        playParams = endpoint.text("params").takeIf { it.isNotEmpty() }
                    }
                    if (playlistId != null && playParams != null) break
                }
                if (playlistId != null && playParams != null) break
            }
        }
        return playlistId to playParams
    }

    /**
     * Loads a playlist/album page. When [isArtist] is true the browse id is normalised so that it
     * starts with `VL` (needed for channel-style playlist browse ids).
     */
    fun getCollection(browseId: String, isArtist: Boolean): CollectionPage {
        var id = browseId.trim()
        if (!BROWSE_ID_RE.matches(id)) {
            throw MusicException(kind = "not_found", message = "Invalid browse id.")
        }
        if (isArtist) {
            id = "VL" + id.removePrefix("VL")
        }
        val json = browseCached("collection|$id", JSONObject().put("browseId", id))
        val shelves = extractShelves(json)
        return CollectionPage(
            browseId = id,
            header = headerInfo(json),
            shelves = shelves,
            tracks = shelfTracks(shelves),
        )
    }

    fun getArtist(browseId: String): ArtistPage {
        val id = browseId.trim()
        if (!BROWSE_ID_RE.matches(id)) {
            throw MusicException(kind = "not_found", message = "Invalid browse id.")
        }
        val json = browseCached("artist|$id", JSONObject().put("browseId", id))
        val shelves = extractShelves(json)
        val header = headerInfo(json)

        val allItems = ArrayList<ShelfItem>()
        for (shelf in shelves) {
            allItems.addAll(shelf.items)
        }

        val seenVideos = HashSet<String>()
        val uniqueSongs = ArrayList<RawTrack>()
        for (item in allItems) {
            if (item is ShelfItem.Song) {
                val track = item.track
                if (seenVideos.add(track.videoId)) {
                    uniqueSongs.add(track)
                }
            }
        }
        val topSongs = uniqueSongs.take(MAX_ARTIST_TOP_SONGS)

        val albums = ArrayList<BrowseCard>()
        for (item in allItems) {
            if (item is ShelfItem.Card && item.card.kind == "album") {
                albums.add(item.card)
            }
        }

        return ArtistPage(
            browseId = id,
            header = header,
            shelves = shelves,
            topSongs = topSongs,
            albums = albums,
        )
    }

    fun getBrowseShelves(browseId: String, params: String): List<Shelf> {
        val payload = JSONObject().put("browseId", browseId)
        if (params.isNotEmpty()) {
            formDataFor(params)?.let { payload.put("formData", it) }
        }
        return extractShelves(browseCached("$browseId|$params", payload))
    }

    fun getCharts(country: String): List<Shelf> {
        val region = if (REGION_ONLY_RE.matches(country)) {
            country.uppercase(Locale.ROOT)
        } else {
            null
        }
        val payload = JSONObject().put("browseId", "FEmusic_charts")
        if (region != null) {
            payload.put(
                "formData",
                JSONObject().put("selectedValues", JSONArray().put(region)),
            )
        }
        return extractShelves(browseCached("charts|${region.orEmpty()}", payload))
    }

    fun getLatestSongs(limit: Int): LatestResult {
        val max = limit.coerceIn(1, 24)
        val year = Year.now().value
        val cacheKey = "latest|$year|$max"
        synchronized(latestCache) {
            val hit = latestCache[cacheKey]
            if (hit != null && System.currentTimeMillis() - hit.at < RADIO_SEARCH_TTL_MS) {
                return hit.value
            }

            val queries = listOf(
                "latest songs $year",
                "new songs $year",
                "new music $year",
            )
            val lists = queries.map { query ->
                try {
                    searchSongs(query, max + 4)
                } catch (_: Throwable) {
                    emptyList()
                }
            }

            val sharedSize = lists.minOfOrNull { it.size } ?: 0
            val combined = ArrayList<RawTrack>()
            val seen = HashSet<String>()
            for (index in 0 until sharedSize) {
                for (list in lists) {
                    val track = list.getOrNull(index) ?: continue
                    if (track.videoId.isNotEmpty() &&
                        !seen.contains(track.videoId) &&
                        playableLength(track)
                    ) {
                        seen.add(track.videoId)
                        combined.add(track)
                    }
                }
            }

            val result = LatestResult(
                year = year,
                tracks = pickDiverse(combined.shuffled(), max),
            )
            latestCache[cacheKey] = CacheEntry(System.currentTimeMillis(), result)
            return result
        }
    }

    fun getNewReleases(): Pair<List<BrowseCard>, List<RawTrack>> {
        val albumsJson = browseCached(
            "new-albums",
            JSONObject().put("browseId", "FEmusic_new_releases_albums"),
        )
        val videosJson = browseCached(
            "new-videos",
            JSONObject().put("browseId", "FEmusic_new_releases_videos"),
        )

        val albums = ArrayList<BrowseCard>()
        val seenAlbums = HashSet<String>()
        for (shelf in extractShelves(albumsJson)) {
            for (item in shelf.items) {
                val card = (item as? ShelfItem.Card)?.card ?: continue
                if (card.kind == "album" && seenAlbums.add(card.browseId)) {
                    albums.add(card)
                }
            }
        }

        val songs = ArrayList<RawTrack>()
        for (shelf in extractShelves(videosJson)) {
            for (item in shelf.items) {
                if (item is ShelfItem.Song) {
                    songs.add(item.track)
                }
            }
        }
        return albums to songs
    }

    fun getRadioTracks(mood: String, limit: Int, exclude: Set<String>): RadioResult {
        val moodId = if (MOOD_CATEGORY_TITLES.containsKey(mood)) mood else "normal"
        val max = limit.coerceIn(1, 30)
        val excluded = exclude
            .map { it.trim().removePrefix("ytm-") }
            .filter { it.isNotEmpty() }
            .toSet()

        val playlists = ArrayList<PlaylistRef>()
        val categories = MOOD_CATEGORY_TITLES[moodId] ?: emptyList()
        for (category in categories) {
            try {
                playlists.addAll(getCategoryPlaylists(category))
            } catch (_: Throwable) {
            }
        }
        if (playlists.isEmpty()) {
            try {
                playlists.addAll(getChartPlaylists())
            } catch (_: Throwable) {
            }
        }

        val uniqueSeen = HashSet<String>()
        val unique = ArrayList<PlaylistRef>()
        for (playlist in playlists) {
            if (uniqueSeen.add(playlist.browseId)) {
                unique.add(playlist)
            }
        }
        val shuffled = unique.shuffled()
        if (shuffled.isEmpty()) {
            return RadioResult(mood = moodId, tracks = emptyList())
        }

        val tracks = ArrayList<RawTrack>()
        val seenVideos = HashSet<String>()
        val maxCollections = minOf(
            shuffled.size,
            minOf(maxOf(2, ceil(max / 8.0).toInt() + 1), 6),
        )
        var fetched = 0
        var index = 0
        while (index < shuffled.size && fetched < maxCollections) {
            val batch = shuffled.subList(index, minOf(index + 2, shuffled.size))
            val pages = ArrayList<CollectionPage?>()
            for (ref in batch) {
                val page = try {
                    getCollection(ref.browseId, true)
                } catch (_: Throwable) {
                    null
                }
                pages.add(page)
            }
            for (page in pages) {
                if (page == null) continue
                fetched++
                for (track in page.tracks) {
                    if (track.videoId.isNotEmpty() &&
                        !seenVideos.contains(track.videoId) &&
                        !excluded.contains(track.videoId) &&
                        playableLength(track)
                    ) {
                        seenVideos.add(track.videoId)
                        tracks.add(track.copy(mood = moodId))
                    }
                }
            }

            val distinctArtists = tracks.map { primaryArtistKey(it) }.toSet().size
            val threshold = max * 2
            if (distinctArtists >= threshold && tracks.size >= threshold) {
                return RadioResult(
                    mood = moodId,
                    tracks = pickDiverse(tracks.shuffled(), max),
                )
            }
            index += 2
        }

        return RadioResult(mood = moodId, tracks = pickDiverse(tracks.shuffled(), max))
    }

    fun getRecommendations(
        moods: List<String>,
        artists: List<String>,
        exclude: List<String>,
        limit: Int,
    ): List<RawTrack> {
        val max = limit.coerceIn(1, 30)
        val excluded = exclude
            .map { it.trim().removePrefix("ytm-") }
            .filter { it.isNotEmpty() }
            .toSet()

        val moodIds = moods
            .map { it.trim().lowercase(Locale.ROOT) }
            .filter { MOOD_CATEGORY_TITLES.containsKey(it) }
            .distinct()
            .take(2)

        val artistNames = artists
            .distinct()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .take(2)

        val perMood = if (moodIds.isNotEmpty()) {
            maxOf(5, ceil(max * 0.72 / moodIds.size).toInt())
        } else {
            0
        }

        val radioLists = moodIds.map { moodId ->
            try {
                getRadioTracks(moodId, perMood + 2, excluded).tracks
            } catch (_: Throwable) {
                emptyList()
            }
        }

        val searchLists = artistNames.map { artist ->
            try {
                val lowerArtist = artist.lowercase(Locale.ROOT)
                val matches = ArrayList<RawTrack>()
                for (track in searchSongs("$artist songs", 8)) {
                    val artistLineMatch = track.artistLine
                        .lowercase(Locale.ROOT)
                        .contains(lowerArtist)
                    val artistMatch = track.artists.any { name ->
                        name.lowercase(Locale.ROOT).contains(lowerArtist)
                    }
                    if (artistLineMatch || artistMatch) {
                        matches.add(track)
                        break
                    }
                }
                matches
            } catch (_: Throwable) {
                emptyList()
            }
        }

        val radioFlat = ArrayList<RawTrack>()
        val minRadio = radioLists.minOfOrNull { it.size } ?: 0
        for (index in 0 until minRadio) {
            for (list in radioLists) {
                list.getOrNull(index)?.let { radioFlat.add(it) }
            }
        }

        val searchFlat = ArrayList<RawTrack>()
        val minSearch = searchLists.minOfOrNull { it.size } ?: 0
        for (index in 0 until minSearch) {
            for (list in searchLists) {
                list.getOrNull(index)?.let { searchFlat.add(it) }
            }
        }

        val merged = ArrayList<RawTrack>()
        var radioIndex = 0
        var searchIndex = 0
        while (radioIndex < radioFlat.size || searchIndex < searchFlat.size) {
            var added = 0
            while (added < 2 && radioIndex < radioFlat.size) {
                merged.add(radioFlat[radioIndex])
                radioIndex++
                added++
            }
            if (searchIndex < searchFlat.size) {
                merged.add(searchFlat[searchIndex])
                searchIndex++
            }
        }

        val seen = HashSet<String>()
        val filtered = ArrayList<RawTrack>()
        for (track in merged) {
            if (track.videoId.isNotEmpty() &&
                !excluded.contains(track.videoId) &&
                seen.add(track.videoId) &&
                playableLength(track)
            ) {
                filtered.add(track)
            }
        }
        return pickDiverse(filtered, max)
    }

    fun getTrendingSongs(limit: Int): TrendingResult {
        val max = limit.coerceIn(1, 24)
        val cacheKey = "trending|$max"
        synchronized(trendingCache) {
            val hit = trendingCache[cacheKey]
            if (hit != null && System.currentTimeMillis() - hit.at < TRENDING_TTL_MS) {
                return hit.value
            }

            val charts = try {
                getChartPlaylists()
            } catch (_: Throwable) {
                emptyList()
            }
            for (ref in charts.take(MAX_TRENDING_CHARTS)) {
                try {
                    val page = getCollection(ref.browseId, true)
                    val seen = HashSet<String>()
                    val tracks = ArrayList<RawTrack>()
                    for (track in page.tracks) {
                        if (track.videoId.isNotEmpty() &&
                            !seen.contains(track.videoId) &&
                            playableLength(track)
                        ) {
                            seen.add(track.videoId)
                            tracks.add(track)
                            if (tracks.size >= max) break
                        }
                    }
                    if (tracks.isNotEmpty()) {
                        val result = TrendingResult(
                            chartTitle = ref.title.ifEmpty { "Popular right now" },
                            tracks = tracks,
                        )
                        trendingCache[cacheKey] = CacheEntry(System.currentTimeMillis(), result)
                        return result
                    }
                } catch (_: Exception) {
                }
            }

            val radio = try {
                getRadioTracks("normal", max, emptySet())
            } catch (_: Throwable) {
                null
            }
            val result = TrendingResult(
                chartTitle = "Popular right now",
                tracks = radio?.tracks ?: emptyList(),
            )
            trendingCache[cacheKey] = CacheEntry(System.currentTimeMillis(), result)
            return result
        }
    }

    // ---------------------------------------------------------------- transport

    private fun attempt(endpoint: String, payload: JSONObject, hl: String, gl: String, auth: Boolean = false): Attempt {
        val cfg = pageConfig()
        val clientInfo = JSONObject()
            .put("clientName", CLIENT_NAME)
            .put("clientVersion", cfg.version)
            .put("hl", hl)
            .put("gl", gl)
        cfg.visitor?.let { clientInfo.put("visitorData", it) }
        val context = JSONObject()
            .put("client", clientInfo)
            .put("user", JSONObject())
        val body = JSONObject().put("context", context)
        val keys = payload.keys()
        while (keys.hasNext()) {
            val key = keys.next()
            body.put(key, payload.get(key))
        }

        val builder = Request.Builder()
            .url(API + endpoint + "?prettyPrint=false")
            .post(body.toString().toRequestBody(JSON_MEDIA_TYPE))
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .header("Accept-Language", hl)
            .header("User-Agent", UA)
            .header("Origin", ORIGIN)
            .header("X-Origin", ORIGIN)
            .header("Referer", "https://music.youtube.com/")
            .header("X-Youtube-Client-Name", CLIENT_ID)
            .header("X-Youtube-Client-Version", cfg.version)
        cfg.visitor?.let { builder.header("X-Goog-Visitor-Id", it) }
        if (auth) {
            val cookie = sessionCookie()
            if (cookie != null) {
                builder.header("Cookie", cookie)
                builder.header("X-Goog-AuthUser", "0")
                authorizationHeader(cookie)?.let { builder.header("Authorization", it) }
            }
        }

        val call = client.newCall(builder.build())
        call.timeout().timeout(REQUEST_TIMEOUT_SECONDS, TimeUnit.SECONDS)
        try {
            return call.execute().use { response ->
                when {
                    response.code == 400 -> Attempt.Stale
                    response.code == 429 -> {
                        val retryAfter = response.header("Retry-After")?.toDoubleOrNull()
                        val retryAfterMs = if (retryAfter != null &&
                            !retryAfter.isInfinite() &&
                            !retryAfter.isNaN()
                        ) {
                            (retryAfter * 1000.0).toLong()
                        } else {
                            null
                        }
                        throw MusicException(
                            kind = "rate_limited",
                            retryAfterMs = retryAfterMs,
                            message = "The music service is rate-limiting requests.",
                        )
                    }
                    !response.isSuccessful -> throw MusicException(
                        kind = "server",
                        status = response.code,
                        message = "The music service answered ${response.code}",
                    )
                    else -> try {
                        Attempt.Json(JSONObject(response.body?.string().orEmpty()))
                    } catch (_: Exception) {
                        throw MusicException(
                            kind = "server",
                            message = "The music service returned an unreadable answer.",
                        )
                    }
                }
            }
        } catch (_: UnknownHostException) {
            throw MusicException(kind = "offline", message = "The music service is unreachable.")
        } catch (_: IOException) {
            throw MusicException(kind = "network", message = "The music service could not be reached.")
        }
    }

    private fun call(endpoint: String, payload: JSONObject, auth: Boolean = false): JSONObject {
        val first = attempt(endpoint, payload, languageOf(), regionOf(pageConfig()), auth)
        if (first is Attempt.Json) return first.json

        config = null
        val cfg = pageConfig()
        var language = languageOf()
        var region = regionOf(cfg)

        val second = attempt(endpoint, payload, language, region, auth)
        if (second is Attempt.Json) return second.json

        if (language != "en") {
            val english = attempt(endpoint, payload, "en", region, auth)
            if (english is Attempt.Json) {
                refusedLanguage = language
                return english.json
            }
            language = "en"
        }

        if (region != "US") {
            val american = attempt(endpoint, payload, language, "US", auth)
            if (american is Attempt.Json) {
                refusedRegion = regionOf(cfg)
                return american.json
            }
        }

        throw MusicException(kind = "server", message = "The music service refused the request.")
    }

    private fun browseCached(key: String, payload: JSONObject): JSONObject {
        val now = System.currentTimeMillis()
        synchronized(browseCache) {
            val hit = browseCache[key]
            if (hit != null && now - hit.at < BROWSE_TTL_MS) {
                return hit.json
            }
            val json = call("browse", payload)
            synchronized(browseCache) {
                if (browseCache.size > MAX_BROWSE_CACHE) {
                    val staleKeys = browseCache.entries
                        .sortedBy { it.value.at }
                        .take(BROWSE_CACHE_TRIM)
                        .map { it.key }
                    for (staleKey in staleKeys) {
                        browseCache.remove(staleKey)
                    }
                }
                browseCache[key] = BrowseEntry(json, System.currentTimeMillis())
            }
            return json
        }
    }

    private fun loadConfig(): PageConfig? {
        return try {
            val request = Request.Builder()
                .url("https://music.youtube.com/")
                .header("User-Agent", UA)
                .header("Accept-Language", "en-US,en;q=0.9")
                .get()
                .build()
            val call = client.newCall(request)
            call.timeout().timeout(CONFIG_TIMEOUT_SECONDS, TimeUnit.SECONDS)
            call.execute().use { response ->
                if (!response.isSuccessful) return@use null
                val html = response.body?.string().orEmpty()
                val version = VERSION_RE.find(html)?.groupValues?.get(1) ?: return@use null
                val visitor = VISITOR_RE.find(html)
                    ?.groupValues
                    ?.get(1)
                    ?.takeIf { it.isNotEmpty() }
                val region = REGION_RE.find(html)?.groupValues?.get(1).orEmpty()
                PageConfig(
                    version = version,
                    visitor = visitor,
                    region = cleanRegion(region),
                    loadedAt = System.currentTimeMillis(),
                )
            }
        } catch (_: Exception) {
            null
        }
    }

    private fun pageConfig(): PageConfig {
        val current = config
        if (current != null && System.currentTimeMillis() - current.loadedAt < CONFIG_TTL_MS) {
            return current
        }
        val loaded = loadConfig() ?: PageConfig(
            version = FALLBACK_CLIENT_VERSION,
            visitor = null,
            region = "",
            loadedAt = System.currentTimeMillis() - FALLBACK_CONFIG_AGE_MS,
        )
        config = loaded
        return loaded
    }

    private fun languageOf(): String = "en"

    private fun regionOf(cfg: PageConfig): String {
        val region = cfg.region.ifEmpty { "US" }
        return if (region == refusedRegion) "US" else region
    }

    private fun cleanRegion(value: String): String {
        if (!REGION_ONLY_RE.matches(value)) return ""
        return value.uppercase(Locale.ROOT)
    }

    private fun formDataFor(value: String): JSONObject? {
        if (!REGION_ONLY_RE.matches(value)) return null
        return JSONObject().put(
            "selectedValues",
            JSONArray().put(value.uppercase(Locale.ROOT)),
        )
    }

    // ---------------------------------------------------------------- browse parsing

    private fun extractShelves(root: JSONObject): List<Shelf> {
        val sections = ArrayList<JSONObject>()
        jWalk(root) { obj ->
            val section = obj.optJSONObject("sectionListRenderer")
            if (section != null && section.optJSONArray("contents") != null) {
                sections.add(section)
            }
        }

        val shelves = ArrayList<Shelf>()
        val seen = Collections.newSetFromMap(IdentityHashMap<JSONObject, Boolean>())
        for (section in sections) {
            if (!seen.add(section)) continue
            val contents = section.optJSONArray("contents")?.objects() ?: emptyList()
            for (content in contents) {
                val items = extractBrowseItems(content)
                if (items.first.isNotEmpty() || items.second.isNotEmpty()) {
                    shelves.add(
                        Shelf(
                            title = shelfTitle(content),
                            items = buildShelfItems(items.first, items.second),
                        ),
                    )
                }
            }
        }

        if (shelves.isEmpty()) {
            val items = extractBrowseItems(root)
            if (items.first.isNotEmpty() || items.second.isNotEmpty()) {
                shelves.add(Shelf(title = "", items = buildShelfItems(items.first, items.second)))
            }
        }
        return shelves
    }

    private fun buildShelfItems(
        songs: List<RawTrack>,
        cards: List<BrowseCard>,
    ): List<ShelfItem> {
        val items = ArrayList<ShelfItem>(songs.size + cards.size)
        songs.forEach { items.add(ShelfItem.Song(it)) }
        cards.forEach { items.add(ShelfItem.Card(it)) }
        return items
    }

    private fun extractBrowseItems(root: JSONObject): Pair<List<RawTrack>, List<BrowseCard>> {
        val songs = ArrayList<RawTrack>()
        val cards = ArrayList<BrowseCard>()
        val seenVideos = HashSet<String>()
        val seenCards = HashSet<String>()

        jWalk(root) { obj ->
            obj.optJSONObject("musicResponsiveListItemRenderer")?.let { renderer ->
                val song = parseBrowseSong(renderer)
                if (song != null && seenVideos.add(song.videoId)) {
                    songs.add(song)
                }
            }
            obj.optJSONObject("musicTwoRowItemRenderer")?.let { renderer ->
                val card = parseBrowseCard(renderer)
                if (card != null && seenCards.add("${card.kind}:${card.browseId}")) {
                    cards.add(card)
                }
            }
        }
        return songs to cards
    }

    private fun shelfTitle(container: JSONObject): String {
        val carouselTitle = container.optJSONObject("musicCarouselShelfRenderer")
            ?.optJSONObject("header")
            ?.optJSONObject("title")
        val shelfTitle = container.optJSONObject("musicShelfRenderer")
            ?.optJSONObject("title")
        val gridTitle = container.optJSONObject("gridRenderer")
            ?.optJSONObject("header")
            ?.optJSONObject("gridHeaderRenderer")
            ?.optJSONObject("title")

        val carouselText = runsText(carouselTitle?.optJSONArray("runs")?.objects() ?: emptyList()).trim()
        if (carouselText.isNotEmpty()) return carouselText

        val shelfText = runsText(shelfTitle?.optJSONArray("runs")?.objects() ?: emptyList()).trim()
        if (shelfText.isNotEmpty()) return shelfText

        return runsText(gridTitle?.optJSONArray("runs")?.objects() ?: emptyList()).trim()
    }

    private fun shelfTracks(shelves: List<Shelf>): List<RawTrack> {
        val tracks = ArrayList<RawTrack>()
        for (shelf in shelves) {
            for (item in shelf.items) {
                if (item is ShelfItem.Song) {
                    tracks.add(item.track)
                }
            }
        }
        return tracks
    }

    private fun headerInfo(root: JSONObject): HeaderInfo? {
        val header = findRenderer(root, "musicResponsiveHeaderRenderer")
            ?: findRenderer(root, "musicDetailHeaderRenderer")
            ?: return null

        val titleRuns = header.optJSONObject("title")
            ?.optJSONArray("runs")
            ?.objects()
            ?: emptyList()
        val title = runsText(titleRuns).trim()

        val subtitleRuns = header.optJSONObject("subtitle")
            ?.optJSONArray("runs")
            ?.objects()
            ?: emptyList()
        val refs = refsFromRuns(subtitleRuns)
        val segments = splitSegments(subtitleRuns)
        val yearText = segments.firstOrNull { YEAR_RE.matches(it) }

        val artistLine = if (refs.artists.isEmpty()) {
            segments.filter { it != yearText }.joinToString(" • ")
        } else {
            refs.artists.joinToString(", ") { it.name }
        }

        return HeaderInfo(
            title = title,
            subtitle = runsText(subtitleRuns).trim(),
            artistLine = artistLine,
            artists = refs.artists.map { it.name },
            artworkUrl = pickThumb(header),
            year = yearText?.toIntOrNull(),
        )
    }

    private fun findRenderer(root: JSONObject, key: String): JSONObject? {
        var found: JSONObject? = null
        jWalk(root) { obj ->
            if (found == null) {
                found = obj.optJSONObject(key)
            }
        }
        return found
    }

    private fun normalizeItem(renderer: JSONObject): RawTrack? {
        val flexColumns = renderer.optJSONArray("flexColumns")
        val col0 = runsOfColumn(jObjAt(flexColumns, 0))
        val col1 = runsOfColumn(jObjAt(flexColumns, 1))
        val title = runsText(col0).trim()

        val videoId = renderer.optJSONObject("playlistItemData")
            ?.text("videoId")
            ?.takeIf { it.isNotEmpty() }
            ?: firstWatchVideoId(col0)
            ?: firstWatchVideoId(col1)
        if (title.isEmpty() || videoId.isNullOrEmpty()) return null

        val rawSegments = mutableListOf("")
        for (run in col1) {
            val raw = run.text("text")
            if (raw.trim() == "•") {
                rawSegments.add("")
            } else {
                val last = rawSegments.lastIndex
                rawSegments[last] = rawSegments[last] + raw
            }
        }
        val segments = rawSegments.map { it.trim() }.filter { it.isNotEmpty() }
        val artistLine = segments.firstOrNull() ?: "Unknown artist"

        var albumTitle = "Single"
        var clock = 0
        for (index in 1 until segments.size) {
            val segment = segments[index]
            if (CLOCK_SEGMENT_RE.matches(segment)) {
                clock = parseClock(segment)
            } else if (albumTitle.isEmpty() || albumTitle == "Single") {
                albumTitle = segment
            }
        }

        val playsText = runsText(runsOfColumn(jObjAt(flexColumns, 2))).trim()
        val (playPlaylistId, playParams) = watchContextOf(renderer, col0, col1)
        return RawTrack(
            videoId = videoId,
            title = title,
            artists = splitArtists(artistLine),
            artistLine = artistLine,
            albumTitle = albumTitle,
            durationSec = clock,
            artworkUrl = pickThumb(renderer),
            plays = playsText.takeIf { PLAYS_RE.containsMatchIn(it) },
            explicit = explicitOf(renderer),
            mood = "normal",
            playPlaylistId = playPlaylistId,
            playParams = playParams,
        )
    }

    private fun parseBrowseCard(renderer: JSONObject): BrowseCard? {
        val titleRuns = renderer.optJSONObject("title")
            ?.optJSONArray("runs")
            ?.objects()
            ?: emptyList()
        val title = runsText(titleRuns).trim()

        var nav = renderer.optJSONObject("navigationEndpoint")
        if (nav == null) {
            for (run in titleRuns) {
                nav = run.optJSONObject("navigationEndpoint")
                if (nav != null) break
            }
        }
        val browseId = nav
            ?.optJSONObject("browseEndpoint")
            ?.text("browseId")
            ?.takeUnless { it.isNullOrEmpty() }
        if (title.isEmpty() || browseId == null || browseId.startsWith("FEmusic")) return null

        val subtitleRuns = renderer.optJSONObject("subtitle")
            ?.optJSONArray("runs")
            ?.objects()
            ?: emptyList()
        val refs = refsFromRuns(subtitleRuns)
        var segments = splitSegments(subtitleRuns)
        val typeLabel = segments.firstOrNull()?.takeIf { it in TYPE_LABELS }
        if (typeLabel != null) {
            segments = segments.drop(1)
        }
        val yearText = segments.firstOrNull { YEAR_RE.matches(it) }
        val year = yearText?.toIntOrNull()

        val kind = when {
            browseId.startsWith("MPRE") -> "album"
            browseId.startsWith("VL") || browseId.startsWith("OLAK") -> "playlist"
            browseId.startsWith("UC") -> "artist"
            typeLabel == "Album" || typeLabel == "Single" || typeLabel == "EP" -> "album"
            typeLabel == "Playlist" -> "playlist"
            typeLabel == "Artist" || typeLabel == "Profile" -> "artist"
            else -> null
        } ?: return null

        val artistLine = if (refs.artists.isEmpty()) {
            segments.filter { it != yearText }
                .joinToString(" • ")
                .ifEmpty { "Unknown artist" }
        } else {
            refs.artists.joinToString(", ") { it.name }
        }

        val label = typeLabel ?: when (kind) {
            "album" -> "Album"
            "playlist" -> "Playlist"
            else -> "Artist"
        }

        val thumbnailRenderer = renderer.optJSONObject("thumbnailRenderer")
        val artworkUrl = if (thumbnailRenderer != null) {
            pickThumb(JSONObject().put("thumbnail", thumbnailRenderer))
        } else {
            null
        }

        return BrowseCard(
            browseId = browseId,
            kind = kind,
            title = title,
            label = label,
            artworkUrl = artworkUrl,
            artistLine = artistLine,
            artists = refs.artists.map { it.name },
            year = year,
            explicit = explicitOf(renderer),
        )
    }

    private fun parseBrowseSong(renderer: JSONObject): RawTrack? {
        val flexColumns = renderer.optJSONArray("flexColumns")
        val col0 = runsOfColumn(jObjAt(flexColumns, 0))
        val col1 = runsOfColumn(jObjAt(flexColumns, 1))
        val col2 = runsOfColumn(jObjAt(flexColumns, 2))
        val title = runsText(col0).trim()

        val fromPlaylist = renderer.optJSONObject("playlistItemData")
            ?.text("videoId")
            ?.takeIf { it.isNotEmpty() }
        val fromOverlay = renderer.optJSONObject("overlay")
            ?.optJSONObject("musicItemThumbnailOverlayRenderer")
            ?.optJSONObject("content")
            ?.optJSONObject("musicPlayButtonRenderer")
            ?.optJSONObject("playNavigationEndpoint")
            ?.optJSONObject("watchEndpoint")
            ?.text("videoId")
            ?.takeIf { it.isNotEmpty() }
        val videoId = fromPlaylist
            ?: fromOverlay
            ?: firstWatchVideoId(col0)
            ?: firstWatchVideoId(col1)
        if (title.isEmpty() || videoId.isNullOrEmpty()) return null

        val refs = refsFromRuns(col1 + col2)
        var segments = splitSegments(col1)
        val typeLabel = segments.firstOrNull()?.takeIf { it in TYPE_LABELS }
        if (typeLabel != null) {
            segments = segments.drop(1)
        }

        var clock = 0
        val fixedColumns = renderer.optJSONArray("fixedColumns")?.objects() ?: emptyList()
        for (column in fixedColumns) {
            val runs = column.optJSONObject("musicResponsiveListItemFixedColumnRenderer")
                ?.optJSONObject("text")
                ?.optJSONArray("runs")
                ?.objects()
                ?: emptyList()
            val segment = runsText(runs).trim()
            if (CLOCK_SEGMENT_RE.matches(segment)) {
                clock = parseClock(segment)
                break
            }
        }

        val plays = segments.firstOrNull { PLAYS_RE.containsMatchIn(it) }
        val clockSegment = segments.firstOrNull { CLOCK_SEGMENT_RE.matches(it) }
        if (clock == 0 && clockSegment != null) {
            clock = parseClock(clockSegment)
        }

        val albumTitle = refs.album?.title ?: segments.firstOrNull {
            it != clockSegment && it != plays && !YEAR_RE.matches(it)
        } ?: "Single"

        val artistLine = if (refs.artists.isNotEmpty()) {
            refs.artists.joinToString(", ") { it.name }
        } else {
            segments.firstOrNull()?.takeIf { it != albumTitle } ?: "Unknown artist"
        }
        val artists = if (refs.artists.isNotEmpty()) {
            refs.artists.map { it.name }
        } else {
            splitArtists(artistLine)
        }

        return RawTrack(
            videoId = videoId,
            title = title,
            artists = artists,
            artistLine = artistLine,
            albumTitle = albumTitle,
            durationSec = clock,
            artworkUrl = pickThumb(renderer),
            plays = plays,
            explicit = explicitOf(renderer),
            mood = "normal",
        )
    }

    // ---------------------------------------------------------------- metadata helpers

    private fun runsOfColumn(column: JSONObject?): List<JSONObject> {
        val runs = column
            ?.optJSONObject("musicResponsiveListItemFlexColumnRenderer")
            ?.optJSONObject("text")
            ?.optJSONArray("runs")
        return runs?.objects() ?: emptyList()
    }

    private fun runsText(runs: List<JSONObject>): String =
        runs.joinToString("") { it.text("text") }

    private fun splitSegments(runs: List<JSONObject>): List<String> {
        val segments = mutableListOf("")
        for (run in runs) {
            val raw = run.text("text")
            val trimmed = raw.trim()
            if (trimmed == "•" || trimmed == "·") {
                segments.add("")
            } else {
                val last = segments.lastIndex
                segments[last] = segments[last] + raw
            }
        }
        return segments.map { it.trim() }.filter { it.isNotEmpty() }
    }

    private fun splitArtists(raw: String?): List<String> {
        val cleaned = ARTIST_SPLIT_RE.split(
            FT_RE.replace(FEAT_RE.replace(raw ?: "", ", "), ", "),
        )
        val names = cleaned.map { it.trim() }.filter { it.isNotEmpty() }
        return names.ifEmpty { listOf("Unknown artist") }
    }

    private fun parseClock(raw: String?): Int {
        val match = CLOCK_RE.find(raw ?: "") ?: return 0
        val hours = match.groupValues[1]
        val minutes = match.groupValues[2]
        val seconds = match.groupValues[3]
        return if (seconds.isEmpty()) {
            hours.toInt() * 60 + minutes.toInt()
        } else {
            seconds.toInt() + minutes.toInt() * 60 + hours.toInt() * 3600
        }
    }

    private fun pickThumb(container: JSONObject?): String? {
        val candidates = ArrayList<JSONObject>()
        jWalk(container?.optJSONObject("thumbnail")) { obj ->
            val thumbnails = obj.optJSONArray("thumbnails")
            if (thumbnails != null) {
                candidates.addAll(thumbnails.objects())
            }
        }
        val withUrl = candidates.filter { it.opt("url") is String }
        if (withUrl.isEmpty()) return null
        val best = withUrl.maxByOrNull { it.optInt("width", 0) } ?: return null
        return THUMB_SIZE_RE.replace(best.text("url"), "=w544-h544")
    }

    private fun explicitOf(renderer: JSONObject?): Boolean {
        val badges = renderer?.optJSONArray("badges") ?: return false
        for (badge in badges.objects()) {
            val icon = badge.optJSONObject("musicInlineBadgeRenderer")?.optJSONObject("icon")
            if (icon != null && icon.text("iconType") == "MUSIC_EXPLICIT_BADGE") {
                return true
            }
        }
        return false
    }

    private fun navBrowseId(run: JSONObject?): String? =
        run?.optJSONObject("navigationEndpoint")
            ?.optJSONObject("browseEndpoint")
            ?.text("browseId")
            ?.takeIf { it.isNotEmpty() }

    private fun watchVideoId(run: JSONObject?): String? =
        run?.optJSONObject("navigationEndpoint")
            ?.optJSONObject("watchEndpoint")
            ?.text("videoId")
            ?.takeIf { it.isNotEmpty() }

    private fun firstWatchVideoId(runs: List<JSONObject>): String? {
        for (run in runs) {
            watchVideoId(run)?.let { return it }
        }
        return null
    }

    private fun refsFromRuns(runs: List<JSONObject>): ParsedRefs {
        val artists = ArrayList<ArtistRef>()
        val seen = HashSet<String>()
        var album: AlbumRef? = null
        for (run in runs) {
            val browseId = navBrowseId(run)
            val label = run.text("text").trim()
            if (!browseId.isNullOrEmpty() &&
                label.isNotEmpty() &&
                label != "•" &&
                label != "·"
            ) {
                if (browseId.startsWith("MPRE")) {
                    if (album == null) {
                        album = AlbumRef(browseId, label)
                    }
                } else if (isArtistBrowseId(browseId) && seen.add(browseId)) {
                    artists.add(ArtistRef(browseId, label))
                }
            }
        }
        return ParsedRefs(artists, album)
    }

    private fun isArtistBrowseId(browseId: String?): Boolean {
        if (browseId.isNullOrEmpty()) return false
        return !(browseId.startsWith("MPRE") ||
            browseId.startsWith("VL") ||
            browseId.startsWith("OLAK") ||
            browseId.startsWith("FEmusic"))
    }

    private fun playableLength(track: RawTrack): Boolean {
        val duration = track.durationSec
        return duration <= MAX_TRACK_DURATION_SEC &&
            (duration <= 0 || duration >= MIN_TRACK_DURATION_SEC)
    }

    private fun primaryArtistKey(track: RawTrack): String {
        val firstArtist = track.artists.firstOrNull()
        val key = if (firstArtist != null) {
            if (firstArtist.isNotEmpty()) firstArtist else firstArtistFromLine(track.artistLine)
        } else {
            firstArtistFromLine(track.artistLine)
        }
        return key.lowercase(Locale.ROOT)
    }

    private fun firstArtistFromLine(artistLine: String): String =
        artistLine.split(ARTIST_KEY_SPLIT_RE)
            .firstOrNull()
            ?.takeIf { it.isNotBlank() }
            ?: "unknown"

    private fun pickDiverse(tracks: List<RawTrack>, limit: Int): List<RawTrack> {
        val out = ArrayList<RawTrack>()
        val seen = HashSet<String>()
        val counts = HashMap<String, Int>()
        fillDiverse(tracks, out, limit, seen, counts, 1)
        if (out.size < limit) {
            fillDiverse(tracks, out, limit, seen, counts, 2)
        }
        if (out.size < limit) {
            fillDiverse(tracks, out, limit, seen, counts, Int.MAX_VALUE)
        }
        return out
    }

    private fun fillDiverse(
        tracks: List<RawTrack>,
        out: MutableList<RawTrack>,
        limit: Int,
        seen: MutableSet<String>,
        counts: MutableMap<String, Int>,
        maxPerArtist: Int,
    ) {
        for (track in tracks) {
            if (out.size >= limit) return
            if (seen.contains(track.videoId)) continue
            val key = primaryArtistKey(track)
            val count = counts[key] ?: 0
            if (count < maxPerArtist) {
                seen.add(track.videoId)
                counts[key] = count + 1
                out.add(track)
            }
        }
    }

    // ---------------------------------------------------------------- mood / chart playlists

    private fun getMoodChips(): Map<String, Chip> {
        val json = browseCached(
            "moods-catalog",
            JSONObject().put("browseId", "FEmusic_moods_and_genres"),
        )
        val chips = LinkedHashMap<String, Chip>()
        jWalk(json) { obj ->
            val button = obj.optJSONObject("musicNavigationButtonRenderer") ?: return@jWalk
            val runs = button.optJSONObject("buttonText")
                ?.optJSONArray("runs")
                ?.objects()
                ?: emptyList()
            val title = runsText(runs).trim()
            val params = button.optJSONObject("clickCommand")
                ?.optJSONObject("browseEndpoint")
                ?.text("params")
                ?.takeIf { it.isNotEmpty() }
            val key = title.lowercase(Locale.ROOT)
            if (title.isNotEmpty() && params != null && !chips.containsKey(key)) {
                chips[key] = Chip(title, params)
            }
        }
        return chips
    }

    private fun getCategoryPlaylists(categoryTitle: String): List<PlaylistRef> {
        val chips = getMoodChips()
        val chip = chips[categoryTitle.trim().lowercase(Locale.ROOT)] ?: return emptyList()
        val cacheKey = "mood-cat|" + chip.title.lowercase(Locale.ROOT)
        val json = browseCached(
            cacheKey,
            JSONObject()
                .put("browseId", "FEmusic_moods_and_genres_category")
                .put("params", chip.params),
        )
        val seen = HashSet<String>()
        val out = ArrayList<PlaylistRef>()
        for (shelf in extractShelves(json)) {
            for (item in shelf.items) {
                val card = (item as? ShelfItem.Card)?.card ?: continue
                if (card.kind == "playlist" &&
                    card.browseId.isNotEmpty() &&
                    seen.add(card.browseId)
                ) {
                    out.add(PlaylistRef(card.browseId, card.title, card.artworkUrl))
                }
            }
        }
        return out
    }

    private fun getChartPlaylists(): List<PlaylistRef> {
        val seen = HashSet<String>()
        val out = ArrayList<PlaylistRef>()
        for (shelf in getCharts("")) {
            for (item in shelf.items) {
                val card = (item as? ShelfItem.Card)?.card ?: continue
                if (card.kind == "playlist" &&
                    card.browseId.isNotEmpty() &&
                    seen.add(card.browseId)
                ) {
                    out.add(PlaylistRef(card.browseId, card.title, null))
                }
            }
        }
        return out
    }

    // ---------------------------------------------------------------- nested data

    private data class AlbumRef(val id: String, val title: String)

    private data class ArtistRef(val id: String, val name: String)

    private data class PlaylistRef(
        val browseId: String,
        val title: String,
        val artworkUrl: String? = null,
    )

    private data class Chip(val title: String, val params: String)

    private data class ParsedRefs(val artists: List<ArtistRef>, val album: AlbumRef?)

    private data class PageConfig(
        val version: String,
        val visitor: String?,
        val region: String,
        val loadedAt: Long,
    )

    private data class BrowseEntry(val json: JSONObject, val at: Long)

    private data class CacheEntry<T>(val at: Long, val value: T)

    private sealed class Attempt {
        data class Json(val json: JSONObject) : Attempt()
        object Stale : Attempt()
    }

    private companion object {
        const val PREFS_NAME = "account_session"
        const val KEY_COOKIE = "cookie"
        const val API = "https://music.youtube.com/youtubei/v1/"
        const val ORIGIN = "https://music.youtube.com"
        const val CLIENT_ID = "67"
        const val CLIENT_NAME = "WEB_REMIX"
        const val FALLBACK_CLIENT_VERSION = "1.20261031.09.00"
        const val PARAM_SONGS = "EgWKAQIIAWoKEAkQBRAKEAMQBA%3D%3D"
        const val UA =
            "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) " +
                "Chrome/131.0.0.0 Safari/537.36"

        const val BROWSE_TTL_MS = 900_000L
        const val CONFIG_TTL_MS = 21_600_000L
        const val RADIO_SEARCH_TTL_MS = 600_000L
        const val TRENDING_TTL_MS = 300_000L
        const val FALLBACK_CONFIG_AGE_MS = 21_300_000L

        const val REQUEST_TIMEOUT_SECONDS = 10L
        const val CONFIG_TIMEOUT_SECONDS = 9L

        const val MAX_BROWSE_CACHE = 220
        const val BROWSE_CACHE_TRIM = 60

        const val MAX_QUERY_LENGTH = 160
        const val MAX_SUGGESTION_INPUT_LENGTH = 120
        const val MAX_SUGGESTIONS = 8
        const val MAX_ARTIST_TOP_SONGS = 30
        const val MAX_TRENDING_CHARTS = 3

        const val MAX_TRACK_DURATION_SEC = 900
        const val MIN_TRACK_DURATION_SEC = 30

        val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()

        val VERSION_RE = Regex("\"INNERTUBE_CLIENT_VERSION\"\\s*:\\s*\"([0-9][0-9.]{4,40})\"")
        val VISITOR_RE = Regex("\"VISITOR_DATA\"\\s*:\\s*\"([A-Za-z0-9%_=\\-]{8,2000})\"")
        val REGION_RE = Regex("\"INNERTUBE_CONTEXT_GL\"\\s*:\\s*\"([A-Za-z]{2})\"")
        val REGION_ONLY_RE = Regex("^[A-Za-z]{2}$")
        val CLOCK_RE = Regex("^\\s*(\\d+):(\\d{2})(?::(\\d{2}))?\\s*$")
        val CLOCK_SEGMENT_RE = Regex("^\\d+:\\d{2}(:\\d{2})?$")
        val YEAR_RE = Regex("^\\d{4}$")
        val PLAYS_RE = Regex("plays?$")
        val THUMB_SIZE_RE = Regex("=w\\d+-h\\d+")
        val BROWSE_ID_RE = Regex("^[A-Za-z0-9_-]{4,80}$")
        val FEAT_RE = Regex("\\s+feat\\.?\\s+")
        val FT_RE = Regex("\\s+ft\\.?\\s+")
        val ARTIST_SPLIT_RE = Regex("\\s*,\\s*|\\s+&\\s+|\\s+x\\s+|\\s+with\\s+")
        val ARTIST_KEY_SPLIT_RE = Regex("[,&]")

        val TYPE_LABELS = setOf(
            "Song",
            "Video",
            "Album",
            "Single",
            "EP",
            "Playlist",
            "Artist",
            "Profile",
            "Podcast",
            "Episode",
        )

        val MOOD_CATEGORY_TITLES: Map<String, List<String>> = mapOf(
            "sad" to listOf("Sad"),
            "romantic" to listOf("Romance"),
            "party" to listOf("Party", "Dance & electronic"),
            "happy" to listOf("Feel good"),
            "chill" to listOf("Chill", "Sleep"),
            "focus" to listOf("Focus"),
            "workout" to listOf("Workout", "Energize"),
            "devotional" to listOf("Devotional", "Ghazal/sufi"),
            "nostalgic" to listOf("Decades"),
            "intense" to listOf("Gaming", "Desi hip-hop"),
            "normal" to emptyList(),
        )
    }
}

private fun jObjAt(array: JSONArray?, index: Int): JSONObject? {
    if (array == null || index < 0 || index >= array.length()) return null
    return array.optJSONObject(index)
}

private fun jWalk(root: Any?, maxDepth: Int = 40, visit: (JSONObject) -> Unit) {
    jWalkGo(root, 0, maxDepth, visit)
}

private fun jWalkGo(value: Any?, depth: Int, maxDepth: Int, visit: (JSONObject) -> Unit) {
    if (value == null || depth > maxDepth) return
    when (value) {
        is JSONObject -> {
            visit(value)
            val keys = value.keys()
            while (keys.hasNext()) {
                jWalkGo(value.opt(keys.next()), depth + 1, maxDepth, visit)
            }
        }
        is JSONArray -> {
            for (index in 0 until value.length()) {
                jWalkGo(value.opt(index), depth + 1, maxDepth, visit)
            }
        }
    }
}
