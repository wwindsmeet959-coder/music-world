package com.ar.music.app.data.remote;

import B.j;
import D0.p;
import E2.g;
import N2.l;
import N2.o;
import N2.u;
import N2.v;
import Q2.AbstractC0180y;
import androidx.media3.extractor.text.ttml.TtmlNode;
import h3.n;
import h3.s;
import h3.w;
import java.io.EOFException;
import java.io.IOException;
import java.net.UnknownHostException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import l3.h;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p013d1.L;
import p064q2.i;
import p067r2.m;
import p067r2.q;
import p067r2.t;
import p067r2.x;
import p079u2.d;
import w2.c;
import w2.e;

/* JADX INFO: loaded from: classes.dex */
public final class LrcLibClient {
    private static final long MIN_INTERVAL_MS = 250;
    private static final long MISS_TTL_MS = 1800000;
    private static final long SYNCED_TTL_MS = 21600000;
    private final String base;
    private volatile long blockedUntil;
    private final HashMap<String, CacheEntry> cache;
    private final s client;
    private final Y2.a gate;
    private long lastAsked;
    private int refusals;
    private final String userAgent;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final l LINE_BREAK = new l("\\r?\\n");
    private static final l LINE_TS = new l("\\[(\\d{1,3}):(\\d{2})(?:[.:](\\d{1,3}))?\\]");
    private static final l WORD_TS = new l("<(\\d{1,3}):(\\d{2})(?:[.:](\\d{1,3}))?>");
    private static final l META_TAG = new l("^\\[(ti|ar|al|au|by|offset|length|re|ve|tool|encoding|language|#):", 0);
    private static final l OFFSET_TAG = new l("^\\[offset:\\s*([+-]?\\d+)\\s*\\]$", 0);
    private static final l COMBINING_RE = new l("[\\u0300-\\u036f]");
    private static final l BRACKET_ROUND_RE = new l("\\((?:from|feat\\.?|ft\\.?|with|remaster(?:ed)?|live|version|edit|music video)[^)]*\\)", 0);
    private static final l BRACKET_SQUARE_RE = new l("\\[[^\\]]*\\]");
    private static final l DASH_SUFFIX_RE = new l("\\s+-\\s+.*$");
    private static final l NON_WORD_RE = new l("[^a-z0-9\\u3040-\\u30ff\\u4e00-\\u9fff\\uac00-\\ud7af]+");
    private static final l WHITESPACE_RE = new l("\\s+");
    private static final l TRAILING_WS_RE = new l("\\s+$");

    public static final class CacheEntry {
        private final long at;
        private final long ttl;
        private final JSONObject value;

        public CacheEntry(long j4, long j5, JSONObject jSONObject) {
            E2.l.e("value", jSONObject);
            this.at = j4;
            this.ttl = j5;
            this.value = jSONObject;
        }

        public static /* synthetic */ CacheEntry copy$default(CacheEntry cacheEntry, long j4, long j5, JSONObject jSONObject, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                j4 = cacheEntry.at;
            }
            long j6 = j4;
            if ((i4 & 2) != 0) {
                j5 = cacheEntry.ttl;
            }
            long j7 = j5;
            if ((i4 & 4) != 0) {
                jSONObject = cacheEntry.value;
            }
            return cacheEntry.copy(j6, j7, jSONObject);
        }

        public final long component1() {
            return this.at;
        }

        public final long component2() {
            return this.ttl;
        }

        public final JSONObject component3() {
            return this.value;
        }

