package com.ar.music.app.data

import java.util.Locale

data class TasteProfile(
    val artistCounts: Map<String, Int> = emptyMap(),
    val moodCounts: Map<String, Int> = emptyMap(),
    val tokenCounts: Map<String, Int> = emptyMap(),
    val totalSignals: Int = 0
) {
    val isAdapted: Boolean get() = totalSignals >= 2
}

object TasteEngine {

    private val STOP_WORDS = setOf(
        "the", "and", "for", "with", "from", "song", "songs", "official",
        "video", "audio", "feat", "ft", "version", "remix", "live", "mix"
    )

    fun buildProfile(recentTracks: List<Track>, likedTracks: List<Track>): TasteProfile {
        val artists = HashMap<String, Int>()
        val moods = HashMap<String, Int>()
        val tokens = HashMap<String, Int>()
        var signals = 0

        recentTracks.forEachIndexed { idx, track ->
            val recencyWeight = if (idx < 6) 3 else 2
            addTrackSignals(track, recencyWeight, artists, moods, tokens)
            signals += 1
        }
        likedTracks.forEach { track ->
            addTrackSignals(track, 3, artists, moods, tokens)
            signals += 1
        }

        return TasteProfile(
            artistCounts = artists,
            moodCounts = moods,
            tokenCounts = tokens,
            totalSignals = signals
        )
    }

    private fun addTrackSignals(
        track: Track,
        weight: Int,
        artists: HashMap<String, Int>,
        moods: HashMap<String, Int>,
        tokens: HashMap<String, Int>
    ) {
        val artistKey = normalizeArtist(track.primaryArtist)
        if (artistKey.isNotBlank() && artistKey != "unknown artist") {
            artists[artistKey] = (artists[artistKey] ?: 0) + weight
        }
        track.artists.forEach { a ->
            val k = normalizeArtist(a)
            if (k.isNotBlank() && k != "unknown artist") {
                artists[k] = (artists[k] ?: 0) + (weight / 2).coerceAtLeast(1)
            }
        }

        val moodKey = track.mood.trim().lowercase(Locale.ROOT)
        if (moodKey.isNotBlank() && moodKey != "normal") {
            moods[moodKey] = (moods[moodKey] ?: 0) + weight
        }

        extractTokens("${track.title} ${track.albumTitle}").forEach { tok ->
            tokens[tok] = (tokens[tok] ?: 0) + 1
        }
    }

    fun scoreTrack(track: Track, profile: TasteProfile): Double {
        if (!profile.isAdapted) return 0.0
        var score = 0.0

        val maxArtist = (profile.artistCounts.values.maxOrNull() ?: 1).coerceAtLeast(1)
        val artistKey = normalizeArtist(track.primaryArtist)
        val artistScore = profile.artistCounts[artistKey]
            ?: track.artists.mapNotNull { profile.artistCounts[normalizeArtist(it)] }.maxOrNull()
            ?: 0
        if (artistScore > 0) {
            score += (artistScore.toDouble() / maxArtist) * 6.0
        }

        val maxMood = (profile.moodCounts.values.maxOrNull() ?: 1).coerceAtLeast(1)
        val moodKey = track.mood.trim().lowercase(Locale.ROOT)
        val moodScore = profile.moodCounts[moodKey] ?: 0
        if (moodScore > 0) {
            score += (moodScore.toDouble() / maxMood) * 3.0
        }

        val maxToken = (profile.tokenCounts.values.maxOrNull() ?: 1).coerceAtLeast(1)
        val trackTokens = extractTokens("${track.title} ${track.artistLineDisplay}")
        var tokHits = 0
        var tokSum = 0.0
        for (t in trackTokens) {
            val c = profile.tokenCounts[t]
            if (c != null && c > 0) {
                tokHits++
                tokSum += c.toDouble() / maxToken
            }
        }
        if (tokHits > 0) {
            score += ((tokSum / tokHits).coerceIn(0.0, 1.0)) * 1.5
        }

        return score
    }

    fun rankSearchResults(results: List<Track>, profile: TasteProfile): List<Track> {
        if (!profile.isAdapted || results.size <= 1) return results
        return results
            .mapIndexed { idx, track -> Triple(idx, track, scoreTrack(track, profile)) }
            .sortedWith(
                compareByDescending<Triple<Int, Track, Double>> { it.third }
                    .thenBy { it.first }
            )
            .map { it.second }
    }

    fun adaptCandidates(candidates: List<Track>, profile: TasteProfile): List<Track> {
        if (candidates.isEmpty()) return emptyList()
        if (!profile.isAdapted) return candidates.distinctBy { it.id }

        val ranked = candidates
            .distinctBy { it.id }
            .map { it to scoreTrack(it, profile) }
            .sortedByDescending { it.second }

        val matched = ranked.filter { it.second >= 1.2 }.map { it.first }
        return if (matched.size >= 4) {
            matched + ranked.filter { it.second < 1.2 }.map { it.first }
        } else {
            ranked.map { it.first }
        }
    }

    fun topArtists(profile: TasteProfile, limit: Int = 5): List<String> =
        profile.artistCounts.entries
            .sortedByDescending { it.value }
            .map { it.key.replaceFirstChar { ch -> ch.titlecase(Locale.ROOT) } }
            .take(limit)

    fun topMoods(profile: TasteProfile, limit: Int = 3): List<String> =
        profile.moodCounts.entries
            .sortedByDescending { it.value }
            .map { it.key }
            .take(limit)

    private fun normalizeArtist(raw: String): String =
        raw.lowercase(Locale.ROOT)
            .substringBefore(",")
            .substringBefore("&")
            .substringBefore(" feat")
            .substringBefore(" ft.")
            .replace(Regex("[^a-z0-9 ]"), " ")
            .trim()
            .replace(Regex("\\s+"), " ")

    private fun extractTokens(text: String): List<String> =
        text.lowercase(Locale.ROOT)
            .split(Regex("[^a-z0-9]+"))
            .filter { it.length >= 3 && it !in STOP_WORDS }
            .distinct()
}
