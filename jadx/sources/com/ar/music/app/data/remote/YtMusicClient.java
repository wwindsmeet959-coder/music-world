package com.ar.music.app.data.remote;

import B.j;
import D0.p;
import D2.c;
import E2.g;
import N2.l;
import N2.o;
import N2.u;
import V1.C0240g2;
import androidx.media3.common.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.ar.music.app.data.ProfileKt;
import h3.q;
import h3.s;
import h3.w;
import java.io.IOException;
import java.net.UnknownHostException;
import java.time.Year;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l3.h;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p013d1.AbstractC0551d;
import p013d1.L;
import p016e1.f;
import p064q2.i;
import p064q2.k;
import p064q2.y;
import p067r2.A;
import p067r2.m;
import p067r2.n;
import p067r2.r;
import p067r2.t;
import p067r2.v;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class YtMusicClient {
    private static final String API = "https://music.youtube.com/youtubei/v1/";
    private static final l ARTIST_SPLIT_RE;
    private static final l BROWSE_ID_RE;
    private static final long BROWSE_TTL_MS = 900000;
    private static final String CLIENT_ID = "67";
    private static final String CLIENT_NAME = "WEB_REMIX";
    private static final l CLOCK_RE;
    private static final l CLOCK_SEGMENT_RE;
    private static final long CONFIG_RETRY_MS = 300000;
    private static final long CONFIG_TTL_MS = 21600000;
    private static final String FALLBACK_CLIENT_VERSION = "1.20261031.09.00";
    private static final l FEAT_RE;
    private static final l FT_RE;
    private static final q JSON_MEDIA_TYPE;
    private static final Map<String, List<String>> MOOD_CATEGORY_TITLES;
    private static final String ORIGIN = "https://music.youtube.com";
    private static final String PARAM_SONGS = "EgWKAQIIAWoKEAkQBRAKEAMQBA%3D%3D";
    private static final l PLAYS_RE;
    private static final long RADIO_SEARCH_TTL_MS = 600000;
    private static final l REGION_ONLY_RE;
    private static final l REGION_RE;
    private static final l THUMB_SIZE_RE;
    private static final long TRENDING_TTL_MS = 300000;
    private static final Set<String> TYPE_LABELS;
    private static final String UA = "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36";
    private static final l VERSION_RE;
    private static final l VISITOR_RE;
    private static final l YEAR_RE;
    private final HashMap<String, BrowseEntry> browseCache;
    private final s client;
    private volatile PageConfig config;
    private final HashMap<String, CacheEntry<LatestResult>> latestCache;
    private volatile String refusedLanguage;
    private volatile String refusedRegion;
    private final HashMap<String, CacheEntry<TrendingResult>> trendingCache;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class AlbumRef {
        private final String id;
        private final String title;

        public AlbumRef(String str, String str2) {
            E2.l.e(TtmlNode.ATTR_ID, str);
            E2.l.e("title", str2);
            this.id = str;
            this.title = str2;
        }

        public static /* synthetic */ AlbumRef copy$default(AlbumRef albumRef, String str, String str2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = albumRef.id;
            }
            if ((i4 & 2) != 0) {
                str2 = albumRef.title;
            }
            return albumRef.copy(str, str2);
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.title;
        }

        public final AlbumRef copy(String str, String str2) {
            E2.l.e(TtmlNode.ATTR_ID, str);
            E2.l.e("title", str2);
            return new AlbumRef(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AlbumRef)) {
                return false;
            }
            AlbumRef albumRef = (AlbumRef) obj;
            return E2.l.a(this.id, albumRef.id) && E2.l.a(this.title, albumRef.title);
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.title.hashCode() + (this.id.hashCode() * 31);
        }

        public String toString() {
            return "AlbumRef(id=" + this.id + ", title=" + this.title + ")";
        }
    }

    public static final class ArtistRef {
        private final String id;
        private final String name;

        public ArtistRef(String str, String str2) {
            E2.l.e(TtmlNode.ATTR_ID, str);
            E2.l.e("name", str2);
            this.id = str;
            this.name = str2;
        }

        public static /* synthetic */ ArtistRef copy$default(ArtistRef artistRef, String str, String str2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = artistRef.id;
            }
            if ((i4 & 2) != 0) {
                str2 = artistRef.name;
            }
            return artistRef.copy(str, str2);
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final ArtistRef copy(String str, String str2) {
            E2.l.e(TtmlNode.ATTR_ID, str);
            E2.l.e("name", str2);
            return new ArtistRef(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ArtistRef)) {
                return false;
            }
            ArtistRef artistRef = (ArtistRef) obj;
            return E2.l.a(this.id, artistRef.id) && E2.l.a(this.name, artistRef.name);
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode() + (this.id.hashCode() * 31);
        }

        public String toString() {
            return "ArtistRef(id=" + this.id + ", name=" + this.name + ")";
        }
    }

    public static abstract class Attempt {

        public static final class Json extends Attempt {
            public static final int $stable = 8;
            private final JSONObject json;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Json(JSONObject jSONObject) {
                super(null);
                E2.l.e("json", jSONObject);
                this.json = jSONObject;
            }

            public static /* synthetic */ Json copy$default(Json json, JSONObject jSONObject, int i4, Object obj) {
                if ((i4 & 1) != 0) {
                    jSONObject = json.json;
                }
                return json.copy(jSONObject);
            }

            public final JSONObject component1() {
                return this.json;
            }

            public final Json copy(JSONObject jSONObject) {
                E2.l.e("json", jSONObject);
                return new Json(jSONObject);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Json) && E2.l.a(this.json, ((Json) obj).json);
            }

            public final JSONObject getJson() {
                return this.json;
            }

            public int hashCode() {
                return this.json.hashCode();
            }

            public String toString() {
                return "Json(json=" + this.json + ")";
            }
        }

        public static final class Stale extends Attempt {
            public static final int $stable = 0;
            public static final Stale INSTANCE = new Stale();

            private Stale() {
                super(null);
            }
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.ar.music.app.data.remote.YtMusicClient.Attempt.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Attempt(g gVar) {
            this();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Attempt() {
        }
    }

    public static final class BrowseEntry {
        private final long at;
        private final JSONObject json;

        public BrowseEntry(JSONObject jSONObject, long j4) {
            E2.l.e("json", jSONObject);
            this.json = jSONObject;
            this.at = j4;
        }

        public static /* synthetic */ BrowseEntry copy$default(BrowseEntry browseEntry, JSONObject jSONObject, long j4, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                jSONObject = browseEntry.json;
            }
            if ((i4 & 2) != 0) {
                j4 = browseEntry.at;
            }
            return browseEntry.copy(jSONObject, j4);
        }

        public final JSONObject component1() {
            return this.json;
        }

        public final long component2() {
            return this.at;
        }

        public final BrowseEntry copy(JSONObject jSONObject, long j4) {
            E2.l.e("json", jSONObject);
            return new BrowseEntry(jSONObject, j4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BrowseEntry)) {
                return false;
            }
            BrowseEntry browseEntry = (BrowseEntry) obj;
            return E2.l.a(this.json, browseEntry.json) && this.at == browseEntry.at;
        }

        public final long getAt() {
            return this.at;
        }

        public final JSONObject getJson() {
            return this.json;
        }

        public int hashCode() {
            return Long.hashCode(this.at) + (this.json.hashCode() * 31);
        }

        public String toString() {
            return "BrowseEntry(json=" + this.json + ", at=" + this.at + ")";
        }
    }

    public static final class CacheEntry<T> {
        private final long at;
        private final T value;

        public CacheEntry(long j4, T t4) {
            this.at = j4;
            this.value = t4;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.remote.YtMusicClient$CacheEntry */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CacheEntry copy$default(CacheEntry cacheEntry, long j4, Object obj, int i4, Object obj2) {
            if ((i4 & 1) != 0) {
                j4 = cacheEntry.at;
            }
            if ((i4 & 2) != 0) {
                obj = cacheEntry.value;
            }
            return cacheEntry.copy(j4, obj);
        }

        public final long component1() {
            return this.at;
        }

        public final T component2() {
            return this.value;
        }

        public final CacheEntry<T> copy(long j4, T t4) {
            return new CacheEntry<>(j4, t4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CacheEntry)) {
                return false;
            }
            CacheEntry cacheEntry = (CacheEntry) obj;
            return this.at == cacheEntry.at && E2.l.a(this.value, cacheEntry.value);
        }

        public final long getAt() {
            return this.at;
        }

        public final T getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.at) * 31;
            T t4 = this.value;
            return iHashCode + (t4 == null ? 0 : t4.hashCode());
        }

        public String toString() {
            return "CacheEntry(at=" + this.at + ", value=" + this.value + ")";
        }
    }

    public static final class Chip {
        private final String params;
        private final String title;

        public Chip(String str, String str2) {
            E2.l.e("title", str);
            E2.l.e("params", str2);
            this.title = str;
            this.params = str2;
        }

        public static /* synthetic */ Chip copy$default(Chip chip, String str, String str2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = chip.title;
            }
            if ((i4 & 2) != 0) {
                str2 = chip.params;
            }
            return chip.copy(str, str2);
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.params;
        }

        public final Chip copy(String str, String str2) {
            E2.l.e("title", str);
            E2.l.e("params", str2);
            return new Chip(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Chip)) {
                return false;
            }
            Chip chip = (Chip) obj;
            return E2.l.a(this.title, chip.title) && E2.l.a(this.params, chip.params);
        }

        public final String getParams() {
            return this.params;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return this.params.hashCode() + (this.title.hashCode() * 31);
        }

        public String toString() {
            return "Chip(title=" + this.title + ", params=" + this.params + ")";
        }
    }

    public static final class Companion {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.ar.music.app.data.remote.YtMusicClient.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final Map<String, List<String>> getMOOD_CATEGORY_TITLES() {
            return YtMusicClient.MOOD_CATEGORY_TITLES;
        }

        public final List<String> splitArtists(String str) {
            if (str == null) {
                str = "";
            }
            List listF = YtMusicClient.ARTIST_SPLIT_RE.f(YtMusicClient.FT_RE.e(YtMusicClient.FEAT_RE.e(str, ", "), ", "));
            ArrayList arrayList = new ArrayList(n.y(listF, 10));
            Iterator it = listF.iterator();
            while (it.hasNext()) {
                arrayList.add(o.b1((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2.isEmpty() ? f.l("Unknown artist") : arrayList2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    public static final class PageConfig {
        private final long loadedAt;
        private final String region;
        private final String version;
        private final String visitor;

        public PageConfig(String str, String str2, String str3, long j4) {
            E2.l.e("version", str);
            E2.l.e(TtmlNode.TAG_REGION, str3);
            this.version = str;
            this.visitor = str2;
            this.region = str3;
            this.loadedAt = j4;
        }

        public static /* synthetic */ PageConfig copy$default(PageConfig pageConfig, String str, String str2, String str3, long j4, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = pageConfig.version;
            }
            if ((i4 & 2) != 0) {
                str2 = pageConfig.visitor;
            }
            String str4 = str2;
            if ((i4 & 4) != 0) {
                str3 = pageConfig.region;
            }
            String str5 = str3;
            if ((i4 & 8) != 0) {
                j4 = pageConfig.loadedAt;
            }
            return pageConfig.copy(str, str4, str5, j4);
        }

        public final String component1() {
            return this.version;
        }

        public final String component2() {
            return this.visitor;
        }

        public final String component3() {
            return this.region;
        }

        public final long component4() {
            return this.loadedAt;
        }

        public final PageConfig copy(String str, String str2, String str3, long j4) {
            E2.l.e("version", str);
            E2.l.e(TtmlNode.TAG_REGION, str3);
            return new PageConfig(str, str2, str3, j4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PageConfig)) {
                return false;
            }
            PageConfig pageConfig = (PageConfig) obj;
            return E2.l.a(this.version, pageConfig.version) && E2.l.a(this.visitor, pageConfig.visitor) && E2.l.a(this.region, pageConfig.region) && this.loadedAt == pageConfig.loadedAt;
        }

        public final long getLoadedAt() {
            return this.loadedAt;
        }

        public final String getRegion() {
            return this.region;
        }

        public final String getVersion() {
            return this.version;
        }

        public final String getVisitor() {
            return this.visitor;
        }

        public int hashCode() {
            int iHashCode = this.version.hashCode() * 31;
            String str = this.visitor;
            return Long.hashCode(this.loadedAt) + j.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.region);
        }

        public String toString() {
            String str = this.version;
            String str2 = this.visitor;
            String str3 = this.region;
            long j4 = this.loadedAt;
            StringBuilder sbQ = j.q("PageConfig(version=", str, ", visitor=", str2, ", region=");
            sbQ.append(str3);
            sbQ.append(", loadedAt=");
            sbQ.append(j4);
            sbQ.append(")");
            return sbQ.toString();
        }
    }

    public static final class ParsedRefs {
        private final AlbumRef album;
        private final List<ArtistRef> artists;

        public ParsedRefs(List<ArtistRef> list, AlbumRef albumRef) {
            E2.l.e("artists", list);
            this.artists = list;
            this.album = albumRef;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.remote.YtMusicClient$ParsedRefs */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ParsedRefs copy$default(ParsedRefs parsedRefs, List list, AlbumRef albumRef, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                list = parsedRefs.artists;
            }
            if ((i4 & 2) != 0) {
                albumRef = parsedRefs.album;
            }
            return parsedRefs.copy(list, albumRef);
        }

        public final List<ArtistRef> component1() {
            return this.artists;
        }

        public final AlbumRef component2() {
            return this.album;
        }

        public final ParsedRefs copy(List<ArtistRef> list, AlbumRef albumRef) {
            E2.l.e("artists", list);
            return new ParsedRefs(list, albumRef);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParsedRefs)) {
                return false;
            }
            ParsedRefs parsedRefs = (ParsedRefs) obj;
            return E2.l.a(this.artists, parsedRefs.artists) && E2.l.a(this.album, parsedRefs.album);
        }

        public final AlbumRef getAlbum() {
            return this.album;
        }

        public final List<ArtistRef> getArtists() {
            return this.artists;
        }

        public int hashCode() {
            int iHashCode = this.artists.hashCode() * 31;
            AlbumRef albumRef = this.album;
            return iHashCode + (albumRef == null ? 0 : albumRef.hashCode());
        }

        public String toString() {
            return "ParsedRefs(artists=" + this.artists + ", album=" + this.album + ")";
        }
    }

    static {
        Pattern pattern = q.f8271c;
        JSON_MEDIA_TYPE = x.i("application/json; charset=utf-8");
        VERSION_RE = new l("\"INNERTUBE_CLIENT_VERSION\"\\s*:\\s*\"([0-9][0-9.]{4,40})\"");
        VISITOR_RE = new l("\"VISITOR_DATA\"\\s*:\\s*\"([A-Za-z0-9%_=\\-]{8,2000})\"");
        REGION_RE = new l("\"INNERTUBE_CONTEXT_GL\"\\s*:\\s*\"([A-Za-z]{2})\"");
        REGION_ONLY_RE = new l("^[A-Za-z]{2}$");
        CLOCK_RE = new l("^\\s*(\\d+):(\\d{2})(?::(\\d{2}))?\\s*$");
        CLOCK_SEGMENT_RE = new l("^\\d+:\\d{2}(:\\d{2})?$");
        YEAR_RE = new l("^\\d{4}$");
        PLAYS_RE = new l("plays?$");
        THUMB_SIZE_RE = new l("=w\\d+-h\\d+");
        BROWSE_ID_RE = new l("^[A-Za-z0-9_-]{4,80}$");
        FEAT_RE = new l("\\s+feat\\.?\\s+", 0);
        FT_RE = new l("\\s+ft\\.?\\s+", 0);
        ARTIST_SPLIT_RE = new l("\\s*,\\s*|\\s+&\\s+|\\s+x\\s+|\\s+with\\s+", 0);
        TYPE_LABELS = A.p("Song", "Video", "Album", "Single", "EP", "Playlist", "Artist", "Profile", "Podcast", "Episode");
        MOOD_CATEGORY_TITLES = x.o(new i("sad", f.l("Sad")), new i("romantic", f.l("Romance")), new i("party", m.u("Party", "Dance & electronic")), new i("happy", f.l("Feel good")), new i("chill", m.u("Chill", "Sleep")), new i("focus", f.l("Focus")), new i("workout", m.u("Workout", "Energize")), new i("devotional", m.u("Devotional", "Ghazal/sufi")), new i("nostalgic", f.l("Decades")), new i("intense", m.u("Gaming", "Desi hip-hop")), new i("normal", t.f10570d));
    }

    public YtMusicClient(s sVar) {
        E2.l.e("client", sVar);
        this.client = sVar;
        this.browseCache = new HashMap<>();
        this.latestCache = new HashMap<>();
        this.trendingCache = new HashMap<>();
    }

    private final Attempt attempt(String str, JSONObject jSONObject, String str2, String str3) throws JSONException, MusicException {
        PageConfig pageConfig = pageConfig();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("clientName", CLIENT_NAME);
        jSONObject2.put("clientVersion", pageConfig.getVersion());
        jSONObject2.put("hl", str2);
        jSONObject2.put("gl", str3);
        if (pageConfig.getVisitor() != null) {
            jSONObject2.put("visitorData", pageConfig.getVisitor());
        }
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("client", jSONObject2);
        jSONObject4.put("user", new JSONObject());
        jSONObject3.put("context", jSONObject4);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject3.put(next, jSONObject.get(next));
        }
        p pVar = new p();
        pVar.q(API + str + "?prettyPrint=false");
        String string = jSONObject3.toString();
        E2.l.d("toString(...)", string);
        pVar.p("POST", AbstractC0551d.g(string, JSON_MEDIA_TYPE));
        pVar.n("Content-Type", "application/json");
        pVar.n("Accept", "application/json");
        pVar.n("Accept-Language", str2);
        pVar.n("User-Agent", UA);
        pVar.n("Origin", ORIGIN);
        pVar.n("X-Origin", ORIGIN);
        pVar.n("Referer", "https://music.youtube.com/");
        pVar.n("X-Youtube-Client-Name", CLIENT_ID);
        pVar.n("X-Youtube-Client-Version", pageConfig.getVersion());
        if (pageConfig.getVisitor() != null) {
            pVar.n("X-Goog-Visitor-Id", pageConfig.getVisitor());
        }
        h hVarA = this.client.a(pVar.h());
        hVarA.f8884g.g(10L, TimeUnit.SECONDS);
        try {
            w wVarE = hVarA.e();
            Long lValueOf = null;
            int i4 = wVarE.f8352g;
            try {
                if (i4 == 400) {
                    Attempt.Stale stale = Attempt.Stale.INSTANCE;
                    android.support.v4.media.session.b.C(wVarE, null);
                    return stale;
                }
                if (i4 == 429) {
                    String strB = w.b(wVarE, "Retry-After");
                    Double dK0 = strB != null ? u.k0(strB) : null;
                    if (dK0 != null) {
                        double dDoubleValue = dK0.doubleValue();
                        if (!Double.isInfinite(dDoubleValue) && !Double.isNaN(dDoubleValue)) {
                            lValueOf = Long.valueOf((long) (dK0.doubleValue() * ((double) 1000)));
                        }
                    }
                    throw new MusicException("rate_limited", "The music service is rate-limiting requests.", null, lValueOf, 4, null);
                }
                if (!wVarE.c()) {
                    throw new MusicException("server", "The music service answered " + i4, Integer.valueOf(i4), null, 8, null);
                }
                try {
                    H1.n nVar = wVarE.f8355j;
                    String strJ = nVar != null ? nVar.j() : null;
                    if (strJ == null) {
                        strJ = "";
                    }
                    Attempt.Json json = new Attempt.Json(new JSONObject(strJ));
                    android.support.v4.media.session.b.C(wVarE, null);
                    return json;
                } catch (Exception unused) {
                    throw new MusicException("server", "The music service returned an unreadable answer.", null, null, 12, null);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    android.support.v4.media.session.b.C(wVarE, th);
                    throw th2;
                }
            }
        } catch (UnknownHostException unused2) {
            throw new MusicException("offline", "The music service is unreachable.", null, null, 12, null);
        } catch (IOException unused3) {
            throw new MusicException("network", "The music service could not be reached.", null, null, 12, null);
        }
    }

    private final JSONObject browseCached(String str, JSONObject jSONObject) throws JSONException, MusicException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.browseCache) {
            BrowseEntry browseEntry = this.browseCache.get(str);
            if (browseEntry != null && jCurrentTimeMillis - browseEntry.getAt() < BROWSE_TTL_MS) {
                return browseEntry.getJson();
            }
            JSONObject jSONObjectCall = call("browse", jSONObject);
            synchronized (this.browseCache) {
                try {
                    if (this.browseCache.size() > 220) {
                        Set<Map.Entry<String, BrowseEntry>> setEntrySet = this.browseCache.entrySet();
                        E2.l.d("<get-entries>(...)", setEntrySet);
                        List listU = p067r2.l.U(p067r2.l.T(setEntrySet, new Comparator() { // from class: com.ar.music.app.data.remote.YtMusicClient$browseCached$lambda$63$$inlined$sortedBy$1
                            @Override // java.util.Comparator
                            public final int compare(T t4, T t5) {
                                return L.h(Long.valueOf(((YtMusicClient.BrowseEntry) ((Map.Entry) t4).getValue()).getAt()), Long.valueOf(((YtMusicClient.BrowseEntry) ((Map.Entry) t5).getValue()).getAt()));
                            }
                        }), 60);
                        ArrayList arrayList = new ArrayList(n.y(listU, 10));
                        Iterator it = listU.iterator();
                        while (it.hasNext()) {
                            arrayList.add((String) ((Map.Entry) it.next()).getKey());
                        }
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            this.browseCache.remove((String) it2.next());
                        }
                    }
                    this.browseCache.put(str, new BrowseEntry(jSONObjectCall, System.currentTimeMillis()));
                } catch (Throwable th) {
                    throw th;
                }
            }
            return jSONObjectCall;
        }
    }

    private final JSONObject call(String str, JSONObject jSONObject) throws JSONException, MusicException {
        Attempt attempt = attempt(str, jSONObject, languageOf(), regionOf(pageConfig()));
        if (attempt instanceof Attempt.Json) {
            return ((Attempt.Json) attempt).getJson();
        }
        this.config = null;
        PageConfig pageConfig = pageConfig();
        String strLanguageOf = languageOf();
        String strRegionOf = regionOf(pageConfig);
        Attempt attempt2 = attempt(str, jSONObject, strLanguageOf, strRegionOf);
        if (attempt2 instanceof Attempt.Json) {
            return ((Attempt.Json) attempt2).getJson();
        }
        if (!E2.l.a(strLanguageOf, "en")) {
            Attempt attempt3 = attempt(str, jSONObject, "en", strRegionOf);
            if (attempt3 instanceof Attempt.Json) {
                this.refusedLanguage = strLanguageOf;
                return ((Attempt.Json) attempt3).getJson();
            }
            strLanguageOf = "en";
        }
        if (!E2.l.a(strRegionOf, "US")) {
            Attempt attempt4 = attempt(str, jSONObject, strLanguageOf, "US");
            if (attempt4 instanceof Attempt.Json) {
                this.refusedRegion = regionOf(pageConfig);
                return ((Attempt.Json) attempt4).getJson();
            }
        }
        throw new MusicException("server", "The music service refused the request.", null, null, 12, null);
    }

    private final String cleanRegion(String str) {
        if (!REGION_ONLY_RE.d(str)) {
            return "";
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        E2.l.d("toUpperCase(...)", upperCase);
        return upperCase;
    }

    private final JSONObject columnOf(JSONArray jSONArray, int i4) {
        if (jSONArray != null) {
            return JsonExtKt.objAt(jSONArray, i4);
        }
        return null;
    }

    private final boolean explicitOf(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        List<JSONObject> listObjects;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("badges")) != null && (listObjects = JsonExtKt.objects(jSONArrayOptJSONArray)) != null) {
            Iterator<JSONObject> it = listObjects.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOptJSONObject2 = it.next().optJSONObject("musicInlineBadgeRenderer");
                if (E2.l.a((jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("icon")) == null) ? null : JsonExtKt.text(jSONObjectOptJSONObject, "iconType"), "MUSIC_EXPLICIT_BADGE")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ar.music.app.data.remote.JsonExtKt.walk$default(java.lang.Object, int, D2.c, int, java.lang.Object):void */
    private final i extractBrowseItems(JSONObject jSONObject) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        JsonExtKt.walk$default(jSONObject, 0, new c() { // from class: com.ar.music.app.data.remote.b
            @Override // D2.c
            public final Object invoke(Object obj) {
                HashSet hashSet3 = hashSet;
                ArrayList arrayList3 = arrayList;
                HashSet hashSet4 = hashSet2;
                return YtMusicClient.extractBrowseItems$lambda$48(this.f7334d, hashSet3, arrayList3, hashSet4, arrayList2, (JSONObject) obj);
            }
        }, 2, null);
        return new i(arrayList, arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y extractBrowseItems$lambda$48(YtMusicClient ytMusicClient, HashSet hashSet, List list, HashSet hashSet2, List list2, JSONObject jSONObject) {
        BrowseCard browseCard;
        RawTrack browseSong;
        E2.l.e("o", jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("musicResponsiveListItemRenderer");
        if (jSONObjectOptJSONObject != null && (browseSong = ytMusicClient.parseBrowseSong(jSONObjectOptJSONObject)) != null && hashSet.add(browseSong.getVideoId())) {
            list.add(browseSong);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("musicTwoRowItemRenderer");
        if (jSONObjectOptJSONObject2 != null && (browseCard = ytMusicClient.parseBrowseCard(jSONObjectOptJSONObject2)) != null) {
            if (hashSet2.add(browseCard.getKind() + ":" + browseCard.getBrowseId())) {
                list2.add(browseCard);
            }
        }
        return y.f10150a;
    }

    private final List<Shelf> extractShelves(JSONObject jSONObject) {
        ArrayList<JSONObject> arrayList = new ArrayList();
        JsonExtKt.walk$default(jSONObject, 0, new C0240g2(3, arrayList), 2, null);
        ArrayList arrayList2 = new ArrayList();
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        for (JSONObject jSONObject2 : arrayList) {
            if (setNewSetFromMap.add(jSONObject2)) {
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("contents");
                List<JSONObject> listObjects = jSONArrayOptJSONArray != null ? JsonExtKt.objects(jSONArrayOptJSONArray) : null;
                if (listObjects == null) {
                    listObjects = t.f10570d;
                }
                for (JSONObject jSONObject3 : listObjects) {
                    i iVarExtractBrowseItems = extractBrowseItems(jSONObject3);
                    List list = (List) iVarExtractBrowseItems.f10128d;
                    List list2 = (List) iVarExtractBrowseItems.f10129e;
                    ArrayList arrayList3 = new ArrayList(n.y(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(new ShelfItem.Song((RawTrack) it.next()));
                    }
                    ArrayList arrayList4 = new ArrayList(n.y(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(new ShelfItem.Card((BrowseCard) it2.next()));
                    }
                    ArrayList arrayListQ = p067r2.l.Q(arrayList3, arrayList4);
                    if (!arrayListQ.isEmpty()) {
                        arrayList2.add(new Shelf(shelfTitle(jSONObject3), arrayListQ));
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            i iVarExtractBrowseItems2 = extractBrowseItems(jSONObject);
            List list3 = (List) iVarExtractBrowseItems2.f10128d;
            List list4 = (List) iVarExtractBrowseItems2.f10129e;
            ArrayList arrayList5 = new ArrayList(n.y(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList5.add(new ShelfItem.Song((RawTrack) it3.next()));
            }
            ArrayList arrayList6 = new ArrayList(n.y(list4, 10));
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList6.add(new ShelfItem.Card((BrowseCard) it4.next()));
            }
            ArrayList arrayListQ2 = p067r2.l.Q(arrayList5, arrayList6);
            if (!arrayListQ2.isEmpty()) {
                arrayList2.add(new Shelf("", arrayListQ2));
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y extractShelves$lambda$49(List list, JSONObject jSONObject) {
        E2.l.e("o", jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sectionListRenderer");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optJSONArray("contents") != null) {
            list.add(jSONObjectOptJSONObject);
        }
        return y.f10150a;
    }

    private final JSONObject findRenderer(JSONObject jSONObject, String str) {
        E2.w wVar = new E2.w();
        JsonExtKt.walk$default(jSONObject, 0, new R2.c(wVar, str, 10), 2, null);
        return (JSONObject) wVar.f881d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y findRenderer$lambda$54(E2.w wVar, String str, JSONObject jSONObject) {
        E2.l.e("o", jSONObject);
        if (wVar.f881d == null) {
            wVar.f881d = jSONObject.optJSONObject(str);
        }
        return y.f10150a;
    }

    private final String firstWatchVideoId(List<? extends JSONObject> list) {
        Iterator<? extends JSONObject> it = list.iterator();
        while (it.hasNext()) {
            String strWatchVideoId = watchVideoId(it.next());
            if (strWatchVideoId != null) {
                return strWatchVideoId;
            }
        }
        return null;
    }

    private final JSONObject formDataFor(String str) {
        if (!REGION_ONLY_RE.d(str)) {
            return null;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        E2.l.d("toUpperCase(...)", upperCase);
        return new JSONObject().put("selectedValues", new JSONArray().put(upperCase));
    }

    public static /* synthetic */ List getBrowseShelves$default(YtMusicClient ytMusicClient, String str, String str2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            str2 = null;
        }
        return ytMusicClient.getBrowseShelves(str, str2);
    }

    private final List<PlaylistRef> getCategoryPlaylists(String str) throws JSONException, MusicException {
        BrowseCard card;
        Map<String, Chip> moodChips = getMoodChips();
        String string = o.b1(str).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        E2.l.d("toLowerCase(...)", lowerCase);
        Chip chip = moodChips.get(lowerCase);
        if (chip == null) {
            return t.f10570d;
        }
        String lowerCase2 = chip.getTitle().toLowerCase(locale);
        E2.l.d("toLowerCase(...)", lowerCase2);
        String strConcat = "mood-cat|".concat(lowerCase2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("browseId", "FEmusic_moods_and_genres_category");
        jSONObject.put("params", chip.getParams());
        JSONObject jSONObjectBrowseCached = browseCached(strConcat, jSONObject);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator<Shelf> it = extractShelves(jSONObjectBrowseCached).iterator();
        while (it.hasNext()) {
            for (ShelfItem shelfItem : it.next().getItems()) {
                ShelfItem.Card card2 = shelfItem instanceof ShelfItem.Card ? (ShelfItem.Card) shelfItem : null;
                if (card2 != null && (card = card2.getCard()) != null && E2.l.a(card.getKind(), "playlist") && card.getBrowseId().length() != 0 && hashSet.add(card.getBrowseId())) {
                    arrayList.add(new PlaylistRef(card.getBrowseId(), card.getTitle(), card.getArtworkUrl()));
                }
            }
        }
        return arrayList;
    }

    private final List<PlaylistRef> getChartPlaylists() {
        BrowseCard card;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = getCharts$default(this, null, 1, null).iterator();
        while (it.hasNext()) {
            for (ShelfItem shelfItem : ((Shelf) it.next()).getItems()) {
                ShelfItem.Card card2 = shelfItem instanceof ShelfItem.Card ? (ShelfItem.Card) shelfItem : null;
                if (card2 != null && (card = card2.getCard()) != null && E2.l.a(card.getKind(), "playlist") && card.getBrowseId().length() != 0 && hashSet.add(card.getBrowseId())) {
                    arrayList.add(new PlaylistRef(card.getBrowseId(), card.getTitle(), null, 4, null));
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List getCharts$default(YtMusicClient ytMusicClient, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = null;
        }
        return ytMusicClient.getCharts(str);
    }

    public static /* synthetic */ CollectionPage getCollection$default(YtMusicClient ytMusicClient, String str, boolean z3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z3 = false;
        }
        return ytMusicClient.getCollection(str, z3);
    }

    public static /* synthetic */ LatestResult getLatestSongs$default(YtMusicClient ytMusicClient, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i4 = 12;
        }
        return ytMusicClient.getLatestSongs(i4);
    }

    private final Map<String, Chip> getMoodChips() throws JSONException, MusicException {
        JSONObject jSONObjectPut = new JSONObject().put("browseId", "FEmusic_moods_and_genres");
        E2.l.d("put(...)", jSONObjectPut);
        JSONObject jSONObjectBrowseCached = browseCached("moods-catalog", jSONObjectPut);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JsonExtKt.walk$default(jSONObjectBrowseCached, 0, new R2.c(this, linkedHashMap, 12), 2, null);
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y getMoodChips$lambda$81(YtMusicClient ytMusicClient, LinkedHashMap linkedHashMap, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        String strText;
        JSONArray jSONArrayOptJSONArray;
        E2.l.e("o", jSONObject);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("musicNavigationButtonRenderer");
        y yVar = y.f10150a;
        if (jSONObjectOptJSONObject2 == null) {
            return yVar;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("buttonText");
        String str = null;
        List<JSONObject> listObjects = (jSONObjectOptJSONObject3 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("runs")) == null) ? null : JsonExtKt.objects(jSONArrayOptJSONArray);
        if (listObjects == null) {
            listObjects = t.f10570d;
        }
        String string = o.b1(ytMusicClient.runsText(listObjects)).toString();
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("clickCommand");
        if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("browseEndpoint")) != null && (strText = JsonExtKt.text(jSONObjectOptJSONObject, "params")) != null && strText.length() > 0) {
            str = strText;
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        E2.l.d("toLowerCase(...)", lowerCase);
        if (string.length() > 0 && str != null && !linkedHashMap.containsKey(lowerCase)) {
            linkedHashMap.put(lowerCase, new Chip(string, str));
        }
        return yVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.remote.YtMusicClient */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RadioResult getRadioTracks$default(YtMusicClient ytMusicClient, String str, int i4, Set set, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 20;
        }
        if ((i5 & 4) != 0) {
            set = v.f10572d;
        }
        return ytMusicClient.getRadioTracks(str, i4, set);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.remote.YtMusicClient */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getRecommendations$default(YtMusicClient ytMusicClient, List list, List list2, List list3, int i4, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            list3 = t.f10570d;
        }
        if ((i5 & 8) != 0) {
            i4 = 16;
        }
        return ytMusicClient.getRecommendations(list, list2, list3, i4);
    }

    public static /* synthetic */ TrendingResult getTrendingSongs$default(YtMusicClient ytMusicClient, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i4 = 12;
        }
        return ytMusicClient.getTrendingSongs(i4);
    }

    private final HeaderInfo headerInfo(JSONObject jSONObject) {
        Object next;
        String str;
        a aVar;
        String str2;
        String str3;
        int i4;
        Iterable iterable;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectFindRenderer = findRenderer(jSONObject, "musicResponsiveHeaderRenderer");
        if (jSONObjectFindRenderer == null && (jSONObjectFindRenderer = findRenderer(jSONObject, "musicDetailHeaderRenderer")) == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectFindRenderer.optJSONObject("title");
        List<JSONObject> listObjects = (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("runs")) == null) ? null : JsonExtKt.objects(jSONArrayOptJSONArray2);
        List<JSONObject> list = t.f10570d;
        if (listObjects == null) {
            listObjects = list;
        }
        String string = o.b1(runsText(listObjects)).toString();
        JSONObject jSONObjectOptJSONObject2 = jSONObjectFindRenderer.optJSONObject("subtitle");
        List<JSONObject> listObjects2 = (jSONObjectOptJSONObject2 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("runs")) == null) ? null : JsonExtKt.objects(jSONArrayOptJSONArray);
        if (listObjects2 != null) {
            list = listObjects2;
        }
        ParsedRefs parsedRefsRefsFromRuns = refsFromRuns(list);
        List<String> listSplitSegments = splitSegments(list);
        Iterator<T> it = listSplitSegments.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!YEAR_RE.d((String) next));
        String str4 = (String) next;
        String string2 = o.b1(runsText(list)).toString();
        if (parsedRefsRefsFromRuns.getArtists().isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplitSegments) {
                if (!E2.l.a((String) obj, str4)) {
                    arrayList.add(obj);
                }
            }
            str = null;
            aVar = null;
            str2 = " • ";
            str3 = null;
            i4 = 62;
            iterable = arrayList;
        } else {
            List<ArtistRef> artists = parsedRefsRefsFromRuns.getArtists();
            aVar = new a(1);
            str3 = null;
            str = null;
            str2 = ", ";
            i4 = 30;
            iterable = artists;
        }
        String strM = p067r2.l.M(iterable, str2, str3, str, aVar, i4);
        List<ArtistRef> artists2 = parsedRefsRefsFromRuns.getArtists();
        ArrayList arrayList2 = new ArrayList(n.y(artists2, 10));
        Iterator<T> it2 = artists2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ArtistRef) it2.next()).getName());
        }
        return new HeaderInfo(string, string2, strM, arrayList2, str4 != null ? N2.v.t0(str4) : null, pickThumb(jSONObjectFindRenderer));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence headerInfo$lambda$56(ArtistRef artistRef) {
        E2.l.e("it", artistRef);
        return artistRef.getName();
    }

    private final boolean isArtistBrowseId(String str) {
        return (str == null || str.length() == 0 || N2.v.s0(str, false, "MPRE") || N2.v.s0(str, false, "VL") || N2.v.s0(str, false, "OLAK") || N2.v.s0(str, false, "FEmusic")) ? false : true;
    }

    private final String languageOf() {
        if ("en".length() != 0) {
            "en".equals(this.refusedLanguage);
        }
        return "en";
    }

    private final PageConfig loadConfig() {
        String str;
        String str2;
        try {
            p pVar = new p();
            pVar.q("https://music.youtube.com/");
            pVar.n("User-Agent", UA);
            pVar.n("Accept-Language", "en-US,en;q=0.9");
            pVar.p("GET", null);
            h hVarA = this.client.a(pVar.h());
            hVarA.f8884g.g(9L, TimeUnit.SECONDS);
            w wVarE = hVarA.e();
            try {
                if (!wVarE.c()) {
                    android.support.v4.media.session.b.C(wVarE, null);
                    return null;
                }
                H1.n nVar = wVarE.f8355j;
                String strJ = nVar != null ? nVar.j() : null;
                String str3 = "";
                if (strJ == null) {
                    strJ = "";
                }
                android.support.v4.media.session.b.C(wVarE, null);
                N2.i iVarB = VERSION_RE.b(0, strJ);
                if (iVarB != null && (str = (String) ((N2.h) iVarB.a()).get(1)) != null) {
                    N2.i iVarB2 = VISITOR_RE.b(0, strJ);
                    String str4 = (iVarB2 == null || (str2 = (String) ((N2.h) iVarB2.a()).get(1)) == null || str2.length() <= 0) ? null : str2;
                    N2.i iVarB3 = REGION_RE.b(0, strJ);
                    String str5 = iVarB3 != null ? (String) ((N2.h) iVarB3.a()).get(1) : null;
                    if (str5 != null) {
                        str3 = str5;
                    }
                    return new PageConfig(str, str4, cleanRegion(str3), System.currentTimeMillis());
                }
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    android.support.v4.media.session.b.C(wVarE, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return null;
        }
        return null;
    }

    private final String navBrowseId(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String strText;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("navigationEndpoint")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("browseEndpoint")) == null || (strText = JsonExtKt.text(jSONObjectOptJSONObject2, "browseId")) == null || strText.length() <= 0) {
            return null;
        }
        return strText;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0046  */
    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    private final RawTrack normalizeItem(JSONObject jSONObject) {
        String strFirstWatchVideoId;
        String str;
        String strText;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("flexColumns");
        List<JSONObject> listRunsOfColumn = runsOfColumn(columnOf(jSONArrayOptJSONArray, 0));
        List<JSONObject> listRunsOfColumn2 = runsOfColumn(columnOf(jSONArrayOptJSONArray, 1));
        String string = o.b1(runsText(listRunsOfColumn)).toString();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("playlistItemData");
        if (jSONObjectOptJSONObject == null || (strText = JsonExtKt.text(jSONObjectOptJSONObject, "videoId")) == null) {
            strFirstWatchVideoId = firstWatchVideoId(listRunsOfColumn);
            if (strFirstWatchVideoId == null) {
                strFirstWatchVideoId = firstWatchVideoId(listRunsOfColumn2);
            }
            str = strFirstWatchVideoId;
        } else {
            if (strText.length() <= 0) {
                strText = null;
            }
            if (strText == null) {
                strFirstWatchVideoId = firstWatchVideoId(listRunsOfColumn);
                if (strFirstWatchVideoId == null) {
                    strFirstWatchVideoId = firstWatchVideoId(listRunsOfColumn2);
                }
                str = strFirstWatchVideoId;
            } else {
                str = strText;
            }
        }
        if (string.length() == 0 || str == null || str.length() == 0) {
            return null;
        }
        ArrayList arrayListV = m.v("");
        Iterator<JSONObject> it = listRunsOfColumn2.iterator();
        while (it.hasNext()) {
            String strText2 = JsonExtKt.text(it.next(), "text");
            if (E2.l.a(o.b1(strText2).toString(), "•")) {
                arrayListV.add("");
            } else {
                arrayListV.set(m.t(arrayListV), p067r2.l.N(arrayListV) + strText2);
            }
        }
        ArrayList arrayList = new ArrayList(n.y(arrayListV, 10));
        Iterator it2 = arrayListV.iterator();
        while (it2.hasNext()) {
            arrayList.add(o.b1((String) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        String str2 = (String) p067r2.l.I(arrayList2);
        if (str2 == null) {
            str2 = "Unknown artist";
        } else {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "Unknown artist";
            }
        }
        String str3 = str2;
        int size = arrayList2.size();
        int clock = 0;
        String str4 = "Single";
        for (int i4 = 1; i4 < size; i4++) {
            if (CLOCK_SEGMENT_RE.d((CharSequence) arrayList2.get(i4))) {
                clock = parseClock((String) arrayList2.get(i4));
            } else if (str4.length() == 0 || str4.equals("Single")) {
                str4 = (String) arrayList2.get(i4);
            }
        }
        String string2 = o.b1(runsText(runsOfColumn(columnOf(jSONArrayOptJSONArray, 2)))).toString();
        return new RawTrack(str, string, Companion.splitArtists(str3), str3, str4, clock, pickThumb(jSONObject), PLAYS_RE.a(string2) ? string2 : null, explicitOf(jSONObject), null, 512, null);
    }

    private final PageConfig pageConfig() {
        PageConfig pageConfig = this.config;
        if (pageConfig != null && System.currentTimeMillis() - pageConfig.getLoadedAt() < CONFIG_TTL_MS) {
            return pageConfig;
        }
        PageConfig pageConfigLoadConfig = loadConfig();
        if (pageConfigLoadConfig == null) {
            pageConfigLoadConfig = new PageConfig(FALLBACK_CLIENT_VERSION, null, "", System.currentTimeMillis() - 21300000);
        }
        this.config = pageConfigLoadConfig;
        return pageConfigLoadConfig;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x010f  */
    /* JADX WARN: Code duplicated, block: B:87:0x012e  */
    private final BrowseCard parseBrowseCard(JSONObject jSONObject) {
        Object next;
        String str;
        String str2;
        String strM;
        String str3;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        String strText;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("title");
        List<JSONObject> listObjects = (jSONObjectOptJSONObject2 == null || (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("runs")) == null) ? null : JsonExtKt.objects(jSONArrayOptJSONArray2);
        List<JSONObject> list = t.f10570d;
        if (listObjects == null) {
            listObjects = list;
        }
        String string = o.b1(runsText(listObjects)).toString();
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("navigationEndpoint");
        if (jSONObjectOptJSONObject3 == null) {
            Iterator<T> it = listObjects.iterator();
            do {
                if (!it.hasNext()) {
                    jSONObjectOptJSONObject3 = null;
                    break;
                }
                jSONObjectOptJSONObject3 = ((JSONObject) it.next()).optJSONObject("navigationEndpoint");
            } while (jSONObjectOptJSONObject3 == null);
        }
        String str4 = (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("browseEndpoint")) == null || (strText = JsonExtKt.text(jSONObjectOptJSONObject, "browseId")) == null || strText.length() <= 0) ? null : strText;
        if (string.length() == 0 || str4 == null || str4.length() == 0 || N2.v.s0(str4, false, "FEmusic")) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("subtitle");
        List<JSONObject> listObjects2 = (jSONObjectOptJSONObject4 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray("runs")) == null) ? null : JsonExtKt.objects(jSONArrayOptJSONArray);
        if (listObjects2 != null) {
            list = listObjects2;
        }
        ParsedRefs parsedRefsRefsFromRuns = refsFromRuns(list);
        List<String> listSplitSegments = splitSegments(list);
        String str5 = (String) p067r2.l.I(listSplitSegments);
        if (str5 == null || !TYPE_LABELS.contains(str5)) {
            str5 = null;
        }
        if (str5 != null) {
            listSplitSegments = p067r2.l.F(listSplitSegments);
        }
        Iterator<T> it2 = listSplitSegments.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!YEAR_RE.d((String) next));
        String str6 = (String) next;
        Integer numT0 = str6 != null ? N2.v.t0(str6) : null;
        String str7 = "Artist";
        if (N2.v.s0(str4, false, "MPRE")) {
            str = "album";
        } else if (N2.v.s0(str4, false, "VL") || N2.v.s0(str4, false, "OLAK")) {
            str = "playlist";
        } else if (N2.v.s0(str4, false, "UC")) {
            str = "artist";
        } else if (E2.l.a(str5, "Album") || E2.l.a(str5, "Single") || E2.l.a(str5, "EP")) {
            str = "album";
        } else if (E2.l.a(str5, "Playlist")) {
            str = "playlist";
        } else if (E2.l.a(str5, "Artist") || E2.l.a(str5, "Profile")) {
            str = "artist";
        } else {
            str = null;
        }
        if (str == null) {
            return null;
        }
        if (parsedRefsRefsFromRuns.getArtists().isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it3 = listSplitSegments.iterator();
            while (it3.hasNext()) {
                String str8 = str7;
                Object next2 = it3.next();
                Iterator it4 = it3;
                if (!E2.l.a((String) next2, str6)) {
                    arrayList.add(next2);
                }
                it3 = it4;
                str7 = str8;
            }
            str2 = str7;
            strM = p067r2.l.M(arrayList, " • ", null, null, null, 62);
            if (strM.length() == 0) {
                strM = "Unknown artist";
            }
        } else {
            strM = p067r2.l.M(parsedRefsRefsFromRuns.getArtists(), ", ", null, null, new a(0), 30);
            str2 = "Artist";
        }
        if (str5 != null) {
            str3 = str5;
        } else if (str.equals("album")) {
            str3 = "Album";
        } else {
            str3 = str.equals("playlist") ? "Playlist" : str2;
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("thumbnailRenderer");
        JSONObject jSONObjectPut = jSONObjectOptJSONObject5 != null ? new JSONObject().put("thumbnail", jSONObjectOptJSONObject5) : null;
        List<ArtistRef> artists = parsedRefsRefsFromRuns.getArtists();
        ArrayList arrayList2 = new ArrayList(n.y(artists, 10));
        Iterator<T> it5 = artists.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((ArtistRef) it5.next()).getName());
        }
        return new BrowseCard(str, str4, string, str3, strM, arrayList2, numT0, pickThumb(jSONObjectPut), explicitOf(jSONObject));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence parseBrowseCard$lambda$41(ArtistRef artistRef) {
        E2.l.e("it", artistRef);
        return artistRef.getName();
    }

    /* JADX WARN: Code duplicated, block: B:127:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:12:0x004d A[PHI: r6
      0x004d: PHI (r6v36 java.lang.String) = (r6v8 java.lang.String), (r6v38 java.lang.String) binds: [B:31:0x008d, B:10:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:130:0x020b A[LOOP:3: B:128:0x0205->B:130:0x020b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x021b  */
    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    private final RawTrack parseBrowseSong(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        String strText;
        String strFirstWatchVideoId;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObjectOptJSONObject6;
        Object next;
        Object next2;
        Object next3;
        String str;
        String strM;
        String str2;
        List listSplitArtists;
        ArrayList arrayList;
        Iterator<T> it;
        JSONObject jSONObjectOptJSONObject7;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("flexColumns");
        int clock = 0;
        List<JSONObject> listRunsOfColumn = runsOfColumn(columnOf(jSONArrayOptJSONArray2, 0));
        List<JSONObject> listRunsOfColumn2 = runsOfColumn(columnOf(jSONArrayOptJSONArray2, 1));
        List<JSONObject> listRunsOfColumn3 = runsOfColumn(columnOf(jSONArrayOptJSONArray2, 2));
        String string = o.b1(runsText(listRunsOfColumn)).toString();
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("playlistItemData");
        if (jSONObjectOptJSONObject8 == null || (strText = JsonExtKt.text(jSONObjectOptJSONObject8, "videoId")) == null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("overlay");
            if (jSONObjectOptJSONObject != null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("musicItemThumbnailOverlayRenderer")) == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("content")) == null || (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("musicPlayButtonRenderer")) == null || (jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("playNavigationEndpoint")) == null || (jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("watchEndpoint")) == null || (strText = JsonExtKt.text(jSONObjectOptJSONObject6, "videoId")) == null || strText.length() <= 0) {
                strText = null;
            }
            if (strText == null) {
                strFirstWatchVideoId = firstWatchVideoId(listRunsOfColumn);
                if (strFirstWatchVideoId == null) {
                    strFirstWatchVideoId = firstWatchVideoId(listRunsOfColumn2);
                }
            } else {
                strFirstWatchVideoId = strText;
            }
        } else {
            if (strText.length() <= 0) {
                strText = null;
            }
            if (strText == null) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("overlay");
                if (jSONObjectOptJSONObject != null) {
                    strText = null;
                } else {
                    strText = null;
                }
                if (strText == null) {
                    strFirstWatchVideoId = firstWatchVideoId(listRunsOfColumn);
                    if (strFirstWatchVideoId == null) {
                        strFirstWatchVideoId = firstWatchVideoId(listRunsOfColumn2);
                    }
                } else {
                    strFirstWatchVideoId = strText;
                }
            } else {
                strFirstWatchVideoId = strText;
            }
        }
        if (string.length() == 0 || strFirstWatchVideoId == null || strFirstWatchVideoId.length() == 0) {
            return null;
        }
        ParsedRefs parsedRefsRefsFromRuns = refsFromRuns(p067r2.l.Q(listRunsOfColumn2, listRunsOfColumn3));
        List<String> listSplitSegments = splitSegments(listRunsOfColumn2);
        String str3 = (String) p067r2.l.I(listSplitSegments);
        if (str3 == null || !TYPE_LABELS.contains(str3)) {
            str3 = null;
        }
        if (str3 != null) {
            listSplitSegments = p067r2.l.F(listSplitSegments);
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("fixedColumns");
        List<JSONObject> listObjects = jSONArrayOptJSONArray3 != null ? JsonExtKt.objects(jSONArrayOptJSONArray3) : null;
        t tVar = t.f10570d;
        if (listObjects == null) {
            listObjects = tVar;
        }
        Iterator<JSONObject> it2 = listObjects.iterator();
        while (it2.hasNext()) {
            JSONObject jSONObjectOptJSONObject9 = it2.next().optJSONObject("musicResponsiveListItemFixedColumnRenderer");
            List<JSONObject> listObjects2 = (jSONObjectOptJSONObject9 == null || (jSONObjectOptJSONObject7 = jSONObjectOptJSONObject9.optJSONObject("text")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject7.optJSONArray("runs")) == null) ? null : JsonExtKt.objects(jSONArrayOptJSONArray);
            if (listObjects2 == null) {
                listObjects2 = tVar;
            }
            String string2 = o.b1(runsText(listObjects2)).toString();
            if (CLOCK_SEGMENT_RE.d(string2)) {
                clock = parseClock(string2);
                break;
            }
        }
        Iterator<T> it3 = listSplitSegments.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (!PLAYS_RE.a((String) next));
        String str4 = (String) next;
        Iterator<T> it4 = listSplitSegments.iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
        } while (!CLOCK_SEGMENT_RE.d((String) next2));
        String str5 = (String) next2;
        if (clock == 0 && str5 != null) {
            clock = parseClock(str5);
        }
        int i4 = clock;
        AlbumRef album = parsedRefsRefsFromRuns.getAlbum();
        if (album == null || (title = album.getTitle()) == null) {
            Iterator<T> it5 = listSplitSegments.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it5.next();
                String str6 = (String) next3;
                if (!E2.l.a(str6, str5) && !E2.l.a(str6, str4) && !YEAR_RE.d(str6)) {
                    break;
                }
            }
            String str7 = (String) next3;
            if (str7 == null) {
                String title = "Single";
                str = title;
            } else {
                str = str7;
            }
        } else {
            str = title;
        }
        if (parsedRefsRefsFromRuns.getArtists().isEmpty()) {
            String str8 = (String) p067r2.l.I(listSplitSegments);
            if (str8 != null) {
                String str9 = str8.equals(str) ? null : str8;
                if (str9 != null) {
                    str2 = str9;
                }
                if (parsedRefsRefsFromRuns.getArtists().isEmpty()) {
                    listSplitArtists = Companion.splitArtists(str2);
                } else {
                    List<ArtistRef> artists = parsedRefsRefsFromRuns.getArtists();
                    arrayList = new ArrayList(n.y(artists, 10));
                    it = artists.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ArtistRef) it.next()).getName());
                    }
                    listSplitArtists = arrayList;
                }
                return new RawTrack(strFirstWatchVideoId, string, listSplitArtists, str2, str, i4, pickThumb(jSONObject), str4, explicitOf(jSONObject), null);
            }
            strM = "Unknown artist";
        } else {
            strM = p067r2.l.M(parsedRefsRefsFromRuns.getArtists(), ", ", null, null, new a(2), 30);
        }
        str2 = strM;
        if (parsedRefsRefsFromRuns.getArtists().isEmpty()) {
            List<ArtistRef> artists2 = parsedRefsRefsFromRuns.getArtists();
            arrayList = new ArrayList(n.y(artists2, 10));
            it = artists2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ArtistRef) it.next()).getName());
            }
            listSplitArtists = arrayList;
        } else {
            listSplitArtists = Companion.splitArtists(str2);
        }
        return new RawTrack(strFirstWatchVideoId, string, listSplitArtists, str2, str, i4, pickThumb(jSONObject), str4, explicitOf(jSONObject), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence parseBrowseSong$lambda$34(ArtistRef artistRef) {
        E2.l.e("it", artistRef);
        return artistRef.getName();
    }

    private final int parseClock(String str) {
        l lVar = CLOCK_RE;
        if (str == null) {
            str = "";
        }
        N2.i iVarB = lVar.b(0, str);
        if (iVarB == null) {
            return 0;
        }
        String str2 = (String) ((N2.h) iVarB.a()).get(3);
        if (str2.length() <= 0) {
            return (Integer.parseInt((String) ((N2.h) iVarB.a()).get(1)) * 60) + Integer.parseInt((String) ((N2.h) iVarB.a()).get(2));
        }
        return Integer.parseInt(str2) + (Integer.parseInt((String) ((N2.h) iVarB.a()).get(2)) * 60) + (Integer.parseInt((String) ((N2.h) iVarB.a()).get(1)) * 3600);
    }

    private final List<RawTrack> pickDiverse(List<RawTrack> list, int i4) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        pickDiverse$fill(list, arrayList, i4, hashSet, this, map, 1);
        if (arrayList.size() < i4) {
            pickDiverse$fill(list, arrayList, i4, hashSet, this, map, 2);
        }
        if (arrayList.size() < i4) {
            pickDiverse$fill(list, arrayList, i4, hashSet, this, map, Log.LOG_LEVEL_OFF);
        }
        return arrayList;
    }

    private static final void pickDiverse$fill(List<RawTrack> list, ArrayList<RawTrack> arrayList, int i4, HashSet<String> hashSet, YtMusicClient ytMusicClient, HashMap<String, Integer> map, int i5) {
        for (RawTrack rawTrack : list) {
            if (arrayList.size() >= i4) {
                return;
            }
            if (!hashSet.contains(rawTrack.getVideoId())) {
                String strPrimaryArtistKey = ytMusicClient.primaryArtistKey(rawTrack);
                Integer num = map.get(strPrimaryArtistKey);
                int iIntValue = num != null ? num.intValue() : 0;
                if (iIntValue < i5) {
                    hashSet.add(rawTrack.getVideoId());
                    map.put(strPrimaryArtistKey, Integer.valueOf(iIntValue + 1));
                    arrayList.add(rawTrack);
                }
            }
        }
    }

    private final String pickThumb(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JsonExtKt.walk$default(jSONObject != null ? jSONObject.optJSONObject("thumbnail") : null, 0, new C0240g2(2, arrayList), 2, null);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((JSONObject) obj).opt("url") instanceof String) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return THUMB_SIZE_RE.e(JsonExtKt.text((JSONObject) p067r2.l.T(arrayList2, new Comparator() { // from class: com.ar.music.app.data.remote.YtMusicClient$pickThumb$$inlined$sortedByDescending$1
            /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: T */
            /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: T */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t4, T t5) {
                return L.h(Integer.valueOf(((JSONObject) t5).optInt("width", 0)), Integer.valueOf(((JSONObject) t4).optInt("width", 0)));
            }
        }).get(0), "url"), "=w544-h544");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y pickThumb$lambda$12(List list, JSONObject jSONObject) {
        List<JSONObject> listObjects;
        E2.l.e("o", jSONObject);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("thumbnails");
        if (jSONArrayOptJSONArray != null && (listObjects = JsonExtKt.objects(jSONArrayOptJSONArray)) != null) {
            Iterator<T> it = listObjects.iterator();
            while (it.hasNext()) {
                list.add((JSONObject) it.next());
            }
        }
        return y.f10150a;
    }

    private final boolean playableLength(RawTrack rawTrack) {
        int durationSec = rawTrack.getDurationSec();
        return durationSec <= 900 && (durationSec <= 0 || durationSec >= 30);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    /* JADX WARN: Code duplicated, block: B:12:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:23:0x0086  */
    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    private final String primaryArtistKey(RawTrack rawTrack) {
        String artistLine;
        int iEnd;
        Matcher matcher;
        ArrayList arrayList;
        List listL;
        String str;
        String str2 = (String) p067r2.l.I(rawTrack.getArtists());
        String str3 = null;
        if (str2 == null) {
            artistLine = rawTrack.getArtistLine();
            Pattern patternCompile = Pattern.compile("[,&]");
            E2.l.d("compile(...)", patternCompile);
            E2.l.e("input", artistLine);
            iEnd = 0;
            o.Q0(0);
            matcher = patternCompile.matcher(artistLine);
            if (matcher.find()) {
                arrayList = new ArrayList(10);
                do {
                    arrayList.add(artistLine.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(artistLine.subSequence(iEnd, artistLine.length()).toString());
                listL = arrayList;
            } else {
                listL = f.l(artistLine.toString());
            }
            str = (String) p067r2.l.I(listL);
            if (str != null && !o.G0(str)) {
                str3 = str;
            }
            if (str3 == null) {
                str2 = "unknown";
            } else {
                str2 = str3;
            }
        } else {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 == null) {
                artistLine = rawTrack.getArtistLine();
                Pattern patternCompile2 = Pattern.compile("[,&]");
                E2.l.d("compile(...)", patternCompile2);
                E2.l.e("input", artistLine);
                iEnd = 0;
                o.Q0(0);
                matcher = patternCompile2.matcher(artistLine);
                if (matcher.find()) {
                    listL = f.l(artistLine.toString());
                } else {
                    arrayList = new ArrayList(10);
                    do {
                        arrayList.add(artistLine.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                    } while (matcher.find());
                    arrayList.add(artistLine.subSequence(iEnd, artistLine.length()).toString());
                    listL = arrayList;
                }
                str = (String) p067r2.l.I(listL);
                if (str != null) {
                    str3 = str;
                }
                if (str3 == null) {
                    str2 = "unknown";
                } else {
                    str2 = str3;
                }
            }
        }
        String lowerCase = o.b1(str2).toString().toLowerCase(Locale.ROOT);
        E2.l.d("toLowerCase(...)", lowerCase);
        return lowerCase;
    }

    private final ParsedRefs refsFromRuns(List<? extends JSONObject> list) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        AlbumRef albumRef = null;
        for (JSONObject jSONObject : list) {
            String strNavBrowseId = navBrowseId(jSONObject);
            String string = o.b1(JsonExtKt.text(jSONObject, "text")).toString();
            if (strNavBrowseId != null && strNavBrowseId.length() != 0 && string.length() != 0 && !string.equals("•") && !string.equals("·")) {
                if (N2.v.s0(strNavBrowseId, false, "MPRE")) {
                    if (albumRef == null) {
                        albumRef = new AlbumRef(strNavBrowseId, string);
                    }
                } else if (isArtistBrowseId(strNavBrowseId) && hashSet.add(strNavBrowseId)) {
                    arrayList.add(new ArtistRef(strNavBrowseId, string));
                }
            }
        }
        return new ParsedRefs(arrayList, albumRef);
    }

    private final String regionOf(PageConfig pageConfig) {
        String region = pageConfig.getRegion();
        if (region.length() == 0) {
            region = "US";
        }
        return region.equals(this.refusedRegion) ? "US" : region;
    }

    private final List<JSONObject> runsOfColumn(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        List<JSONObject> listObjects = (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("musicResponsiveListItemFlexColumnRenderer")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("text")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("runs")) == null) ? null : JsonExtKt.objects(jSONArrayOptJSONArray);
        return listObjects == null ? t.f10570d : listObjects;
    }

    private final String runsText(List<? extends JSONObject> list) {
        return p067r2.l.M(list, "", null, null, new a(3), 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence runsText$lambda$8(JSONObject jSONObject) {
        E2.l.e("it", jSONObject);
        return JsonExtKt.text(jSONObject, "text");
    }

    public static /* synthetic */ List searchSongs$default(YtMusicClient ytMusicClient, String str, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i4 = 20;
        }
        return ytMusicClient.searchSongs(str, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y searchSongs$lambda$22(List list, JSONObject jSONObject) {
        E2.l.e("o", jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("musicResponsiveListItemRenderer");
        if (jSONObjectOptJSONObject != null) {
            list.add(jSONObjectOptJSONObject);
        }
        return y.f10150a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y searchSuggestions$lambda$24(YtMusicClient ytMusicClient, List list, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        E2.l.e("o", jSONObject);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("searchSuggestionRenderer");
        List<JSONObject> listObjects = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("suggestion")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("runs")) == null) ? null : JsonExtKt.objects(jSONArrayOptJSONArray);
        if (listObjects != null) {
            String string = o.b1(ytMusicClient.runsText(listObjects)).toString();
            if (string.length() > 0 && !list.contains(string)) {
                list.add(string);
            }
        }
        return y.f10150a;
    }

    private final String shelfTitle(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONArray jSONArrayOptJSONArray3;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("musicCarouselShelfRenderer");
        List<JSONObject> listObjects = null;
        JSONObject jSONObjectOptJSONObject5 = (jSONObjectOptJSONObject4 == null || (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject4.optJSONObject("header")) == null) ? null : jSONObjectOptJSONObject3.optJSONObject("title");
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("musicShelfRenderer");
        JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.optJSONObject("title") : null;
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("gridRenderer");
        JSONObject jSONObjectOptJSONObject9 = (jSONObjectOptJSONObject8 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject8.optJSONObject("header")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("gridHeaderRenderer")) == null) ? null : jSONObjectOptJSONObject2.optJSONObject("title");
        List<JSONObject> listObjects2 = (jSONObjectOptJSONObject5 == null || (jSONArrayOptJSONArray3 = jSONObjectOptJSONObject5.optJSONArray("runs")) == null) ? null : JsonExtKt.objects(jSONArrayOptJSONArray3);
        List<JSONObject> list = t.f10570d;
        if (listObjects2 == null) {
            listObjects2 = list;
        }
        String string = o.b1(runsText(listObjects2)).toString();
        if (string.length() > 0) {
            return string;
        }
        List<JSONObject> listObjects3 = (jSONObjectOptJSONObject7 == null || (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject7.optJSONArray("runs")) == null) ? null : JsonExtKt.objects(jSONArrayOptJSONArray2);
        if (listObjects3 == null) {
            listObjects3 = list;
        }
        String string2 = o.b1(runsText(listObjects3)).toString();
        if (string2.length() > 0) {
            return string2;
        }
        if (jSONObjectOptJSONObject9 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject9.optJSONArray("runs")) != null) {
            listObjects = JsonExtKt.objects(jSONArrayOptJSONArray);
        }
        if (listObjects != null) {
            list = listObjects;
        }
        return o.b1(runsText(list)).toString();
    }

    private final List<RawTrack> shelfTracks(List<Shelf> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<ShelfItem> items = ((Shelf) it.next()).getItems();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : items) {
                if (obj instanceof ShelfItem.Song) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(n.y(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((ShelfItem.Song) it2.next()).getTrack());
            }
            r.B(arrayList3, arrayList);
        }
        return arrayList;
    }

    private final List<RawTrack> shuffle(List<RawTrack> list) {
        E2.l.e("<this>", list);
        List<RawTrack> listA0 = p067r2.l.a0(list);
        Collections.shuffle(listA0);
        return listA0;
    }

    private final List<PlaylistRef> shufflePlaylists(List<PlaylistRef> list) {
        E2.l.e("<this>", list);
        List<PlaylistRef> listA0 = p067r2.l.a0(list);
        Collections.shuffle(listA0);
        return listA0;
    }

    private final List<String> splitSegments(List<? extends JSONObject> list) {
        ArrayList arrayListV = m.v("");
        Iterator<? extends JSONObject> it = list.iterator();
        while (it.hasNext()) {
            String strText = JsonExtKt.text(it.next(), "text");
            String string = o.b1(strText).toString();
            if (E2.l.a(string, "•") || E2.l.a(string, "·")) {
                arrayListV.add("");
            } else {
                arrayListV.set(m.t(arrayListV), p067r2.l.N(arrayListV) + strText);
            }
        }
        ArrayList arrayList = new ArrayList(n.y(arrayListV, 10));
        Iterator it2 = arrayListV.iterator();
        while (it2.hasNext()) {
            arrayList.add(o.b1((String) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private final String watchVideoId(JSONObject jSONObject) {
        String strText;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("navigationEndpoint")) == null) ? null : jSONObjectOptJSONObject.optJSONObject("watchEndpoint");
        if (jSONObjectOptJSONObject2 == null || (strText = JsonExtKt.text(jSONObjectOptJSONObject2, "videoId")) == null || strText.length() <= 0) {
            return null;
        }
        return strText;
    }

    public final ArtistPage getArtist(String str) throws JSONException, MusicException {
        E2.l.e("browseId", str);
        String string = o.b1(str).toString();
        if (!BROWSE_ID_RE.d(string)) {
            throw new MusicException("not_found", "Invalid browse id.", null, null, 12, null);
        }
        String strConcat = "artist|".concat(string);
        JSONObject jSONObjectPut = new JSONObject().put("browseId", string);
        E2.l.d("put(...)", jSONObjectPut);
        JSONObject jSONObjectBrowseCached = browseCached(strConcat, jSONObjectPut);
        List<Shelf> listExtractShelves = extractShelves(jSONObjectBrowseCached);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listExtractShelves.iterator();
        while (it.hasNext()) {
            r.B(((Shelf) it.next()).getItems(), arrayList);
        }
        HashSet hashSet = new HashSet();
        HeaderInfo headerInfo = headerInfo(jSONObjectBrowseCached);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof ShelfItem.Song) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(n.y(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((ShelfItem.Song) it2.next()).getTrack());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (hashSet.add(((RawTrack) obj2).getVideoId())) {
                arrayList4.add(obj2);
            }
        }
        List listU = p067r2.l.U(arrayList4, 30);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (obj3 instanceof ShelfItem.Card) {
                arrayList5.add(obj3);
            }
        }
        ArrayList arrayList6 = new ArrayList(n.y(arrayList5, 10));
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            arrayList6.add(((ShelfItem.Card) it3.next()).getCard());
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj4 : arrayList6) {
            if (E2.l.a(((BrowseCard) obj4).getKind(), "album")) {
                arrayList7.add(obj4);
            }
        }
        return new ArtistPage(string, headerInfo, listExtractShelves, listU, arrayList7);
    }

    public final List<Shelf> getBrowseShelves(String str, String str2) throws JSONException {
        JSONObject jSONObjectFormDataFor;
        E2.l.e("browseId", str);
        JSONObject jSONObjectPut = new JSONObject().put("browseId", str);
        if (str2 != null && str2.length() != 0 && (jSONObjectFormDataFor = formDataFor(str2)) != null) {
            jSONObjectPut.put("formData", jSONObjectFormDataFor);
        }
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str + "|" + str2;
        E2.l.b(jSONObjectPut);
        return extractShelves(browseCached(str3, jSONObjectPut));
    }

    public final List<Shelf> getCharts(String str) throws JSONException {
        String upperCase;
        if (str == null || str.length() == 0 || !REGION_ONLY_RE.d(str)) {
            upperCase = null;
        } else {
            upperCase = str.toUpperCase(Locale.ROOT);
            E2.l.d("toUpperCase(...)", upperCase);
        }
        JSONObject jSONObjectPut = new JSONObject().put("browseId", "FEmusic_charts");
        if (upperCase != null) {
            jSONObjectPut.put("formData", new JSONObject().put("selectedValues", new JSONArray().put(upperCase)));
        }
        if (upperCase == null) {
            upperCase = "";
        }
        String strConcat = "charts|".concat(upperCase);
        E2.l.b(jSONObjectPut);
        return extractShelves(browseCached(strConcat, jSONObjectPut));
    }

    public final CollectionPage getCollection(String str, boolean z3) throws JSONException, MusicException {
        E2.l.e("browseId", str);
        String string = o.b1(str).toString();
        if (!BROWSE_ID_RE.d(string)) {
            throw new MusicException("not_found", "Invalid browse id.", null, null, 12, null);
        }
        if (z3) {
            string = "VL".concat(o.O0(string, "VL"));
        }
        String strY = j.y("collection|", string);
        JSONObject jSONObjectPut = new JSONObject().put("browseId", string);
        E2.l.d("put(...)", jSONObjectPut);
        JSONObject jSONObjectBrowseCached = browseCached(strY, jSONObjectPut);
        List<Shelf> listExtractShelves = extractShelves(jSONObjectBrowseCached);
        return new CollectionPage(string, headerInfo(jSONObjectBrowseCached), listExtractShelves, shelfTracks(listExtractShelves));
    }

    public final List<Shelf> getHome() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("browseId", "FEmusic_home");
        E2.l.d("put(...)", jSONObjectPut);
        return extractShelves(browseCached("home", jSONObjectPut));
    }

    public final LatestResult getLatestSongs(int i4) {
        Integer num;
        Object objB;
        int iC = E1.b.C(i4, 1, 24);
        int value = Year.now().getValue();
        String strD = p046m0.a.d(value, iC, "latest|", "|");
        synchronized (this.latestCache) {
            CacheEntry<LatestResult> cacheEntry = this.latestCache.get(strD);
            if (cacheEntry != null && System.currentTimeMillis() - cacheEntry.getAt() < RADIO_SEARCH_TTL_MS) {
                return cacheEntry.getValue();
            }
            List listU = m.u(j.g(value, "latest songs "), j.g(value, "new songs "), j.g(value, "new music "));
            ArrayList arrayList = new ArrayList(n.y(listU, 10));
            Iterator it = listU.iterator();
            while (it.hasNext()) {
                try {
                    objB = searchSongs((String) it.next(), iC + 4);
                } catch (Throwable th) {
                    objB = p064q2.a.b(th);
                }
                Object obj = t.f10570d;
                if (objB instanceof k) {
                    objB = obj;
                }
                arrayList.add((List) objB);
            }
            ArrayList arrayList2 = new ArrayList();
            HashSet hashSet = new HashSet();
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                Integer numValueOf = Integer.valueOf(((List) it2.next()).size());
                while (it2.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((List) it2.next()).size());
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
                num = numValueOf;
            } else {
                num = null;
            }
            int iIntValue = num != null ? num.intValue() : 0;
            for (int i5 = 0; i5 < iIntValue; i5++) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    RawTrack rawTrack = (RawTrack) p067r2.l.J(i5, (List) it3.next());
                    if (rawTrack != null && rawTrack.getVideoId().length() != 0 && !hashSet.contains(rawTrack.getVideoId()) && playableLength(rawTrack)) {
                        hashSet.add(rawTrack.getVideoId());
                        arrayList2.add(rawTrack);
                    }
                }
            }
            LatestResult latestResult = new LatestResult(pickDiverse(shuffle(arrayList2), iC), value);
            synchronized (this.latestCache) {
                this.latestCache.put(strD, new CacheEntry<>(System.currentTimeMillis(), latestResult));
            }
            return latestResult;
        }
    }

    public final i getNewReleases() throws JSONException, MusicException {
        JSONObject jSONObjectPut = new JSONObject().put("browseId", "FEmusic_new_releases_albums");
        E2.l.d("put(...)", jSONObjectPut);
        JSONObject jSONObjectBrowseCached = browseCached("new-albums", jSONObjectPut);
        JSONObject jSONObjectPut2 = new JSONObject().put("browseId", "FEmusic_new_releases_videos");
        E2.l.d("put(...)", jSONObjectPut2);
        JSONObject jSONObjectBrowseCached2 = browseCached("new-videos", jSONObjectPut2);
        List<Shelf> listExtractShelves = extractShelves(jSONObjectBrowseCached);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listExtractShelves.iterator();
        while (it.hasNext()) {
            r.B(((Shelf) it.next()).getItems(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof ShelfItem.Card) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(n.y(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((ShelfItem.Card) it2.next()).getCard());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (E2.l.a(((BrowseCard) obj2).getKind(), "album")) {
                arrayList4.add(obj2);
            }
        }
        List<Shelf> listExtractShelves2 = extractShelves(jSONObjectBrowseCached2);
        ArrayList arrayList5 = new ArrayList();
        Iterator<T> it3 = listExtractShelves2.iterator();
        while (it3.hasNext()) {
            r.B(((Shelf) it3.next()).getItems(), arrayList5);
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : arrayList5) {
            if (obj3 instanceof ShelfItem.Song) {
                arrayList6.add(obj3);
            }
        }
        ArrayList arrayList7 = new ArrayList(n.y(arrayList6, 10));
        Iterator it4 = arrayList6.iterator();
        while (it4.hasNext()) {
            arrayList7.add(((ShelfItem.Song) it4.next()).getTrack());
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList8 = new ArrayList();
        for (Object obj4 : arrayList4) {
            if (hashSet.add(((BrowseCard) obj4).getBrowseId())) {
                arrayList8.add(obj4);
            }
        }
        return new i(arrayList8, arrayList7);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ar.music.app.data.remote.RawTrack.copy$default(com.ar.music.app.data.remote.RawTrack, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, boolean, java.lang.String, int, java.lang.Object):com.ar.music.app.data.remote.RawTrack */
    public final RadioResult getRadioTracks(String str, int i4, Set<String> set) {
        Object objB;
        ArrayList arrayList;
        int i5;
        int i6;
        ArrayList arrayList2;
        int i7;
        int i8;
        HashSet hashSet;
        ArrayList arrayList3;
        List<PlaylistRef> list;
        Set set2;
        int i9;
        boolean z3;
        Object objB2;
        Object objB3;
        String str2 = str;
        E2.l.e("moodId", str2);
        E2.l.e("exclude", set);
        if (!MOOD_CATEGORY_TITLES.containsKey(str2)) {
            str2 = "normal";
        }
        String str3 = str2;
        boolean z4 = true;
        int iC = E1.b.C(i4, 1, 30);
        Set<String> set3 = set;
        int i10 = 10;
        ArrayList arrayList4 = new ArrayList(n.y(set3, 10));
        Iterator<T> it = set3.iterator();
        while (it.hasNext()) {
            arrayList4.add(o.O0(o.b1((String) it.next()).toString(), "ytm-"));
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : arrayList4) {
            if (((String) obj).length() > 0) {
                arrayList5.add(obj);
            }
        }
        Set setB0 = p067r2.l.b0(arrayList5);
        List<String> list2 = MOOD_CATEGORY_TITLES.get(str3);
        t tVar = t.f10570d;
        if (list2 == null) {
            list2 = tVar;
        }
        ArrayList arrayList6 = new ArrayList();
        if (!list2.isEmpty()) {
            Iterator<String> it2 = list2.iterator();
            while (it2.hasNext()) {
                try {
                    objB3 = getCategoryPlaylists(it2.next());
                } catch (Throwable th) {
                    objB3 = p064q2.a.b(th);
                }
                if (objB3 instanceof k) {
                    objB3 = tVar;
                }
                arrayList6.addAll((Collection) objB3);
            }
        }
        if (arrayList6.isEmpty()) {
            try {
                objB = getChartPlaylists();
            } catch (Throwable th2) {
                objB = p064q2.a.b(th2);
            }
            if (objB instanceof k) {
                objB = tVar;
            }
            arrayList6.addAll((Collection) objB);
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj2 : arrayList6) {
            if (hashSet2.add(((PlaylistRef) obj2).getBrowseId())) {
                arrayList7.add(obj2);
            }
        }
        List<PlaylistRef> listShufflePlaylists = shufflePlaylists(arrayList7);
        if (listShufflePlaylists.isEmpty()) {
            return new RadioResult(str3, tVar);
        }
        ArrayList arrayList8 = new ArrayList();
        HashSet hashSet3 = new HashSet();
        int iMin = Math.min(listShufflePlaylists.size(), Math.min(Math.max(2, ((int) Math.ceil(((double) iC) / 8.0d)) + 1), 6));
        int i11 = 0;
        int i12 = 0;
        while (i11 < listShufflePlaylists.size() && i12 < iMin) {
            int i13 = i11 + 2;
            List<PlaylistRef> listSubList = listShufflePlaylists.subList(i11, Math.min(i13, listShufflePlaylists.size()));
            ArrayList arrayList9 = new ArrayList(n.y(listSubList, i10));
            Iterator<T> it3 = listSubList.iterator();
            while (it3.hasNext()) {
                try {
                    objB2 = getCollection(((PlaylistRef) it3.next()).getBrowseId(), z4);
                } catch (Throwable th3) {
                    objB2 = p064q2.a.b(th3);
                }
                if (objB2 instanceof k) {
                    objB2 = null;
                }
                arrayList9.add((CollectionPage) objB2);
            }
            int size = arrayList9.size();
            int i14 = 0;
            while (i14 < size) {
                CollectionPage collectionPage = (CollectionPage) arrayList9.get(i14);
                if (collectionPage == null) {
                    i6 = i14;
                    arrayList2 = arrayList9;
                    i7 = i13;
                    i8 = iMin;
                    hashSet = hashSet3;
                    arrayList3 = arrayList8;
                    list = listShufflePlaylists;
                    set2 = setB0;
                    i9 = iC;
                    z3 = z4;
                } else {
                    int i15 = i12 + 1;
                    for (RawTrack rawTrack : collectionPage.getTracks()) {
                        if (rawTrack.getVideoId().length() != 0 && !hashSet3.contains(rawTrack.getVideoId()) && !setB0.contains(rawTrack.getVideoId()) && playableLength(rawTrack)) {
                            hashSet3.add(rawTrack.getVideoId());
                            ArrayList arrayList10 = arrayList8;
                            arrayList10.add(rawTrack.copy((511 & 1) != 0 ? rawTrack.videoId : null, (511 & 2) != 0 ? rawTrack.title : null, (511 & 4) != 0 ? rawTrack.artists : null, (511 & 8) != 0 ? rawTrack.artistLine : null, (511 & 16) != 0 ? rawTrack.albumTitle : null, (511 & 32) != 0 ? rawTrack.durationSec : 0, (511 & 64) != 0 ? rawTrack.artworkUrl : null, (511 & 128) != 0 ? rawTrack.plays : null, (511 & 256) != 0 ? rawTrack.explicit : false, (511 & 512) != 0 ? rawTrack.mood : str3));
                            arrayList8 = arrayList10;
                            setB0 = setB0;
                            z4 = z4;
                            arrayList9 = arrayList9;
                            i13 = i13;
                            iMin = iMin;
                            hashSet3 = hashSet3;
                            listShufflePlaylists = listShufflePlaylists;
                            i14 = i14;
                            iC = iC;
                        }
                    }
                    i6 = i14;
                    arrayList2 = arrayList9;
                    i7 = i13;
                    i8 = iMin;
                    hashSet = hashSet3;
                    arrayList3 = arrayList8;
                    list = listShufflePlaylists;
                    set2 = setB0;
                    i9 = iC;
                    z3 = z4;
                    i12 = i15;
                }
                i14 = i6 + 1;
                arrayList8 = arrayList3;
                setB0 = set2;
                z4 = z3;
                arrayList9 = arrayList2;
                i13 = i7;
                iMin = i8;
                hashSet3 = hashSet;
                listShufflePlaylists = list;
                iC = i9;
            }
            int i16 = i13;
            int i17 = iMin;
            HashSet hashSet4 = hashSet3;
            arrayList = arrayList8;
            List<PlaylistRef> list3 = listShufflePlaylists;
            Set set4 = setB0;
            int i18 = iC;
            boolean z5 = z4;
            ArrayList arrayList11 = new ArrayList(n.y(arrayList, 10));
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                arrayList11.add(primaryArtistKey((RawTrack) it4.next()));
            }
            i5 = i18;
            int i19 = i5 * 2;
            if (p067r2.l.b0(arrayList11).size() >= i19 && arrayList.size() >= i19) {
                return new RadioResult(str3, pickDiverse(shuffle(arrayList), i5));
            }
            arrayList8 = arrayList;
            i10 = 10;
            iC = i5;
            setB0 = set4;
            z4 = z5;
            i11 = i16;
            iMin = i17;
            hashSet3 = hashSet4;
            listShufflePlaylists = list3;
        }
        arrayList = arrayList8;
        i5 = iC;
        return new RadioResult(str3, pickDiverse(shuffle(arrayList), i5));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:178:0x0210 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:179:0x020b */
    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r0v18. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r2v1. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r5v31. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [q2.k] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.ar.music.app.data.remote.YtMusicClient] */
    public final List<RawTrack> getRecommendations(List<String> list, List<String> list2, List<String> list3, int i4) {
        Object obj;
        Integer numValueOf;
        ?? B3;
        Object objB;
        E2.l.e("moods", list);
        E2.l.e("artists", list2);
        E2.l.e("exclude", list3);
        int iC = E1.b.C(i4, 1, 30);
        ArrayList arrayList = new ArrayList(n.y(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(o.O0(o.b1((String) it.next()).toString(), "ytm-"));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((String) obj2).length() > 0) {
                arrayList2.add(obj2);
            }
        }
        Set setB0 = p067r2.l.b0(arrayList2);
        ArrayList arrayList3 = new ArrayList(n.y(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String lowerCase = o.b1((String) it2.next()).toString().toLowerCase(Locale.ROOT);
            E2.l.d("toLowerCase(...)", lowerCase);
            arrayList3.add(lowerCase);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (MOOD_CATEGORY_TITLES.containsKey((String) obj3)) {
                arrayList4.add(obj3);
            }
        }
        List listU = p067r2.l.U(p067r2.l.E(arrayList4), 2);
        List listE = p067r2.l.E(list2);
        ArrayList arrayList5 = new ArrayList(n.y(listE, 10));
        Iterator it3 = listE.iterator();
        while (it3.hasNext()) {
            arrayList5.add(o.b1((String) it3.next()).toString());
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj4 : arrayList5) {
            if (((String) obj4).length() > 0) {
                arrayList6.add(obj4);
            }
        }
        List<String> listU2 = p067r2.l.U(arrayList6, 2);
        int iMax = !listU.isEmpty() ? Math.max(5, (int) Math.ceil((((double) iC) * 0.72d) / ((double) listU.size()))) : 0;
        ArrayList arrayList7 = new ArrayList(n.y(listU, 10));
        Iterator it4 = listU.iterator();
        while (true) {
            boolean zHasNext = it4.hasNext();
            obj = t.f10570d;
            if (!zHasNext) {
                break;
            }
            try {
                objB = getRadioTracks((String) it4.next(), iMax + 2, setB0).getTracks();
            } catch (Throwable th) {
                objB = p064q2.a.b(th);
            }
            if (!(objB instanceof k)) {
                obj = objB;
            }
            arrayList7.add((List) obj);
        }
        ArrayList arrayList8 = new ArrayList(n.y(listU2, 10));
        for (String str : listU2) {
            try {
                String lowerCase2 = str.toLowerCase(Locale.ROOT);
                E2.l.d("toLowerCase(...)", lowerCase2);
                List<RawTrack> listSearchSongs = searchSongs(str + " songs", 8);
                B3 = new ArrayList();
                for (Object obj5 : listSearchSongs) {
                    RawTrack rawTrack = (RawTrack) obj5;
                    String lowerCase3 = rawTrack.getArtistLine().toLowerCase(Locale.ROOT);
                    E2.l.d("toLowerCase(...)", lowerCase3);
                    if (o.v0(lowerCase3, lowerCase2, false)) {
                        B3.add(obj5);
                        break;
                    }
                    List<String> artists = rawTrack.getArtists();
                    if (artists == null || !artists.isEmpty()) {
                        Iterator it5 = artists.iterator();
                        while (it5.hasNext()) {
                            String lowerCase4 = ((String) it5.next()).toLowerCase(Locale.ROOT);
                            E2.l.d("toLowerCase(...)", lowerCase4);
                            if (o.v0(lowerCase4, lowerCase2, false)) {
                                B3.add(obj5);
                                break;
                                break;
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                B3 = p064q2.a.b(th2);
            }
            if (B3 instanceof k) {
                B3 = obj;
            }
            arrayList8.add((List) B3);
        }
        ArrayList arrayList9 = new ArrayList();
        Iterator it6 = arrayList7.iterator();
        Integer numValueOf2 = null;
        if (it6.hasNext()) {
            numValueOf = Integer.valueOf(((List) it6.next()).size());
            while (it6.hasNext()) {
                Integer numValueOf3 = Integer.valueOf(((List) it6.next()).size());
                if (numValueOf.compareTo(numValueOf3) < 0) {
                    numValueOf = numValueOf3;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        for (int i5 = 0; i5 < iIntValue; i5++) {
            Iterator it7 = arrayList7.iterator();
            while (it7.hasNext()) {
                RawTrack rawTrack2 = (RawTrack) p067r2.l.J(i5, (List) it7.next());
                if (rawTrack2 != null) {
                    arrayList9.add(rawTrack2);
                }
            }
        }
        ArrayList arrayList10 = new ArrayList();
        Iterator it8 = arrayList8.iterator();
        if (it8.hasNext()) {
            numValueOf2 = Integer.valueOf(((List) it8.next()).size());
            while (it8.hasNext()) {
                Integer numValueOf4 = Integer.valueOf(((List) it8.next()).size());
                if (numValueOf2.compareTo(numValueOf4) < 0) {
                    numValueOf2 = numValueOf4;
                }
            }
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
        for (int i6 = 0; i6 < iIntValue2; i6++) {
            Iterator it9 = arrayList8.iterator();
            while (it9.hasNext()) {
                RawTrack rawTrack3 = (RawTrack) p067r2.l.J(i6, (List) it9.next());
                if (rawTrack3 != null) {
                    arrayList10.add(rawTrack3);
                }
            }
        }
        ArrayList arrayList11 = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i7 >= arrayList9.size() && i8 >= arrayList10.size()) {
                break;
            }
            for (int i9 = 0; i9 < 2 && i7 < arrayList9.size(); i9++) {
                arrayList11.add(arrayList9.get(i7));
                i7++;
            }
            if (i8 < arrayList10.size()) {
                arrayList11.add(arrayList10.get(i8));
                i8++;
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList12 = new ArrayList();
        for (Object obj6 : arrayList11) {
            RawTrack rawTrack4 = (RawTrack) obj6;
            if (rawTrack4.getVideoId().length() != 0 && !setB0.contains(rawTrack4.getVideoId()) && hashSet.add(rawTrack4.getVideoId()) && playableLength(rawTrack4)) {
                arrayList12.add(obj6);
            }
        }
        return pickDiverse(arrayList12, iC);
    }

    public final TrendingResult getTrendingSongs(int i4) {
        Object objB;
        Object objB2;
        int iC = E1.b.C(i4, 1, 24);
        String strG = j.g(iC, "trending|");
        synchronized (this.trendingCache) {
            CacheEntry<TrendingResult> cacheEntry = this.trendingCache.get(strG);
            if (cacheEntry != null && System.currentTimeMillis() - cacheEntry.getAt() < 300000) {
                return cacheEntry.getValue();
            }
            try {
                objB = getChartPlaylists();
            } catch (Throwable th) {
                objB = p064q2.a.b(th);
            }
            Object obj = t.f10570d;
            if (objB instanceof k) {
                objB = obj;
            }
            for (PlaylistRef playlistRef : p067r2.l.U((List) objB, 3)) {
                try {
                    CollectionPage collection = getCollection(playlistRef.getBrowseId(), true);
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    for (RawTrack rawTrack : collection.getTracks()) {
                        if (rawTrack.getVideoId().length() != 0 && !hashSet.contains(rawTrack.getVideoId()) && playableLength(rawTrack)) {
                            hashSet.add(rawTrack.getVideoId());
                            arrayList.add(rawTrack);
                            if (arrayList.size() >= iC) {
                                break;
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        String title = playlistRef.getTitle();
                        if (title.length() == 0) {
                            title = "Popular right now";
                        }
                        TrendingResult trendingResult = new TrendingResult(title, arrayList);
                        synchronized (this.trendingCache) {
                            this.trendingCache.put(strG, new CacheEntry<>(System.currentTimeMillis(), trendingResult));
                        }
                        return trendingResult;
                    }
                    continue;
                } catch (Exception unused) {
                    continue;
                }
            }
            try {
                objB2 = getRadioTracks$default(this, "normal", iC, null, 4, null);
            } catch (Throwable th2) {
                objB2 = p064q2.a.b(th2);
            }
            if (objB2 instanceof k) {
                objB2 = null;
            }
            RadioResult radioResult = (RadioResult) objB2;
            List<RawTrack> tracks = radioResult != null ? radioResult.getTracks() : null;
            if (tracks == null) {
                tracks = t.f10570d;
            }
            TrendingResult trendingResult2 = new TrendingResult("Popular right now", tracks);
            synchronized (this.trendingCache) {
                this.trendingCache.put(strG, new CacheEntry<>(System.currentTimeMillis(), trendingResult2));
            }
            return trendingResult2;
        }
    }

    public final boolean ping() {
        PageConfig pageConfigLoadConfig = loadConfig();
        if (pageConfigLoadConfig == null) {
            return false;
        }
        this.config = pageConfigLoadConfig;
        return true;
    }

    public final List<RawTrack> searchSongs(String str, int i4) throws JSONException, MusicException {
        E2.l.e("query", str);
        String strA1 = o.a1(ProfileKt.PROFILE_BIO_MAX, o.b1(str).toString());
        if (strA1.length() == 0) {
            return t.f10570d;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("query", strA1);
        jSONObject.put("params", PARAM_SONGS);
        JSONObject jSONObjectCall = call("search", jSONObject);
        ArrayList arrayList = new ArrayList();
        JsonExtKt.walk$default(jSONObjectCall, 0, new C0240g2(4, arrayList), 2, null);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int iC = E1.b.C(i4, 1, 40);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            RawTrack rawTrackNormalizeItem = normalizeItem((JSONObject) it.next());
            if (rawTrackNormalizeItem != null && hashSet.add(rawTrackNormalizeItem.getVideoId())) {
                arrayList2.add(rawTrackNormalizeItem);
                if (arrayList2.size() >= iC) {
                    break;
                }
            }
        }
        return arrayList2;
    }

    public final List<String> searchSuggestions(String str) throws JSONException, MusicException {
        E2.l.e("input", str);
        String strA1 = o.a1(120, o.b1(str).toString());
        if (strA1.length() == 0) {
            return t.f10570d;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("input", strA1);
        JSONObject jSONObjectCall = call("music/get_search_suggestions", jSONObject);
        ArrayList arrayList = new ArrayList();
        JsonExtKt.walk$default(jSONObjectCall, 0, new R2.c(this, arrayList, 11), 2, null);
        return p067r2.l.U(arrayList, 8);
    }

    public static final class PlaylistRef {
        private final String artworkUrl;
        private final String browseId;
        private final String title;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public PlaylistRef(String str, String str2, String str3) {
            E2.l.e("browseId", str);
            E2.l.e("title", str2);
            this.browseId = str;
            this.title = str2;
            this.artworkUrl = str3;
        }

        public static /* synthetic */ PlaylistRef copy$default(PlaylistRef playlistRef, String str, String str2, String str3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = playlistRef.browseId;
            }
            if ((i4 & 2) != 0) {
                str2 = playlistRef.title;
            }
            if ((i4 & 4) != 0) {
                str3 = playlistRef.artworkUrl;
            }
            return playlistRef.copy(str, str2, str3);
        }

        public final String component1() {
            return this.browseId;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.artworkUrl;
        }

        public final PlaylistRef copy(String str, String str2, String str3) {
            E2.l.e("browseId", str);
            E2.l.e("title", str2);
            return new PlaylistRef(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlaylistRef)) {
                return false;
            }
            PlaylistRef playlistRef = (PlaylistRef) obj;
            return E2.l.a(this.browseId, playlistRef.browseId) && E2.l.a(this.title, playlistRef.title) && E2.l.a(this.artworkUrl, playlistRef.artworkUrl);
        }

        public final String getArtworkUrl() {
            return this.artworkUrl;
        }

        public final String getBrowseId() {
            return this.browseId;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iB = j.b(this.browseId.hashCode() * 31, 31, this.title);
            String str = this.artworkUrl;
            return iB + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            String str = this.browseId;
            String str2 = this.title;
            return j.n(j.q("PlaylistRef(browseId=", str, ", title=", str2, ", artworkUrl="), this.artworkUrl, ")");
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
          (r1v0 java.lang.String)
          (r2v0 java.lang.String)
          (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0000: ARITH (r4v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r3v0 java.lang.String))
         A[MD:(java.lang.String, java.lang.String, java.lang.String):void (m)] (LINE:5) call: com.ar.music.app.data.remote.YtMusicClient.PlaylistRef.<init>(java.lang.String, java.lang.String, java.lang.String):void type: THIS */
        public /* synthetic */ PlaylistRef(String str, String str2, String str3, int i4, g gVar) {
            this(str, str2, (i4 & 4) != 0 ? null : str3);
        }
    }
}