        public final CacheEntry copy(long j4, long j5, JSONObject jSONObject) {
            E2.l.e("value", jSONObject);
            return new CacheEntry(j4, j5, jSONObject);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CacheEntry)) {
                return false;
            }
            CacheEntry cacheEntry = (CacheEntry) obj;
            return this.at == cacheEntry.at && this.ttl == cacheEntry.ttl && E2.l.a(this.value, cacheEntry.value);
        }

        public final long getAt() {
            return this.at;
        }

        public final long getTtl() {
            return this.ttl;
        }

        public final JSONObject getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode() + p046m0.a.c(Long.hashCode(this.at) * 31, this.ttl, 31);
        }

        public String toString() {
            return "CacheEntry(at=" + this.at + ", ttl=" + this.ttl + ", value=" + this.value + ")";
        }
    }

    public static final class Companion {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.ar.music.app.data.remote.LrcLibClient.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    public static final class Want {
        private final String album;
        private final String artist;
        private final int durationSec;
        private final String title;

        public Want(String str, String str2, String str3, int i4) {
            E2.l.e("title", str);
            E2.l.e("artist", str2);
            this.title = str;
            this.artist = str2;
            this.album = str3;
            this.durationSec = i4;
        }

        public static /* synthetic */ Want copy$default(Want want, String str, String str2, String str3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                str = want.title;
            }
            if ((i5 & 2) != 0) {
                str2 = want.artist;
            }
            if ((i5 & 4) != 0) {
                str3 = want.album;
            }
            if ((i5 & 8) != 0) {
                i4 = want.durationSec;
            }
            return want.copy(str, str2, str3, i4);
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.artist;
        }

        public final String component3() {
            return this.album;
        }

        public final int component4() {
            return this.durationSec;
        }

        public final Want copy(String str, String str2, String str3, int i4) {
            E2.l.e("title", str);
            E2.l.e("artist", str2);
            return new Want(str, str2, str3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Want)) {
                return false;
            }
            Want want = (Want) obj;
            return E2.l.a(this.title, want.title) && E2.l.a(this.artist, want.artist) && E2.l.a(this.album, want.album) && this.durationSec == want.durationSec;
        }

        public final String getAlbum() {
            return this.album;
        }

        public final String getArtist() {
            return this.artist;
        }

        public final int getDurationSec() {
            return this.durationSec;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int iB = j.b(this.title.hashCode() * 31, 31, this.artist);
            String str = this.album;
            return Integer.hashCode(this.durationSec) + ((iB + (str == null ? 0 : str.hashCode())) * 31);
        }

        public String toString() {
            String str = this.title;
            String str2 = this.artist;
            String str3 = this.album;
            int i4 = this.durationSec;
            StringBuilder sbQ = j.q("Want(title=", str, ", artist=", str2, ", album=");
            sbQ.append(str3);
            sbQ.append(", durationSec=");
            sbQ.append(i4);
            sbQ.append(")");
            return sbQ.toString();
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.remote.LrcLibClient$lookupLyrics$1, reason: invalid class name */
    @e(c = "com.ar.music.app.data.remote.LrcLibClient", f = "LrcLibClient.kt", l = {125, 145}, m = "lookupLyrics")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(d dVar) {
            super(dVar);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LrcLibClient.this.lookupLyrics(null, null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.ar.music.app.data.remote.LrcLibClient$lrclibGet$1, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.ar.music.app.data.remote.LrcLibClient", f = "LrcLibClient.kt", l = {540, 198}, m = "lrclibGet")
    public static final class C05371 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C05371(d dVar) {
            super(dVar);
        }

        @Override // w2.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LrcLibClient.this.lrclibGet(null, null, this);
        }
    }

    public LrcLibClient(s sVar) {
        E2.l.e("client", sVar);
        this.client = sVar;
        this.base = "https://lrclib.net";
        this.userAgent = "AR-MUSIC/1.0 (Android music app; lyrics via LRCLIB)";
        this.gate = Y2.d.a();
        this.cache = new HashMap<>();
    }

    private final double artistMatch(String str, String str2) {
        String strNormText = normText(str);
        String strNormText2 = normText(str2);
        if (strNormText.length() == 0 || strNormText2.length() == 0) {
            return 0.0d;
        }
        List listF = WHITESPACE_RE.f(strNormText);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (((String) obj).length() > 1) {
                arrayList.add(obj);
            }
        }
        List listF2 = WHITESPACE_RE.f(strNormText2);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listF2) {
            if (((String) obj2).length() > 1) {
                arrayList2.add(obj2);
            }
        }
        Set setB0 = p067r2.l.b0(arrayList2);
        if (arrayList.isEmpty()) {
            return 0.0d;
        }
        Iterator it = arrayList.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            if (setB0.contains((String) it.next())) {
                i4++;
            }
        }
        if (o.v0(strNormText2, strNormText, false) || o.v0(strNormText, strNormText2, false)) {
            return 1.0d;
        }
        return ((double) i4) / ((double) Math.max(1, Math.min(arrayList.size(), setB0.size())));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x020a A[LOOP:1: B:100:0x0204->B:102:0x020a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x0154  */
    /* JADX WARN: Code duplicated, block: B:69:0x0169  */
    /* JADX WARN: Code duplicated, block: B:72:0x0184  */
    /* JADX WARN: Code duplicated, block: B:74:0x0187  */
    /* JADX WARN: Code duplicated, block: B:78:0x0190 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x01b7 A[EDGE_INSN: B:88:0x01b7->B:89:0x01ba BREAK  A[LOOP:0: B:83:0x019d->B:115:?]] */
    /* JADX WARN: Code duplicated, block: B:91:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f2  */
    private final JSONObject buildDoc(JSONObject jSONObject) throws JSONException {
        String str;
        String str2;
        String str3;
        boolean z3;
        List<LrcLine> lrc$app_release;
        t tVar;
        List<String> listTrimBlankLines;
        boolean z4;
        Object objOpt;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        Iterator<T> it;
        JSONObject jSONObject2;
        Object objOpt2;
        JSONObject jSONObjectPut = new JSONObject().put("name", "LRCLIB").put("url", "https://lrclib.net");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("title", JsonExtKt.text(jSONObject, "trackName"));
        jSONObject3.put("artist", JsonExtKt.text(jSONObject, "artistName"));
        jSONObject3.put("album", (jSONObject.opt("albumName") == null || jSONObject.opt("albumName") == JSONObject.NULL) ? JSONObject.NULL : JsonExtKt.text(jSONObject, "albumName"));
        jSONObject3.put("durationSec", numberOrZero(jSONObject, "duration"));
        if (jSONObject.optBoolean("instrumental", false)) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("found", true);
            jSONObject4.put("provider", "lrclib");
            jSONObject4.put("attribution", jSONObjectPut);
            Object objOpt3 = jSONObject.opt(TtmlNode.ATTR_ID);
            if (objOpt3 == null) {
                objOpt3 = JSONObject.NULL;
            }
            jSONObject4.put(TtmlNode.ATTR_ID, objOpt3);
            jSONObject4.put("synced", false);
            jSONObject4.put("instrumental", true);
            jSONObject4.put("hasWordSync", false);
            jSONObject4.put("lines", new JSONArray());
            jSONObject4.put("plain", new JSONArray());
            jSONObject4.put("matched", jSONObject3);
            return jSONObject4;
        }
        List<LrcLine> lrc$app_release2 = parseLrc$app_release(JsonExtKt.text(jSONObject, "syncedLyrics"));
        boolean z5 = (lrc$app_release2 == null || lrc$app_release2.isEmpty()) ? false : true;
        if (!z5) {
            Object objOpt4 = jSONObject.opt("lyricsfile");
            str = "matched";
            if (objOpt4 != null && objOpt4 != JSONObject.NULL) {
                try {
                    if (objOpt4 instanceof JSONObject) {
                        jSONObject2 = (JSONObject) objOpt4;
                        str2 = "plain";
                        str3 = "lines";
                    } else {
                        if (objOpt4 instanceof String) {
                            str2 = "plain";
                            str3 = "lines";
                            try {
                                if (v.s0(o.c1((String) objOpt4).toString(), false, "{")) {
                                    jSONObject2 = new JSONObject((String) objOpt4);
                                }
                            } catch (Exception unused) {
                                lrc$app_release = lrc$app_release2;
                                z3 = z5;
                                tVar = t.f10570d;
                                if (z3) {
                                    listTrimBlankLines = tVar;
                                } else {
                                    listTrimBlankLines = tVar;
                                }
                                if (z3) {
                                }
                                if (z3) {
                                    z4 = false;
                                    break;
                                }
                                z4 = false;
                                break;
                                JSONObject jSONObject5 = new JSONObject();
                                List<String> list = listTrimBlankLines;
                                jSONObject5.put("found", true);
                                jSONObject5.put("provider", "lrclib");
                                jSONObject5.put("attribution", jSONObjectPut);
                                objOpt = jSONObject.opt(TtmlNode.ATTR_ID);
                                if (objOpt == null) {
                                    objOpt = JSONObject.NULL;
                                }
                                jSONObject5.put(TtmlNode.ATTR_ID, objOpt);
                                jSONObject5.put("synced", z3);
                                jSONObject5.put("estimated", false);
                                jSONObject5.put("instrumental", false);
                                jSONObject5.put("hasWordSync", z4);
                                if (z3) {
                                    if (lrc$app_release == null) {
                                        lrc$app_release = tVar;
                                    }
                                    jSONArray = linesToJson(lrc$app_release);
                                } else {
                                    jSONArray = new JSONArray();
                                }
                                jSONObject5.put(str3, jSONArray);
                                jSONArray2 = new JSONArray();
                                it = list.iterator();
                                while (it.hasNext()) {
                                    jSONArray2.put((String) it.next());
                                }
                                jSONObject5.put(str2, jSONArray2);
                                jSONObject5.put(str, jSONObject3);
                                return jSONObject5;
                            }
                        } else {
                            str2 = "plain";
                            str3 = "lines";
                        }
                        jSONObject2 = null;
                    }
                    if (jSONObject2 == null || (objOpt2 = jSONObject2.opt("syncedLyrics")) == null) {
                        objOpt2 = jSONObject2 != null ? jSONObject2.opt("lrc") : null;
                        if (objOpt2 == null) {
                            objOpt2 = jSONObject2 != null ? jSONObject2.opt("lyrics") : null;
                        }
                    }
                    if (objOpt2 instanceof String) {
                        lrc$app_release = parseLrc$app_release((String) objOpt2);
                        if (lrc$app_release != null) {
                            try {
                                if (lrc$app_release.isEmpty()) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                            } catch (Exception unused2) {
                                z3 = z5;
                            }
                        } else {
                            z3 = false;
                        }
                    }
                } catch (Exception unused3) {
                    str2 = "plain";
                    str3 = "lines";
                }
                tVar = t.f10570d;
                if (z3 || JsonExtKt.text(jSONObject, "plainLyrics").length() <= 0) {
                    listTrimBlankLines = tVar;
                } else {
                    listTrimBlankLines = trimBlankLines(LINE_BREAK.f(JsonExtKt.text(jSONObject, "plainLyrics")));
                }
                if (z3 && listTrimBlankLines.isEmpty()) {
                    return null;
                }
                if (z3 && lrc$app_release != null && !lrc$app_release.isEmpty()) {
                    Iterator it2 = lrc$app_release.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z4 = false;
                            break;
                        }
                        if (!((LrcLine) it2.next()).getWords().isEmpty()) {
                            z4 = true;
                            break;
                        }
                    }
                } else {
                    z4 = false;
                    break;
                }
                JSONObject jSONObject6 = new JSONObject();
                List<String> list2 = listTrimBlankLines;
                jSONObject6.put("found", true);
                jSONObject6.put("provider", "lrclib");
                jSONObject6.put("attribution", jSONObjectPut);
                objOpt = jSONObject.opt(TtmlNode.ATTR_ID);
                if (objOpt == null) {
                    objOpt = JSONObject.NULL;
                }
                jSONObject6.put(TtmlNode.ATTR_ID, objOpt);
                jSONObject6.put("synced", z3);
                jSONObject6.put("estimated", false);
                jSONObject6.put("instrumental", false);
                jSONObject6.put("hasWordSync", z4);
                if (z3) {
                    if (lrc$app_release == null) {
                        lrc$app_release = tVar;
                    }
                    jSONArray = linesToJson(lrc$app_release);
                } else {
                    jSONArray = new JSONArray();
                }
                jSONObject6.put(str3, jSONArray);
                jSONArray2 = new JSONArray();
                it = list2.iterator();
                while (it.hasNext()) {
                    jSONArray2.put((String) it.next());
                }
                jSONObject6.put(str2, jSONArray2);
                jSONObject6.put(str, jSONObject3);
                return jSONObject6;
            }
            z3 = z5;
            lrc$app_release = lrc$app_release2;
            tVar = t.f10570d;
            if (z3) {
                listTrimBlankLines = tVar;
            } else {
                listTrimBlankLines = tVar;
            }
            if (z3) {
            }
            if (z3) {
                z4 = false;
                break;
            }
            z4 = false;
            break;
            JSONObject jSONObject7 = new JSONObject();
            List<String> list3 = listTrimBlankLines;
            jSONObject7.put("found", true);
            jSONObject7.put("provider", "lrclib");
            jSONObject7.put("attribution", jSONObjectPut);
            objOpt = jSONObject.opt(TtmlNode.ATTR_ID);
            if (objOpt == null) {
                objOpt = JSONObject.NULL;
            }
            jSONObject7.put(TtmlNode.ATTR_ID, objOpt);
            jSONObject7.put("synced", z3);
            jSONObject7.put("estimated", false);
            jSONObject7.put("instrumental", false);
            jSONObject7.put("hasWordSync", z4);
            if (z3) {
                if (lrc$app_release == null) {
                    lrc$app_release = tVar;
                }
                jSONArray = linesToJson(lrc$app_release);
            } else {
                jSONArray = new JSONArray();
            }
            jSONObject7.put(str3, jSONArray);
            jSONArray2 = new JSONArray();
            it = list3.iterator();
            while (it.hasNext()) {
                jSONArray2.put((String) it.next());
            }
            jSONObject7.put(str2, jSONArray2);
            jSONObject7.put(str, jSONObject3);
            return jSONObject7;
        }
        str = "matched";
        str2 = "plain";
        str3 = "lines";
        z3 = z5;
        lrc$app_release = lrc$app_release2;
        tVar = t.f10570d;
        if (z3) {
            listTrimBlankLines = tVar;
        } else {
            listTrimBlankLines = tVar;
        }
        if (z3) {
        }
        if (z3) {
            z4 = false;
            break;
        }
        z4 = false;
        break;
        JSONObject jSONObject8 = new JSONObject();
        List<String> list4 = listTrimBlankLines;
        jSONObject8.put("found", true);
        jSONObject8.put("provider", "lrclib");
        jSONObject8.put("attribution", jSONObjectPut);
        objOpt = jSONObject.opt(TtmlNode.ATTR_ID);
        if (objOpt == null) {
            objOpt = JSONObject.NULL;
        }
        jSONObject8.put(TtmlNode.ATTR_ID, objOpt);
        jSONObject8.put("synced", z3);
        jSONObject8.put("estimated", false);
        jSONObject8.put("instrumental", false);
        jSONObject8.put("hasWordSync", z4);
        if (z3) {
            if (lrc$app_release == null) {
                lrc$app_release = tVar;
            }
            jSONArray = linesToJson(lrc$app_release);
        } else {
            jSONArray = new JSONArray();
        }
        jSONObject8.put(str3, jSONArray);
        jSONArray2 = new JSONArray();
        it = list4.iterator();
        while (it.hasNext()) {
            jSONArray2.put((String) it.next());
        }
        jSONObject8.put(str2, jSONArray2);
        jSONObject8.put(str, jSONObject3);
        return jSONObject8;
    }

    private final String buildUrl(String str, Map<String, String> map) throws EOFException {
        String str2 = this.base + str;
        E2.l.e("<this>", str2);
        n nVar = new n();
        nVar.c(null, str2);
        n nVarF = nVar.a().f();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            E2.l.e("name", key);
            if (nVarF.f8259g == null) {
                nVarF.f8259g = new ArrayList();
            }
            ArrayList arrayList = nVarF.f8259g;
            E2.l.b(arrayList);
            arrayList.add(h3.b.b(key, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, 219));
            ArrayList arrayList2 = nVarF.f8259g;
            E2.l.b(arrayList2);
            arrayList2.add(value != null ? h3.b.b(value, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, 219) : null);
        }
        return nVarF.a().f8269h;
    }

    private final long fracToMs(String str) {
        if (str == null || str.length() == 0) {
            return 0L;
        }
        Long lU0 = v.u0(o.a1(3, str + "000"));
        if (lU0 != null) {
            return lU0.longValue();
        }
        return 0L;
    }

    private final JSONArray linesToJson(List<LrcLine> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (LrcLine lrcLine : list) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("startMs", lrcLine.getStartMs());
            if (lrcLine.getEndMs() != null) {
                jSONObject.put("endMs", lrcLine.getEndMs());
            }
            jSONObject.put("text", lrcLine.getText());
            JSONArray jSONArray2 = new JSONArray();
            for (LrcWord lrcWord : lrcLine.getWords()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("startMs", lrcWord.getStartMs());
                if (lrcWord.getEndMs() != null) {
                    jSONObject2.put("endMs", lrcWord.getEndMs());
                }
                jSONObject2.put("text", lrcWord.getText());
                jSONArray2.put(jSONObject2);
            }
            jSONObject.put("words", jSONArray2);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x010c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0110  */
    /* JADX WARN: Code duplicated, block: B:47:0x0114 A[Catch: all -> 0x0121, TryCatch #1 {all -> 0x0121, blocks: (B:41:0x0106, B:47:0x0114, B:49:0x011c, B:53:0x0126, B:55:0x012d, B:57:0x0137, B:59:0x013d, B:61:0x0147, B:62:0x0150, B:64:0x0167, B:65:0x0185, B:63:0x0152, B:66:0x0186, B:68:0x018c, B:70:0x0193, B:74:0x019d, B:76:0x01ad, B:77:0x01b4, B:82:0x01c4, B:83:0x01d1, B:84:0x01d2, B:85:0x01f1), top: B:101:0x0106, outer: #4, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x011c A[Catch: all -> 0x0121, TryCatch #1 {all -> 0x0121, blocks: (B:41:0x0106, B:47:0x0114, B:49:0x011c, B:53:0x0126, B:55:0x012d, B:57:0x0137, B:59:0x013d, B:61:0x0147, B:62:0x0150, B:64:0x0167, B:65:0x0185, B:63:0x0152, B:66:0x0186, B:68:0x018c, B:70:0x0193, B:74:0x019d, B:76:0x01ad, B:77:0x01b4, B:82:0x01c4, B:83:0x01d1, B:84:0x01d2, B:85:0x01f1), top: B:101:0x0106, outer: #4, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0125  */
    /* JADX WARN: Code duplicated, block: B:55:0x012d A[Catch: all -> 0x0121, TryCatch #1 {all -> 0x0121, blocks: (B:41:0x0106, B:47:0x0114, B:49:0x011c, B:53:0x0126, B:55:0x012d, B:57:0x0137, B:59:0x013d, B:61:0x0147, B:62:0x0150, B:64:0x0167, B:65:0x0185, B:63:0x0152, B:66:0x0186, B:68:0x018c, B:70:0x0193, B:74:0x019d, B:76:0x01ad, B:77:0x01b4, B:82:0x01c4, B:83:0x01d1, B:84:0x01d2, B:85:0x01f1), top: B:101:0x0106, outer: #4, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0152 A[Catch: all -> 0x0121, TryCatch #1 {all -> 0x0121, blocks: (B:41:0x0106, B:47:0x0114, B:49:0x011c, B:53:0x0126, B:55:0x012d, B:57:0x0137, B:59:0x013d, B:61:0x0147, B:62:0x0150, B:64:0x0167, B:65:0x0185, B:63:0x0152, B:66:0x0186, B:68:0x018c, B:70:0x0193, B:74:0x019d, B:76:0x01ad, B:77:0x01b4, B:82:0x01c4, B:83:0x01d1, B:84:0x01d2, B:85:0x01f1), top: B:101:0x0106, outer: #4, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0186 A[Catch: all -> 0x0121, TryCatch #1 {all -> 0x0121, blocks: (B:41:0x0106, B:47:0x0114, B:49:0x011c, B:53:0x0126, B:55:0x012d, B:57:0x0137, B:59:0x013d, B:61:0x0147, B:62:0x0150, B:64:0x0167, B:65:0x0185, B:63:0x0152, B:66:0x0186, B:68:0x018c, B:70:0x0193, B:74:0x019d, B:76:0x01ad, B:77:0x01b4, B:82:0x01c4, B:83:0x01d1, B:84:0x01d2, B:85:0x01f1), top: B:101:0x0106, outer: #4, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x018c A[Catch: all -> 0x0121, TryCatch #1 {all -> 0x0121, blocks: (B:41:0x0106, B:47:0x0114, B:49:0x011c, B:53:0x0126, B:55:0x012d, B:57:0x0137, B:59:0x013d, B:61:0x0147, B:62:0x0150, B:64:0x0167, B:65:0x0185, B:63:0x0152, B:66:0x0186, B:68:0x018c, B:70:0x0193, B:74:0x019d, B:76:0x01ad, B:77:0x01b4, B:82:0x01c4, B:83:0x01d1, B:84:0x01d2, B:85:0x01f1), top: B:101:0x0106, outer: #4, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0193 A[Catch: all -> 0x0121, TryCatch #1 {all -> 0x0121, blocks: (B:41:0x0106, B:47:0x0114, B:49:0x011c, B:53:0x0126, B:55:0x012d, B:57:0x0137, B:59:0x013d, B:61:0x0147, B:62:0x0150, B:64:0x0167, B:65:0x0185, B:63:0x0152, B:66:0x0186, B:68:0x018c, B:70:0x0193, B:74:0x019d, B:76:0x01ad, B:77:0x01b4, B:82:0x01c4, B:83:0x01d1, B:84:0x01d2, B:85:0x01f1), top: B:101:0x0106, outer: #4, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0198  */
    /* JADX WARN: Code duplicated, block: B:73:0x019b  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ad A[Catch: all -> 0x0121, Exception -> 0x01c4, TryCatch #5 {Exception -> 0x01c4, blocks: (B:74:0x019d, B:76:0x01ad, B:77:0x01b4), top: B:107:0x019d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01b4 A[Catch: all -> 0x0121, Exception -> 0x01c4, TRY_LEAVE, TryCatch #5 {Exception -> 0x01c4, blocks: (B:74:0x019d, B:76:0x01ad, B:77:0x01b4), top: B:107:0x019d, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d2 A[Catch: all -> 0x0121, TryCatch #1 {all -> 0x0121, blocks: (B:41:0x0106, B:47:0x0114, B:49:0x011c, B:53:0x0126, B:55:0x012d, B:57:0x0137, B:59:0x013d, B:61:0x0147, B:62:0x0150, B:64:0x0167, B:65:0x0185, B:63:0x0152, B:66:0x0186, B:68:0x018c, B:70:0x0193, B:74:0x019d, B:76:0x01ad, B:77:0x01b4, B:82:0x01c4, B:83:0x01d1, B:84:0x01d2, B:85:0x01f1), top: B:101:0x0106, outer: #4, inners: #5 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x01d2, please report this as an issue */
    public final Object lrclibGet(String str, Map<String, String> map, d dVar) throws Throwable {
        C05371 c05371;
        Map<String, String> map2;
        LrcLibClient lrcLibClient;
        String str2;
        Y2.a aVar;
        Y2.a aVar2;
        String str3;
        Map<String, String> map3;
        String str4;
        LrcLibClient lrcLibClient2;
        w wVarE;
        int i4;
        H1.n nVar;
        String strJ;
        Object jSONObject;
        String strB;
        Double dK0;
        double dPow;
        double d4;
        double dDoubleValue;
        if (dVar instanceof C05371) {
            c05371 = (C05371) dVar;
            int i5 = c05371.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c05371.label = i5 - Integer.MIN_VALUE;
            } else {
                c05371 = new C05371(dVar);
            }
        } else {
            c05371 = new C05371(dVar);
        }
        Object obj = c05371.result;
        p083v2.a aVar3 = p083v2.a.f12117d;
        int i6 = c05371.label;
        try {
            if (i6 == 0) {
                p064q2.a.e(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis < this.blockedUntil) {
                    throw new LyricsProblem("rate_limited", "LRCLIB asked us to slow down.", new Long(this.blockedUntil - jCurrentTimeMillis));
                }
                Y2.a aVar4 = this.gate;
                c05371.L$0 = this;
                c05371.L$1 = str;
                map2 = map;
                c05371.L$2 = map2;
                c05371.L$3 = aVar4;
                c05371.label = 1;
                Y2.c cVar = (Y2.c) aVar4;
                if (cVar.c(null, c05371) == aVar3) {
                    return aVar3;
                }
                lrcLibClient = this;
                str2 = str;
                aVar = cVar;
            } else if (i6 == 1) {
                aVar = (Y2.a) c05371.L$3;
                map2 = (Map) c05371.L$2;
                str2 = (String) c05371.L$1;
                lrcLibClient = (LrcLibClient) c05371.L$0;
                p064q2.a.e(obj);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (Y2.a) c05371.L$3;
                map3 = (Map) c05371.L$2;
                str4 = (String) c05371.L$1;
                lrcLibClient2 = (LrcLibClient) c05371.L$0;
                try {
                    p064q2.a.e(obj);
                    str3 = "LRCLIB asked us to slow down.";
                    lrcLibClient = lrcLibClient2;
                    map2 = map3;
                    str2 = str4;
                    lrcLibClient.lastAsked = System.currentTimeMillis();
                    String strBuildUrl = lrcLibClient.buildUrl(str2, map2);
                    p pVar = new p();
                    pVar.q(strBuildUrl);
                    pVar.n("User-Agent", lrcLibClient.userAgent);
                    pVar.n("Accept", "application/json");
                    pVar.p("GET", null);
                    h hVarA = lrcLibClient.client.a(pVar.h());
                    hVarA.f8884g.g(9L, TimeUnit.SECONDS);
                    try {
                        wVarE = hVarA.e();
                        try {
                            i4 = wVarE.f8352g;
                            if (i4 == 404) {
                                if (i4 == 429) {
                                    strB = w.b(wVarE, "Retry-After");
                                    if (strB != null) {
                                        dK0 = u.k0(strB);
                                    } else {
                                        dK0 = null;
                                    }
                                    lrcLibClient.refusals++;
                                    if (dK0 != null) {
                                        dDoubleValue = dK0.doubleValue();
                                        if (!Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue) || dK0.doubleValue() <= 0.0d) {
                                            dPow = Math.pow(2.0d, Math.min(lrcLibClient.refusals - 1, 4));
                                            d4 = 30000.0d;
                                        } else {
                                            dPow = dK0.doubleValue();
                                            d4 = 1000.0d;
                                        }
                                    } else {
                                        dPow = Math.pow(2.0d, Math.min(lrcLibClient.refusals - 1, 4));
                                        d4 = 30000.0d;
                                    }
                                    long jI = G2.a.I(Math.min(600000.0d, dPow * d4));
                                    lrcLibClient.blockedUntil = System.currentTimeMillis() + jI;
                                    throw new LyricsProblem("rate_limited", str3, new Long(jI));
                                }
                                if (wVarE.c()) {
                                    throw new LyricsProblem("failed", "LRCLIB answered " + wVarE.f8352g + ".", null, 4, null);
                                }
                                lrcLibClient.refusals = 0;
                                nVar = wVarE.f8355j;
                                if (nVar != null) {
                                    strJ = nVar.j();
                                } else {
                                    strJ = null;
                                }
                                if (strJ == null) {
                                    strJ = "";
                                }
                                try {
                                    if (v.s0(o.c1(strJ).toString(), false, "[")) {
                                        jSONObject = new JSONArray(strJ);
                                    } else {
                                        jSONObject = new JSONObject(strJ);
                                    }
                                } catch (Exception unused) {
                                    throw new LyricsProblem("failed", "LRCLIB returned an unreadable answer.", null, 4, null);
                                }
                                th = th;
                                ((Y2.c) aVar2).e(null);
                                throw th;
                            }
                            jSONObject = null;
                            android.support.v4.media.session.b.C(wVarE, null);
                            ((Y2.c) aVar2).e(null);
                            return jSONObject;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                android.support.v4.media.session.b.C(wVarE, th);
                                throw th2;
                            }
                        }
                    } catch (UnknownHostException unused2) {
                        throw new LyricsProblem("offline", "Cannot reach LRCLIB.", null, 4, null);
                    } catch (IOException unused3) {
                        throw new LyricsProblem("failed", "LRCLIB request failed.", null, 4, null);
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            str3 = "LRCLIB asked us to slow down.";
            if (jCurrentTimeMillis2 < lrcLibClient.blockedUntil) {
                throw new LyricsProblem("rate_limited", str3, new Long(lrcLibClient.blockedUntil - jCurrentTimeMillis2));
            }
            long jCurrentTimeMillis3 = (lrcLibClient.lastAsked + MIN_INTERVAL_MS) - System.currentTimeMillis();
            if (jCurrentTimeMillis3 > 0) {
                c05371.L$0 = lrcLibClient;
                c05371.L$1 = str2;
                c05371.L$2 = map2;
                c05371.L$3 = aVar;
                c05371.label = 2;
                if (AbstractC0180y.f(jCurrentTimeMillis3, c05371) == aVar3) {
                    return aVar3;
                }
                aVar2 = aVar;
                map3 = map2;
                str4 = str2;
                lrcLibClient2 = lrcLibClient;
                lrcLibClient = lrcLibClient2;
                map2 = map3;
                str2 = str4;
            } else {
                aVar2 = aVar;
            }
            lrcLibClient.lastAsked = System.currentTimeMillis();
            String strBuildUrl2 = lrcLibClient.buildUrl(str2, map2);
            p pVar2 = new p();
            pVar2.q(strBuildUrl2);
            pVar2.n("User-Agent", lrcLibClient.userAgent);
            pVar2.n("Accept", "application/json");
            pVar2.p("GET", null);
            h hVarA2 = lrcLibClient.client.a(pVar2.h());
            hVarA2.f8884g.g(9L, TimeUnit.SECONDS);
            wVarE = hVarA2.e();
            i4 = wVarE.f8352g;
            if (i4 == 404) {
                if (i4 == 429) {
                    strB = w.b(wVarE, "Retry-After");
                    if (strB != null) {
                        dK0 = u.k0(strB);
                    } else {
                        dK0 = null;
                    }
                    lrcLibClient.refusals++;
                    if (dK0 != null) {
                        dDoubleValue = dK0.doubleValue();
                        if (Double.isInfinite(dDoubleValue)) {
                            dPow = Math.pow(2.0d, Math.min(lrcLibClient.refusals - 1, 4));
                            d4 = 30000.0d;
                        } else {
                            dPow = Math.pow(2.0d, Math.min(lrcLibClient.refusals - 1, 4));
                            d4 = 30000.0d;
                        }
                    } else {
                        dPow = Math.pow(2.0d, Math.min(lrcLibClient.refusals - 1, 4));
                        d4 = 30000.0d;
                    }
                    long jI2 = G2.a.I(Math.min(600000.0d, dPow * d4));
                    lrcLibClient.blockedUntil = System.currentTimeMillis() + jI2;
                    throw new LyricsProblem("rate_limited", str3, new Long(jI2));
                }
                if (wVarE.c()) {
                    throw new LyricsProblem("failed", "LRCLIB answered " + wVarE.f8352g + ".", null, 4, null);
                }
                lrcLibClient.refusals = 0;
                nVar = wVarE.f8355j;
                if (nVar != null) {
                    strJ = nVar.j();
                } else {
                    strJ = null;
                }
                if (strJ == null) {
                    strJ = "";
                }
                if (v.s0(o.c1(strJ).toString(), false, "[")) {
                    jSONObject = new JSONArray(strJ);
                } else {
                    jSONObject = new JSONObject(strJ);
                }
                th = th3;
                ((Y2.c) aVar2).e(null);
                throw th;
            }
            jSONObject = null;
            android.support.v4.media.session.b.C(wVarE, null);
            ((Y2.c) aVar2).e(null);
            return jSONObject;
        } catch (Throwable th4) {
            th = th4;
            aVar2 = aVar;
        }
    }

    private final String normText(String str) {
        if (str == null) {
            str = "";
        }
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        E2.l.b(strNormalize);
        String lowerCase = COMBINING_RE.e(strNormalize, "").toLowerCase(Locale.ROOT);
        E2.l.d("toLowerCase(...)", lowerCase);
        return o.b1(NON_WORD_RE.e(DASH_SUFFIX_RE.e(BRACKET_SQUARE_RE.e(BRACKET_ROUND_RE.e(lowerCase, " "), " "), " "), " ")).toString();
    }

    private final double numberOrZero(JSONObject jSONObject, String str) {
        Double dK0;
        Object objOpt = jSONObject.opt(str);
        if (objOpt == null || objOpt == JSONObject.NULL) {
            return 0.0d;
        }
        if (objOpt instanceof Number) {
            return ((Number) objOpt).doubleValue();
        }
        if (!(objOpt instanceof String) || (dK0 = u.k0((String) objOpt)) == null) {
            return 0.0d;
        }
        return dK0.doubleValue();
    }

    private final i parseWords(String str) {
        ArrayList<LrcWord> arrayList = new ArrayList();
        M2.h hVar = new M2.h(l.c(WORD_TS, str));
        int i4 = 0;
        LrcWord lrcWord = null;
        while (hVar.hasNext()) {
            N2.i iVar = (N2.i) hVar.next();
            String strSubstring = str.substring(i4, iVar.b().f2462d);
            E2.l.d("substring(...)", strSubstring);
            if (lrcWord != null) {
                lrcWord.setText(lrcWord.getText() + strSubstring);
            }
            i4 = iVar.b().f2463e + 1;
            String str2 = (String) ((N2.h) iVar.a()).get(1);
            String str3 = (String) ((N2.h) iVar.a()).get(2);
            Object obj = ((N2.h) iVar.a()).get(3);
            if (((String) obj).length() <= 0) {
                obj = null;
            }
            lrcWord = new LrcWord(tsToMs(str2, str3, (String) obj), null, "", 2, null);
            arrayList.add(lrcWord);
        }
        if (lrcWord != null) {
            String text = lrcWord.getText();
            String strSubstring2 = str.substring(i4);
            E2.l.d("substring(...)", strSubstring2);
            lrcWord.setText(text + strSubstring2);
        }
        String strE = WORD_TS.e(str, "");
        Pattern patternCompile = Pattern.compile("[ \\t]+");
        E2.l.d("compile(...)", patternCompile);
        String strReplaceAll = patternCompile.matcher(strE).replaceAll(" ");
        E2.l.d("replaceAll(...)", strReplaceAll);
        String string = o.b1(strReplaceAll).toString();
        ArrayList arrayList2 = new ArrayList();
        for (LrcWord lrcWord2 : arrayList) {
            String string2 = o.b1(WHITESPACE_RE.e(lrcWord2.getText(), " ")).toString();
            LrcWord lrcWord3 = string2.length() > 0 ? new LrcWord(lrcWord2.getStartMs(), null, string2, 2, null) : null;
            if (lrcWord3 != null) {
                arrayList2.add(lrcWord3);
            }
        }
        return new i(string, arrayList2);
    }

    private final String rawText(Object obj) {
        return (obj == null || obj == JSONObject.NULL) ? "" : obj.toString();
    }

    private final double scoreRecord(JSONObject jSONObject, Want want) {
        double durationSec = want.getDurationSec();
        double dNumberOrZero = numberOrZero(jSONObject, "duration");
        double dAbs = (durationSec <= 0.0d || dNumberOrZero <= 0.0d) ? 0.0d : Math.abs(durationSec - dNumberOrZero);
        if (durationSec > 0.0d && dNumberOrZero > 0.0d && dAbs > Math.max(10.0d, durationSec * 0.06d)) {
            return 0.0d;
        }
        double dTitleMatch = titleMatch(want.getTitle(), JsonExtKt.text(jSONObject, "trackName"));
        double dArtistMatch = artistMatch(want.getArtist(), JsonExtKt.text(jSONObject, "artistName"));
        if (dTitleMatch < 0.5d || dArtistMatch < 0.34d) {
            return 0.0d;
        }
        double dMax = (dArtistMatch * 28.0d) + (dTitleMatch * 45.0d);
        if (o.b1(JsonExtKt.text(jSONObject, "syncedLyrics")).toString().length() > 0 || o.b1(rawText(jSONObject.opt("lyricsfile"))).toString().length() > 0) {
            dMax += 26.0d;
        }
        if (jSONObject.optBoolean("hasWordSync", false)) {
            dMax += 8.0d;
        }
        if (durationSec > 0.0d && dNumberOrZero > 0.0d) {
            dMax += Math.max(0.0d, 16.0d - (dAbs * 2.2d));
        }
        return (want.getAlbum() == null || JsonExtKt.text(jSONObject, "albumName").length() <= 0 || !E2.l.a(normText(want.getAlbum()), normText(JsonExtKt.text(jSONObject, "albumName")))) ? dMax : dMax + 6.0d;
    }

    private final double titleMatch(String str, String str2) {
        int i4 = 0;
        String strNormText = normText(str);
        String strNormText2 = normText(str2);
        if (strNormText.length() == 0 || strNormText2.length() == 0) {
            return 0.0d;
        }
        if (strNormText.equals(strNormText2)) {
            return 1.0d;
        }
        if (o.v0(strNormText, strNormText2, false) || o.v0(strNormText2, strNormText, false)) {
            return 0.8d;
        }
        Set setB0 = p067r2.l.b0(o.S0(strNormText, new char[]{' '}));
        Set setB1 = p067r2.l.b0(o.S0(strNormText2, new char[]{' '}));
        Iterator it = setB0.iterator();
        while (it.hasNext()) {
            if (setB1.contains((String) it.next())) {
                i4++;
            }
        }
        return ((double) i4) / ((double) Math.max(setB0.size(), setB1.size()));
    }

    private final List<String> trimBlankLines(List<String> list) {
        int i4;
        ArrayList arrayList = new ArrayList(p067r2.n.y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(TRAILING_WS_RE.e((String) it.next(), ""));
        }
        ArrayList arrayListZ = p067r2.l.Z(arrayList);
        while (true) {
            i4 = 0;
            if (arrayListZ.isEmpty() || o.b1((String) p067r2.l.H(arrayListZ)).toString().length() != 0) {
                break;
            }
            arrayListZ.remove(0);
        }
        while (!arrayListZ.isEmpty() && o.b1((String) p067r2.l.N(arrayListZ)).toString().length() == 0) {
            arrayListZ.remove(arrayListZ.size() - 1);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListZ) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                m.x();
                throw null;
            }
            if (o.b1((String) obj).toString().length() > 0 || (i4 > 0 && o.b1((String) arrayListZ.get(i4 - 1)).toString().length() > 0)) {
                arrayList2.add(obj);
            }
            i4 = i5;
        }
        return arrayList2;
    }

    private final long tsToMs(String str, String str2, String str3) {
        return (Long.parseLong(str2) * 1000) + (Long.parseLong(str) * 60000) + fracToMs(str3);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0278 A[PHI: r4
      0x0278: PHI (r4v20 org.json.JSONObject) = 
      (r4v19 org.json.JSONObject)
      (r4v19 org.json.JSONObject)
      (r4v19 org.json.JSONObject)
      (r4v19 org.json.JSONObject)
      (r4v19 org.json.JSONObject)
      (r4v21 org.json.JSONObject)
     binds: [B:93:0x0200, B:95:0x0206, B:114:0x0256, B:116:0x025f, B:125:0x027b, B:123:0x0277] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:128:0x0280 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0282  */
    /* JADX WARN: Code duplicated, block: B:130:0x029e  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:140:0x02cf A[Catch: all -> 0x0310, TryCatch #0 {all -> 0x0310, blocks: (B:138:0x02b4, B:140:0x02cf, B:141:0x02fa, B:143:0x0300, B:146:0x0312, B:147:0x0316, B:149:0x031c), top: B:157:0x02b4 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0300 A[Catch: all -> 0x0310, LOOP:1: B:141:0x02fa->B:143:0x0300, LOOP_END, TryCatch #0 {all -> 0x0310, blocks: (B:138:0x02b4, B:140:0x02cf, B:141:0x02fa, B:143:0x0300, B:146:0x0312, B:147:0x0316, B:149:0x031c), top: B:157:0x02b4 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x031c A[Catch: all -> 0x0310, LOOP:2: B:147:0x0316->B:149:0x031c, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0310, blocks: (B:138:0x02b4, B:140:0x02cf, B:141:0x02fa, B:143:0x0300, B:146:0x0312, B:147:0x0316, B:149:0x031c), top: B:157:0x02b4 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x02b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:94:0x0202  */
    public final Object lookupLyrics(String str, String str2, String str3, int i4, d dVar) {
        AnonymousClass1 anonymousClass1;
        String string;
        String string2;
        String string3;
        double d4;
        LrcLibClient lrcLibClient;
        String str4;
        Want want;
        JSONObject jSONObjectBuildDoc;
        JSONObject jSONObject;
        Object objLrclibGet;
        JSONObject jSONObject2;
        LrcLibClient lrcLibClient2;
        long j4;
        long j5;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        JSONArray jSONArray;
        if (dVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) dVar;
            int i5 = anonymousClass1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i5 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(dVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(dVar);
        }
        Object objLrclibGet2 = anonymousClass1.result;
        p083v2.a aVar = p083v2.a.f12117d;
        int i6 = anonymousClass1.label;
        if (i6 != 0) {
            if (i6 == 1) {
                string3 = (String) anonymousClass1.L$4;
                want = (Want) anonymousClass1.L$3;
                string2 = (String) anonymousClass1.L$2;
                string = (String) anonymousClass1.L$1;
                lrcLibClient = (LrcLibClient) anonymousClass1.L$0;
                p064q2.a.e(objLrclibGet2);
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jSONObject2 = (JSONObject) anonymousClass1.L$4;
                jSONObject = (JSONObject) anonymousClass1.L$3;
                str4 = (String) anonymousClass1.L$2;
                want = (Want) anonymousClass1.L$1;
                lrcLibClient2 = (LrcLibClient) anonymousClass1.L$0;
                p064q2.a.e(objLrclibGet2);
                d4 = 0.0d;
            }
            if (objLrclibGet2 instanceof JSONArray) {
                jSONArray = (JSONArray) objLrclibGet2;
            } else {
                jSONArray = null;
            }
            if (jSONArray != null || jSONArray.length() <= 0) {
                lrcLibClient = lrcLibClient2;
                jSONObjectBuildDoc = jSONObject2;
            } else {
                int length = jSONArray.length();
                JSONObject jSONObject3 = null;
                for (int i7 = 0; i7 < length; i7++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                    if (jSONObjectOptJSONObject != null && (JsonExtKt.text(jSONObjectOptJSONObject, "syncedLyrics").length() != 0 || JsonExtKt.text(jSONObjectOptJSONObject, "plainLyrics").length() != 0 || jSONObjectOptJSONObject.optBoolean("instrumental", false) || lrcLibClient2.rawText(jSONObjectOptJSONObject.opt("lyricsfile")).length() != 0)) {
                        double dScoreRecord = lrcLibClient2.scoreRecord(jSONObjectOptJSONObject, want);
                        if (dScoreRecord > d4) {
                            jSONObject3 = jSONObjectOptJSONObject;
                            d4 = dScoreRecord;
                        }
                    }
                }
                if (jSONObject3 == null || d4 < 45.0d) {
                    lrcLibClient = lrcLibClient2;
                    jSONObjectBuildDoc = jSONObject2;
                } else {
                    jSONObjectBuildDoc = lrcLibClient2.buildDoc(jSONObject3);
                    if (jSONObjectBuildDoc != null && (jSONObjectBuildDoc.optBoolean("synced", false) || jSONObjectBuildDoc.optBoolean("instrumental", false))) {
                        jSONObject = jSONObjectBuildDoc;
                    } else if (jSONObjectBuildDoc != null) {
                        lrcLibClient = lrcLibClient2;
                    }
                    lrcLibClient = lrcLibClient2;
                    jSONObjectBuildDoc = jSONObject2;
                }
            }
            if (jSONObject == null) {
                jSONObjectBuildDoc = jSONObject;
            } else if (jSONObjectBuildDoc == null) {
                jSONObjectBuildDoc = new JSONObject().put("found", false).put("provider", "lrclib").put("reason", "not_found");
            }
            if (jSONObjectBuildDoc.optBoolean("found", false)) {
                j4 = SYNCED_TTL_MS;
            } else {
                j4 = MISS_TTL_MS;
            }
            j5 = j4;
            synchronized (lrcLibClient.cache) {
                try {
                    lrcLibClient.cache.put(str4, new CacheEntry(System.currentTimeMillis(), j5, jSONObjectBuildDoc));
                    if (lrcLibClient.cache.size() > 400) {
                        Set<Map.Entry<String, CacheEntry>> setEntrySet = lrcLibClient.cache.entrySet();
                        E2.l.d("<get-entries>(...)", setEntrySet);
                        List listU = p067r2.l.U(p067r2.l.T(setEntrySet, new Comparator() { // from class: com.ar.music.app.data.remote.LrcLibClient$lookupLyrics$lambda$6$$inlined$sortedBy$1
                            @Override // java.util.Comparator
                            public final int compare(T t4, T t5) {
                                return L.h(Long.valueOf(((LrcLibClient.CacheEntry) ((Map.Entry) t4).getValue()).getAt()), Long.valueOf(((LrcLibClient.CacheEntry) ((Map.Entry) t5).getValue()).getAt()));
                            }
                        }), 100);
                        arrayList = new ArrayList(p067r2.n.y(listU, 10));
                        it = listU.iterator();
                        while (it.hasNext()) {
                            arrayList.add((String) ((Map.Entry) it.next()).getKey());
                        }
                        it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            lrcLibClient.cache.remove((String) it2.next());
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return jSONObjectBuildDoc;
        }
        p064q2.a.e(objLrclibGet2);
        string = o.b1(str).toString();
        string2 = o.b1(str2).toString();
        String string4 = o.b1(str3).toString();
        int i8 = i4 > 0 ? i4 : 0;
        Want want2 = new Want(string, string2, string4.length() > 0 ? string4 : null, i8);
        if (string.length() == 0 || string2.length() == 0 || string2.equalsIgnoreCase("unknown artist")) {
            JSONObject jSONObjectPut = new JSONObject().put("found", false).put("provider", "lrclib").put("reason", TtmlNode.TAG_METADATA);
            E2.l.d("put(...)", jSONObjectPut);
            return jSONObjectPut;
        }
        String strNormText = normText(string);
        String strNormText2 = normText(string2);
        String strNormText3 = normText(string4);
        StringBuilder sbQ = j.q("lrclib:", strNormText, "|", strNormText2, "|");
        sbQ.append(strNormText3);
        sbQ.append("|");
        sbQ.append(i8);
        string3 = sbQ.toString();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.cache) {
            CacheEntry cacheEntry = this.cache.get(string3);
            if (cacheEntry != null && jCurrentTimeMillis - cacheEntry.getAt() < cacheEntry.getTtl()) {
                return cacheEntry.getValue();
            }
            if (want2.getDurationSec() > 0) {
                LinkedHashMap linkedHashMapM = x.m(new i("track_name", string), new i("artist_name", string2), new i("duration", String.valueOf(want2.getDurationSec())));
                if (string4.length() > 0) {
                    linkedHashMapM.put("album_name", string4);
                }
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = string;
                anonymousClass1.L$2 = string2;
                anonymousClass1.L$3 = want2;
                anonymousClass1.L$4 = string3;
                anonymousClass1.label = 1;
                objLrclibGet2 = lrclibGet("/api/get", linkedHashMapM, anonymousClass1);
                if (objLrclibGet2 == aVar) {
                    return aVar;
                }
                lrcLibClient = this;
                want = want2;
            } else {
                d4 = 0.0d;
                lrcLibClient = this;
                str4 = string3;
                want = want2;
                jSONObjectBuildDoc = null;
            }
            jSONObject = null;
            if (jSONObject == null) {
                LinkedHashMap linkedHashMapM2 = x.m(new i("track_name", string), new i("artist_name", string2));
                anonymousClass1.L$0 = lrcLibClient;
                anonymousClass1.L$1 = want;
                anonymousClass1.L$2 = str4;
                anonymousClass1.L$3 = jSONObject;
                anonymousClass1.L$4 = jSONObjectBuildDoc;
                anonymousClass1.label = 2;
                objLrclibGet = lrcLibClient.lrclibGet("/api/search", linkedHashMapM2, anonymousClass1);
                if (objLrclibGet == aVar) {
                    return aVar;
                }
                jSONObject2 = jSONObjectBuildDoc;
                objLrclibGet2 = objLrclibGet;
                lrcLibClient2 = lrcLibClient;
                if (objLrclibGet2 instanceof JSONArray) {
                    jSONArray = (JSONArray) objLrclibGet2;
                } else {
                    jSONArray = null;
                }
                if (jSONArray != null) {
                    lrcLibClient = lrcLibClient2;
                    jSONObjectBuildDoc = jSONObject2;
                } else {
                    lrcLibClient = lrcLibClient2;
                    jSONObjectBuildDoc = jSONObject2;
                }
            }
            if (jSONObject == null) {
                jSONObjectBuildDoc = jSONObject;
            } else if (jSONObjectBuildDoc == null) {
                jSONObjectBuildDoc = new JSONObject().put("found", false).put("provider", "lrclib").put("reason", "not_found");
            }
            if (jSONObjectBuildDoc.optBoolean("found", false)) {
                j4 = SYNCED_TTL_MS;
            } else {
                j4 = MISS_TTL_MS;
            }
            j5 = j4;
            synchronized (lrcLibClient.cache) {
                lrcLibClient.cache.put(str4, new CacheEntry(System.currentTimeMillis(), j5, jSONObjectBuildDoc));
                if (lrcLibClient.cache.size() > 400) {
                    Set<Map.Entry<String, CacheEntry>> setEntrySet2 = lrcLibClient.cache.entrySet();
                    E2.l.d("<get-entries>(...)", setEntrySet2);
                    List listU2 = p067r2.l.U(p067r2.l.T(setEntrySet2, new Comparator() { // from class: com.ar.music.app.data.remote.LrcLibClient$lookupLyrics$lambda$6$$inlined$sortedBy$1
                        @Override // java.util.Comparator
                        public final int compare(T t4, T t5) {
                            return L.h(Long.valueOf(((LrcLibClient.CacheEntry) ((Map.Entry) t4).getValue()).getAt()), Long.valueOf(((LrcLibClient.CacheEntry) ((Map.Entry) t5).getValue()).getAt()));
                        }
                    }), 100);
                    arrayList = new ArrayList(p067r2.n.y(listU2, 10));
                    it = listU2.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) ((Map.Entry) it.next()).getKey());
                    }
                    it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        lrcLibClient.cache.remove((String) it2.next());
                    }
                }
                return jSONObjectBuildDoc;
            }
        }
        JSONObject jSONObjectOptJSONObject2 = objLrclibGet2 instanceof JSONArray ? ((JSONArray) objLrclibGet2).optJSONObject(0) : objLrclibGet2 instanceof JSONObject ? (JSONObject) objLrclibGet2 : null;
        if (jSONObjectOptJSONObject2 != null && JsonExtKt.text(jSONObjectOptJSONObject2, "trackName").length() > 0) {
            double dScoreRecord2 = lrcLibClient.scoreRecord(jSONObjectOptJSONObject2, want);
            d4 = 0.0d;
            if (dScoreRecord2 <= 0.0d || !jSONObjectOptJSONObject2.optBoolean("instrumental", false)) {
                if (dScoreRecord2 > 0.0d) {
                    jSONObjectBuildDoc = lrcLibClient.buildDoc(jSONObjectOptJSONObject2);
                    if (jSONObjectBuildDoc == null || !jSONObjectBuildDoc.optBoolean("synced", false)) {
                        if (jSONObjectBuildDoc != null) {
                        }
                    }
                    if (jSONObject == null) {
                        LinkedHashMap linkedHashMapM3 = x.m(new i("track_name", string), new i("artist_name", string2));
                        anonymousClass1.L$0 = lrcLibClient;
                        anonymousClass1.L$1 = want;
                        anonymousClass1.L$2 = str4;
                        anonymousClass1.L$3 = jSONObject;
                        anonymousClass1.L$4 = jSONObjectBuildDoc;
                        anonymousClass1.label = 2;
                        objLrclibGet = lrcLibClient.lrclibGet("/api/search", linkedHashMapM3, anonymousClass1);
                        if (objLrclibGet == aVar) {
                            return aVar;
                        }
                        jSONObject2 = jSONObjectBuildDoc;
                        objLrclibGet2 = objLrclibGet;
                        lrcLibClient2 = lrcLibClient;
                        if (objLrclibGet2 instanceof JSONArray) {
                            jSONArray = (JSONArray) objLrclibGet2;
                        } else {
                            jSONArray = null;
                        }
                        if (jSONArray != null) {
                            lrcLibClient = lrcLibClient2;
                            jSONObjectBuildDoc = jSONObject2;
                        } else {
                            lrcLibClient = lrcLibClient2;
                            jSONObjectBuildDoc = jSONObject2;
                        }
                    }
                    if (jSONObject == null) {
                        jSONObjectBuildDoc = jSONObject;
                    } else if (jSONObjectBuildDoc == null) {
                        jSONObjectBuildDoc = new JSONObject().put("found", false).put("provider", "lrclib").put("reason", "not_found");
                    }
                    if (jSONObjectBuildDoc.optBoolean("found", false)) {
                        j4 = SYNCED_TTL_MS;
                    } else {
                        j4 = MISS_TTL_MS;
                    }
                    j5 = j4;
                    synchronized (lrcLibClient.cache) {
                        lrcLibClient.cache.put(str4, new CacheEntry(System.currentTimeMillis(), j5, jSONObjectBuildDoc));
                        if (lrcLibClient.cache.size() > 400) {
                            Set<Map.Entry<String, CacheEntry>> setEntrySet3 = lrcLibClient.cache.entrySet();
                            E2.l.d("<get-entries>(...)", setEntrySet3);
                            List listU3 = p067r2.l.U(p067r2.l.T(setEntrySet3, new Comparator() { // from class: com.ar.music.app.data.remote.LrcLibClient$lookupLyrics$lambda$6$$inlined$sortedBy$1
                                @Override // java.util.Comparator
                                public final int compare(T t4, T t5) {
                                    return L.h(Long.valueOf(((LrcLibClient.CacheEntry) ((Map.Entry) t4).getValue()).getAt()), Long.valueOf(((LrcLibClient.CacheEntry) ((Map.Entry) t5).getValue()).getAt()));
                                }
                            }), 100);
                            arrayList = new ArrayList(p067r2.n.y(listU3, 10));
                            it = listU3.iterator();
                            while (it.hasNext()) {
                                arrayList.add((String) ((Map.Entry) it.next()).getKey());
                            }
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                lrcLibClient.cache.remove((String) it2.next());
                            }
                        }
                        return jSONObjectBuildDoc;
                    }
                }
                str4 = string3;
                jSONObject = null;
                if (jSONObject == null) {
                    LinkedHashMap linkedHashMapM4 = x.m(new i("track_name", string), new i("artist_name", string2));
                    anonymousClass1.L$0 = lrcLibClient;
                    anonymousClass1.L$1 = want;
                    anonymousClass1.L$2 = str4;
                    anonymousClass1.L$3 = jSONObject;
                    anonymousClass1.L$4 = jSONObjectBuildDoc;
                    anonymousClass1.label = 2;
                    objLrclibGet = lrcLibClient.lrclibGet("/api/search", linkedHashMapM4, anonymousClass1);
                    if (objLrclibGet == aVar) {
                        return aVar;
                    }
                    jSONObject2 = jSONObjectBuildDoc;
                    objLrclibGet2 = objLrclibGet;
                    lrcLibClient2 = lrcLibClient;
                    if (objLrclibGet2 instanceof JSONArray) {
                        jSONArray = (JSONArray) objLrclibGet2;
                    } else {
                        jSONArray = null;
                    }
                    if (jSONArray != null) {
                        lrcLibClient = lrcLibClient2;
                        jSONObjectBuildDoc = jSONObject2;
                    } else {
                        lrcLibClient = lrcLibClient2;
                        jSONObjectBuildDoc = jSONObject2;
                    }
                }
                if (jSONObject == null) {
                    jSONObjectBuildDoc = jSONObject;
                } else if (jSONObjectBuildDoc == null) {
                    jSONObjectBuildDoc = new JSONObject().put("found", false).put("provider", "lrclib").put("reason", "not_found");
                }
                if (jSONObjectBuildDoc.optBoolean("found", false)) {
                    j4 = SYNCED_TTL_MS;
                } else {
                    j4 = MISS_TTL_MS;
                }
                j5 = j4;
                synchronized (lrcLibClient.cache) {
                    lrcLibClient.cache.put(str4, new CacheEntry(System.currentTimeMillis(), j5, jSONObjectBuildDoc));
                    if (lrcLibClient.cache.size() > 400) {
                        Set<Map.Entry<String, CacheEntry>> setEntrySet4 = lrcLibClient.cache.entrySet();
                        E2.l.d("<get-entries>(...)", setEntrySet4);
                        List listU4 = p067r2.l.U(p067r2.l.T(setEntrySet4, new Comparator() { // from class: com.ar.music.app.data.remote.LrcLibClient$lookupLyrics$lambda$6$$inlined$sortedBy$1
                            @Override // java.util.Comparator
                            public final int compare(T t4, T t5) {
                                return L.h(Long.valueOf(((LrcLibClient.CacheEntry) ((Map.Entry) t4).getValue()).getAt()), Long.valueOf(((LrcLibClient.CacheEntry) ((Map.Entry) t5).getValue()).getAt()));
                            }
                        }), 100);
                        arrayList = new ArrayList(p067r2.n.y(listU4, 10));
                        it = listU4.iterator();
                        while (it.hasNext()) {
                            arrayList.add((String) ((Map.Entry) it.next()).getKey());
                        }
                        it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            lrcLibClient.cache.remove((String) it2.next());
                        }
                    }
                    return jSONObjectBuildDoc;
                }
            }
            jSONObjectBuildDoc = lrcLibClient.buildDoc(jSONObjectOptJSONObject2);
            want = want;
            str4 = string3;
            jSONObject = jSONObjectBuildDoc;
            jSONObjectBuildDoc = null;
            if (jSONObject == null) {
                LinkedHashMap linkedHashMapM5 = x.m(new i("track_name", string), new i("artist_name", string2));
                anonymousClass1.L$0 = lrcLibClient;
                anonymousClass1.L$1 = want;
                anonymousClass1.L$2 = str4;
                anonymousClass1.L$3 = jSONObject;
                anonymousClass1.L$4 = jSONObjectBuildDoc;
                anonymousClass1.label = 2;
                objLrclibGet = lrcLibClient.lrclibGet("/api/search", linkedHashMapM5, anonymousClass1);
                if (objLrclibGet == aVar) {
                    return aVar;
                }
                jSONObject2 = jSONObjectBuildDoc;
                objLrclibGet2 = objLrclibGet;
                lrcLibClient2 = lrcLibClient;
                if (objLrclibGet2 instanceof JSONArray) {
                    jSONArray = (JSONArray) objLrclibGet2;
                } else {
                    jSONArray = null;
                }
                if (jSONArray != null) {
                    lrcLibClient = lrcLibClient2;
                    jSONObjectBuildDoc = jSONObject2;
                } else {
                    lrcLibClient = lrcLibClient2;
                    jSONObjectBuildDoc = jSONObject2;
                }
            }
            if (jSONObject == null) {
                jSONObjectBuildDoc = jSONObject;
            } else if (jSONObjectBuildDoc == null) {
                jSONObjectBuildDoc = new JSONObject().put("found", false).put("provider", "lrclib").put("reason", "not_found");
            }
            if (jSONObjectBuildDoc.optBoolean("found", false)) {
                j4 = SYNCED_TTL_MS;
            } else {
                j4 = MISS_TTL_MS;
            }
            j5 = j4;
            synchronized (lrcLibClient.cache) {
                lrcLibClient.cache.put(str4, new CacheEntry(System.currentTimeMillis(), j5, jSONObjectBuildDoc));
                if (lrcLibClient.cache.size() > 400) {
                    Set<Map.Entry<String, CacheEntry>> setEntrySet5 = lrcLibClient.cache.entrySet();
                    E2.l.d("<get-entries>(...)", setEntrySet5);
                    List listU5 = p067r2.l.U(p067r2.l.T(setEntrySet5, new Comparator() { // from class: com.ar.music.app.data.remote.LrcLibClient$lookupLyrics$lambda$6$$inlined$sortedBy$1
                        @Override // java.util.Comparator
                        public final int compare(T t4, T t5) {
                            return L.h(Long.valueOf(((LrcLibClient.CacheEntry) ((Map.Entry) t4).getValue()).getAt()), Long.valueOf(((LrcLibClient.CacheEntry) ((Map.Entry) t5).getValue()).getAt()));
                        }
                    }), 100);
                    arrayList = new ArrayList(p067r2.n.y(listU5, 10));
                    it = listU5.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) ((Map.Entry) it.next()).getKey());
                    }
                    it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        lrcLibClient.cache.remove((String) it2.next());
                    }
                }
                return jSONObjectBuildDoc;
            }
        }
        d4 = 0.0d;
        jSONObjectBuildDoc = null;
        str4 = string3;
        jSONObject = null;
        if (jSONObject == null) {
            LinkedHashMap linkedHashMapM6 = x.m(new i("track_name", string), new i("artist_name", string2));
            anonymousClass1.L$0 = lrcLibClient;
            anonymousClass1.L$1 = want;
            anonymousClass1.L$2 = str4;
            anonymousClass1.L$3 = jSONObject;
            anonymousClass1.L$4 = jSONObjectBuildDoc;
            anonymousClass1.label = 2;
            objLrclibGet = lrcLibClient.lrclibGet("/api/search", linkedHashMapM6, anonymousClass1);
            if (objLrclibGet == aVar) {
                return aVar;
            }
            jSONObject2 = jSONObjectBuildDoc;
            objLrclibGet2 = objLrclibGet;
            lrcLibClient2 = lrcLibClient;
            if (objLrclibGet2 instanceof JSONArray) {
                jSONArray = (JSONArray) objLrclibGet2;
            } else {
                jSONArray = null;
            }
            if (jSONArray != null) {
                lrcLibClient = lrcLibClient2;
                jSONObjectBuildDoc = jSONObject2;
            } else {
                lrcLibClient = lrcLibClient2;
                jSONObjectBuildDoc = jSONObject2;
            }
        }
        if (jSONObject == null) {
            jSONObjectBuildDoc = jSONObject;
        } else if (jSONObjectBuildDoc == null) {
            jSONObjectBuildDoc = new JSONObject().put("found", false).put("provider", "lrclib").put("reason", "not_found");
        }
        if (jSONObjectBuildDoc.optBoolean("found", false)) {
            j4 = SYNCED_TTL_MS;
        } else {
            j4 = MISS_TTL_MS;
        }
        j5 = j4;
        synchronized (lrcLibClient.cache) {
            lrcLibClient.cache.put(str4, new CacheEntry(System.currentTimeMillis(), j5, jSONObjectBuildDoc));
            if (lrcLibClient.cache.size() > 400) {
                Set<Map.Entry<String, CacheEntry>> setEntrySet6 = lrcLibClient.cache.entrySet();
                E2.l.d("<get-entries>(...)", setEntrySet6);
                List listU6 = p067r2.l.U(p067r2.l.T(setEntrySet6, new Comparator() { // from class: com.ar.music.app.data.remote.LrcLibClient$lookupLyrics$lambda$6$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t4, T t5) {
                        return L.h(Long.valueOf(((LrcLibClient.CacheEntry) ((Map.Entry) t4).getValue()).getAt()), Long.valueOf(((LrcLibClient.CacheEntry) ((Map.Entry) t5).getValue()).getAt()));
                    }
                }), 100);
                arrayList = new ArrayList(p067r2.n.y(listU6, 10));
                it = listU6.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getKey());
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    lrcLibClient.cache.remove((String) it2.next());
                }
            }
            return jSONObjectBuildDoc;
        }
    }

    public final List<LrcLine> parseLrc$app_release(String str) {
        if (str == null || o.G0(str)) {
            return null;
        }
        ArrayList<LrcLine> arrayList = new ArrayList();
        Iterator it = LINE_BREAK.f(str).iterator();
        loop0: while (true) {
            long jLongValue = 0;
            while (true) {
                int i4 = 0;
                if (!it.hasNext()) {
                    break loop0;
                }
                String string = o.b1((String) it.next()).toString();
                if (string.length() != 0) {
                    if (META_TAG.a(string)) {
                        N2.i iVarB = OFFSET_TAG.b(0, string);
                        if (iVarB == null) {
                            continue;
                        } else {
                            Long lU0 = v.u0((String) ((N2.h) iVarB.a()).get(1));
                            if (lU0 != null) {
                                jLongValue = lU0.longValue();
                            }
                        }
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        M2.h hVar = new M2.h(l.c(LINE_TS, string));
                        while (hVar.hasNext()) {
                            N2.i iVar = (N2.i) hVar.next();
                            if (iVar.b().f2462d > i4) {
                                String strSubstring = string.substring(i4, iVar.b().f2462d);
                                E2.l.d("substring(...)", strSubstring);
                                if (o.b1(strSubstring).toString().length() > 0) {
                                    break;
                                }
                            }
                            String str2 = (String) ((N2.h) iVar.a()).get(1);
                            String str3 = (String) ((N2.h) iVar.a()).get(2);
                            Object obj = ((N2.h) iVar.a()).get(3);
                            if (((String) obj).length() <= 0) {
                                obj = null;
                            }
                            arrayList2.add(Long.valueOf(tsToMs(str2, str3, (String) obj)));
                            i4 = iVar.b().f2463e + 1;
                        }
                        if (!arrayList2.isEmpty()) {
                            String strSubstring2 = string.substring(i4);
                            E2.l.d("substring(...)", strSubstring2);
                            i words = parseWords(strSubstring2);
                            String str4 = (String) words.f10128d;
                            List<LrcWord> list = (List) words.f10129e;
                            if (str4.length() != 0 || !list.isEmpty()) {
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    long jLongValue2 = ((Number) it2.next()).longValue();
                                    ArrayList arrayList3 = new ArrayList(p067r2.n.y(list, 10));
                                    for (LrcWord lrcWord : list) {
                                        arrayList3.add(LrcWord.copy$default(lrcWord, lrcWord.getStartMs() - jLongValue, null, null, 6, null));
                                    }
                                    arrayList.add(new LrcLine(jLongValue2 - jLongValue, null, str4, p067r2.l.Z(arrayList3)));
                                }
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() > 1) {
            q.A(arrayList, new Comparator() { // from class: com.ar.music.app.data.remote.LrcLibClient$parseLrc$$inlined$sortBy$1
                /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: T */
                /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: T */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t4, T t5) {
                    return L.h(Long.valueOf(((LrcLibClient.LrcLine) t4).getStartMs()), Long.valueOf(((LrcLibClient.LrcLine) t5).getStartMs()));
                }
            });
        }
        ArrayList arrayList4 = new ArrayList();
        for (LrcLine lrcLine : arrayList) {
            LrcLine lrcLine2 = (LrcLine) p067r2.l.O(arrayList4);
            if (lrcLine2 == null || lrcLine2.getStartMs() != lrcLine.getStartMs() || !E2.l.a(lrcLine2.getText(), lrcLine.getText())) {
                arrayList4.add(new LrcLine(Math.max(0L, lrcLine.getStartMs()), null, lrcLine.getText(), p067r2.l.Z(lrcLine.getWords())));
            }
        }
        if (arrayList4.isEmpty()) {
            return null;
        }
        int size = arrayList4.size();
        int i5 = 0;
        while (i5 < size) {
            LrcLine lrcLine3 = (LrcLine) arrayList4.get(i5);
            i5++;
            LrcLine lrcLine4 = (LrcLine) p067r2.l.J(i5, arrayList4);
            Long lValueOf = lrcLine4 != null ? Long.valueOf(lrcLine4.getStartMs()) : null;
            if (!lrcLine3.getWords().isEmpty()) {
                int size2 = lrcLine3.getWords().size();
                int i6 = 0;
                while (i6 < size2) {
                    LrcWord lrcWord2 = lrcLine3.getWords().get(i6);
                    i6++;
                    LrcWord lrcWord3 = (LrcWord) p067r2.l.J(i6, lrcLine3.getWords());
                    lrcWord2.setStartMs(Math.max(0L, lrcWord2.getStartMs()));
                    lrcWord2.setEndMs(lrcWord3 != null ? Long.valueOf(lrcWord3.getStartMs()) : lValueOf);
                }
                LrcWord lrcWord4 = (LrcWord) p067r2.l.N(lrcLine3.getWords());
                if (lValueOf == null && lrcWord4.getEndMs() != null) {
                    lValueOf = lrcWord4.getEndMs();
                }
            }
            lrcLine3.setEndMs(lValueOf);
            if (lrcLine3.getEndMs() != null) {
                Long endMs = lrcLine3.getEndMs();
                E2.l.b(endMs);
                if (endMs.longValue() <= lrcLine3.getStartMs()) {
                    lrcLine3.setEndMs(null);
                }
            }
        }
        return arrayList4;
    }

    public static final class LrcWord {
        public static final int $stable = 8;
        private Long endMs;
        private long startMs;
        private String text;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public LrcWord(long j4, Long l4, String str) {
            E2.l.e("text", str);
            this.startMs = j4;
            this.endMs = l4;
            this.text = str;
        }

        public static /* synthetic */ LrcWord copy$default(LrcWord lrcWord, long j4, Long l4, String str, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                j4 = lrcWord.startMs;
            }
            if ((i4 & 2) != 0) {
                l4 = lrcWord.endMs;
            }
            if ((i4 & 4) != 0) {
                str = lrcWord.text;
            }
            return lrcWord.copy(j4, l4, str);
        }

        public final long component1() {
            return this.startMs;
        }

        public final Long component2() {
            return this.endMs;
        }

        public final String component3() {
            return this.text;
        }

        public final LrcWord copy(long j4, Long l4, String str) {
            E2.l.e("text", str);
            return new LrcWord(j4, l4, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LrcWord)) {
                return false;
            }
            LrcWord lrcWord = (LrcWord) obj;
            return this.startMs == lrcWord.startMs && E2.l.a(this.endMs, lrcWord.endMs) && E2.l.a(this.text, lrcWord.text);
        }

        public final Long getEndMs() {
            return this.endMs;
        }

        public final long getStartMs() {
            return this.startMs;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.startMs) * 31;
            Long l4 = this.endMs;
            return this.text.hashCode() + ((iHashCode + (l4 == null ? 0 : l4.hashCode())) * 31);
        }

        public final void setEndMs(Long l4) {
            this.endMs = l4;
        }

        public final void setStartMs(long j4) {
            this.startMs = j4;
        }

        public final void setText(String str) {
            E2.l.e("<set-?>", str);
            this.text = str;
        }

        public String toString() {
            return "LrcWord(startMs=" + this.startMs + ", endMs=" + this.endMs + ", text=" + this.text + ")";
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
          (r1v0 long)
          (wrap java.lang.Long:?: TERNARY null = ((wrap int:0x0000: ARITH (r5v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Long) : (r3v0 java.lang.Long))
          (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0005: ARITH (r5v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? ("") : (r4v0 java.lang.String))
         A[MD:(long, java.lang.Long, java.lang.String):void (m)] (LINE:6) call: com.ar.music.app.data.remote.LrcLibClient.LrcWord.<init>(long, java.lang.Long, java.lang.String):void type: THIS */
        public /* synthetic */ LrcWord(long j4, Long l4, String str, int i4, g gVar) {
            this(j4, (i4 & 2) != 0 ? null : l4, (i4 & 4) != 0 ? "" : str);
        }
    }

    public static final class LrcLine {
        public static final int $stable = 8;
        private Long endMs;
        private long startMs;
        private final String text;
        private final List<LrcWord> words;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public LrcLine(long j4, Long l4, String str, List<LrcWord> list) {
            E2.l.e("text", str);
            E2.l.e("words", list);
            this.startMs = j4;
            this.endMs = l4;
            this.text = str;
            this.words = list;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.ar.music.app.data.remote.LrcLibClient$LrcLine */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LrcLine copy$default(LrcLine lrcLine, long j4, Long l4, String str, List list, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                j4 = lrcLine.startMs;
            }
            long j5 = j4;
            if ((i4 & 2) != 0) {
                l4 = lrcLine.endMs;
            }
            Long l5 = l4;
            if ((i4 & 4) != 0) {
                str = lrcLine.text;
            }
            String str2 = str;
            if ((i4 & 8) != 0) {
                list = lrcLine.words;
            }
            return lrcLine.copy(j5, l5, str2, list);
        }

        public final long component1() {
            return this.startMs;
        }

        public final Long component2() {
            return this.endMs;
        }

        public final String component3() {
            return this.text;
        }

        public final List<LrcWord> component4() {
            return this.words;
        }

        public final LrcLine copy(long j4, Long l4, String str, List<LrcWord> list) {
            E2.l.e("text", str);
            E2.l.e("words", list);
            return new LrcLine(j4, l4, str, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LrcLine)) {
                return false;
            }
            LrcLine lrcLine = (LrcLine) obj;
            return this.startMs == lrcLine.startMs && E2.l.a(this.endMs, lrcLine.endMs) && E2.l.a(this.text, lrcLine.text) && E2.l.a(this.words, lrcLine.words);
        }

        public final Long getEndMs() {
            return this.endMs;
        }

        public final long getStartMs() {
            return this.startMs;
        }

        public final String getText() {
            return this.text;
        }

        public final List<LrcWord> getWords() {
            return this.words;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.startMs) * 31;
            Long l4 = this.endMs;
            return this.words.hashCode() + j.b((iHashCode + (l4 == null ? 0 : l4.hashCode())) * 31, 31, this.text);
        }

        public final void setEndMs(Long l4) {
            this.endMs = l4;
        }

        public final void setStartMs(long j4) {
            this.startMs = j4;
        }

        public String toString() {
            return "LrcLine(startMs=" + this.startMs + ", endMs=" + this.endMs + ", text=" + this.text + ", words=" + this.words + ")";
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0013: CONSTRUCTOR 
          (r7v0 long)
          (wrap java.lang.Long:0x0005: TERNARY null = ((wrap int:0x0000: ARITH (r12v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Long) : (r9v0 java.lang.Long))
          (r10v0 java.lang.String)
          (wrap java.util.List:?: TERNARY null = ((wrap int:0x0006: ARITH (r12v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap java.util.List:0x000c: CONSTRUCTOR  A[MD:():void (c), WRAPPED] (LINE:6) call: java.util.ArrayList.<init>():void type: CONSTRUCTOR) : (r11v0 java.util.List))
         A[MD:(long, java.lang.Long, java.lang.String, java.util.List<com.ar.music.app.data.remote.LrcLibClient$LrcWord>):void (m)] (LINE:7) call: com.ar.music.app.data.remote.LrcLibClient.LrcLine.<init>(long, java.lang.Long, java.lang.String, java.util.List):void type: THIS */
        public /* synthetic */ LrcLine(long j4, Long l4, String str, List list, int i4, g gVar) {
            this(j4, (i4 & 2) != 0 ? null : l4, str, (i4 & 8) != 0 ? new ArrayList() : list);
        }
    }
}
