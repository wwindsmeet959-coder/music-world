package com.ar.music.app.data.remote;

import B1.c;
import D0.p;
import E2.g;
import H1.n;
import N2.l;
import N2.o;
import N2.u;
import N2.v;
import android.net.Uri;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.extractor.text.ttml.TtmlNode;
import h3.q;
import h3.s;
import h3.w;
import java.io.IOException;
import java.io.InputStream;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import l3.h;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p013d1.AbstractC0551d;
import p013d1.L;
import p064q2.i;
import p064q2.k;
import p067r2.m;
import p067r2.t;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public final class StreamResolver {
    private static final String API = "https://www.youtube.com/youtubei/v1";
    private static final long EXPIRY_MARGIN_MS = 60000;
    private static final q JSON_MEDIA_TYPE;
    private static final long REFUSED_MS = 600000;
    private static final long VISITOR_TTL_MS = 21600000;
    private final List<App> apps;
    private final s client;
    private volatile String lastServed;
    private final ConcurrentHashMap<String, Refused> refused;
    private final ConcurrentHashMap<String, ResolvedStream> resolved;
    private final ConcurrentHashMap<String, String> servedVia;
    private final ConcurrentHashMap<String, Visitor> visitors;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final l VIDEO_ID_RE = new l("^[A-Za-z0-9_-]{11}$");
    private static final l REGION_RE = new l("^[A-Za-z]{2}$");

    public static final class App {
        private final Map<String, Object> device;
        private final int id;
        private final String name;
        private final String userAgent;
        private final String version;

        public App(String str, int i4, String str2, String str3, Map<String, ? extends Object> map) {
            E2.l.e("name", str);
            E2.l.e("version", str2);
            E2.l.e("userAgent", str3);
            E2.l.e("device", map);
            this.name = str;
            this.id = i4;
            this.version = str2;
            this.userAgent = str3;
            this.device = map;
        }

        public final Map<String, Object> getDevice() {
            return this.device;
        }

        public final int getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getUserAgent() {
            return this.userAgent;
        }

        public final String getVersion() {
            return this.version;
        }
    }

    public static final class Companion {
        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.ar.music.app.data.remote.StreamResolver.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Companion() {
        }
    }

    public static final class Refused {
        private final long at;
        private final Set<String> videos;

        public Refused(Set<String> set, long j4) {
            E2.l.e("videos", set);
            this.videos = set;
            this.at = j4;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.remote.StreamResolver$Refused */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Refused copy$default(Refused refused, Set set, long j4, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                set = refused.videos;
            }
            if ((i4 & 2) != 0) {
                j4 = refused.at;
            }
            return refused.copy(set, j4);
        }

        public final Set<String> component1() {
            return this.videos;
        }

        public final long component2() {
            return this.at;
        }

        public final Refused copy(Set<String> set, long j4) {
            E2.l.e("videos", set);
            return new Refused(set, j4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Refused)) {
                return false;
            }
            Refused refused = (Refused) obj;
            return E2.l.a(this.videos, refused.videos) && this.at == refused.at;
        }

        public final long getAt() {
            return this.at;
        }

        public final Set<String> getVideos() {
            return this.videos;
        }

        public int hashCode() {
            return Long.hashCode(this.at) + (this.videos.hashCode() * 31);
        }

        public String toString() {
            return "Refused(videos=" + this.videos + ", at=" + this.at + ")";
        }
    }

    public static final class Visitor {
        private final long at;
        private final String value;

        public Visitor(String str, long j4) {
            E2.l.e("value", str);
            this.value = str;
            this.at = j4;
        }

        public static /* synthetic */ Visitor copy$default(Visitor visitor, String str, long j4, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = visitor.value;
            }
            if ((i4 & 2) != 0) {
                j4 = visitor.at;
            }
            return visitor.copy(str, j4);
        }

        public final String component1() {
            return this.value;
        }

        public final long component2() {
            return this.at;
        }

        public final Visitor copy(String str, long j4) {
            E2.l.e("value", str);
            return new Visitor(str, j4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Visitor)) {
                return false;
            }
            Visitor visitor = (Visitor) obj;
            return E2.l.a(this.value, visitor.value) && this.at == visitor.at;
        }

        public final long getAt() {
            return this.at;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return Long.hashCode(this.at) + (this.value.hashCode() * 31);
        }

        public String toString() {
            return "Visitor(value=" + this.value + ", at=" + this.at + ")";
        }
    }

    static {
        Pattern pattern = q.f8271c;
        JSON_MEDIA_TYPE = x.i("application/json; charset=utf-8");
    }

    public StreamResolver(s sVar) {
        E2.l.e("client", sVar);
        this.client = sVar;
        this.apps = m.u(new App("VISIONOS", 101, "1.02", "com.google.visionos.youtube/1.02(RealityDevice14,1; U; CPU visionOS 25_6_0 like Mac OS X; US)", x.m(new i("deviceMake", "Apple"), new i("deviceModel", "RealityDevice14,1"), new i("osName", "visionOS"), new i("osVersion", "25.6.0.23O471"))), new App("IOS", 5, "21.03.2", "com.google.ios.youtube/21.03.2(iPhone16,2; U; CPU iOS 18_7_2 like Mac OS X; US)", x.m(new i("deviceMake", "Apple"), new i("deviceModel", "iPhone16,2"), new i("osName", "iPhone"), new i("osVersion", "18.7.2.22H124"))), new App("ANDROID_VR", 28, "1.65.10", "com.google.android.apps.youtube.vr.oculus/1.65.10 (Linux; U; Android 12L; eureka-user Build/SQ3A.220605.009.A1) gzip", x.m(new i("deviceMake", "Oculus"), new i("deviceModel", "Quest 3"), new i("androidSdkVersion", 32), new i("osName", "Android"), new i("osVersion", "12L"))));
        this.visitors = new ConcurrentHashMap<>();
        this.resolved = new ConcurrentHashMap<>();
        this.servedVia = new ConcurrentHashMap<>();
        this.refused = new ConcurrentHashMap<>();
    }

    private final String itagString(JSONObject jSONObject) {
        String string;
        Long lOptLongOrNull = StreamResolverKt.optLongOrNull(jSONObject, "itag");
        return (lOptLongOrNull == null || (string = lOptLongOrNull.toString()) == null) ? "null" : string;
    }

    private final StreamOutcome notFound() {
        return new StreamOutcome.Err(new StreamFailure("not_found", null, null, null, 14, null));
    }

    private final ResolvedStream playableStream(JSONObject jSONObject, App app, String str) {
        String str2;
        Integer numValueOf;
        String strText = JsonExtKt.text(jSONObject, "url");
        String strText2 = JsonExtKt.text(jSONObject, "mimeType");
        Long lOptLongOrNull = StreamResolverKt.optLongOrNull(jSONObject, "contentLength");
        if (lOptLongOrNull == null) {
            lOptLongOrNull = queryLong(strText, "clen");
        }
        Long l4 = lOptLongOrNull;
        Long lQueryLong = queryLong(strText, "expire");
        String str3 = "opus";
        if (o.v0(strText2, "opus", false)) {
            str2 = str3;
        } else if (o.v0(strText2, "mp4", false)) {
            str3 = o.v0(strText2, "mp4a.40.5", false) ? "aac-he" : "aac";
            str2 = str3;
        } else {
            str2 = null;
        }
        Double dOptDoubleOrNull = StreamResolverKt.optDoubleOrNull(jSONObject, "bitrate");
        Integer numValueOf2 = dOptDoubleOrNull != null ? Integer.valueOf(G2.a.G(dOptDoubleOrNull.doubleValue() / 1000.0d)) : null;
        Object objOpt = jSONObject.opt("audioSampleRate");
        if (objOpt != null) {
            Double dK0 = u.k0(objOpt.toString());
            numValueOf = dK0 != null ? Integer.valueOf((int) dK0.doubleValue()) : null;
        } else {
            numValueOf = null;
        }
        Long lOptLongOrNull2 = StreamResolverKt.optLongOrNull(jSONObject, "itag");
        Integer numValueOf3 = lOptLongOrNull2 != null ? Integer.valueOf((int) lOptLongOrNull2.longValue()) : null;
        return new ResolvedStream(str, strText, app.getUserAgent(), o.Y0(strText2, ';'), str2, numValueOf2, numValueOf, l4, lQueryLong != null ? Long.valueOf(lQueryLong.longValue() * 1000) : null, numValueOf3, app.getName() + ":" + numValueOf3);
    }

    private final boolean probeRange(String str, String str2, String str3) {
        boolean z3;
        p pVar = new p();
        pVar.q(str);
        pVar.n("User-Agent", str2);
        pVar.n("Range", "bytes=" + str3);
        pVar.p("GET", null);
        h hVarA = this.client.a(pVar.h());
        hVarA.f8884g.g(8L, TimeUnit.SECONDS);
        try {
            w wVarE = hVarA.e();
            try {
                if (wVarE.c()) {
                    try {
                        n nVar = wVarE.f8355j;
                        if (nVar != null) {
                            InputStream inputStreamQ = nVar.i().Q();
                            try {
                                inputStreamQ.read(new byte[2]);
                                android.support.v4.media.session.b.C(inputStreamQ, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    android.support.v4.media.session.b.C(inputStreamQ, th);
                                    throw th2;
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        p064q2.a.b(th3);
                    }
                    z3 = true;
                } else {
                    z3 = false;
                }
                android.support.v4.media.session.b.C(wVarE, null);
                return z3;
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    android.support.v4.media.session.b.C(wVarE, th4);
                    throw th5;
                }
            }
        } catch (Exception unused) {
            return false;
        }
    }

    private final Long queryLong(String str, String str2) {
        String strV0 = o.V0(str, '?', "");
        if (strV0.length() == 0) {
            return null;
        }
        for (String str3 : o.S0(strV0, new char[]{'&'})) {
            if (v.s0(str3, false, str2 + "=")) {
                String strSubstring = str3.substring(str2.length() + 1);
                E2.l.d("substring(...)", strSubstring);
                Double dK0 = u.k0(strSubstring);
                if (dK0 == null) {
                    dK0 = strSubstring.length() == 0 ? Double.valueOf(0.0d) : null;
                }
                if (dK0 != null) {
                    return Long.valueOf((long) dK0.doubleValue());
                }
                return null;
            }
        }
        return null;
    }

    public static /* synthetic */ StreamOutcome resolve$default(StreamResolver streamResolver, String str, boolean z3, String str2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z3 = false;
        }
        if ((i4 & 4) != 0) {
            str2 = "US";
        }
        return streamResolver.resolve(str, z3, str2);
    }

    private final boolean serves(String str, String str2, Long l4) {
        boolean zProbeRange;
        E2.s sVar = new E2.s();
        Thread thread = new Thread(new androidx.media3.exoplayer.audio.h(sVar, this, str, str2, 1), "ar-stream-probe");
        thread.start();
        if (l4 == null || l4.longValue() <= 2) {
            zProbeRange = true;
        } else {
            zProbeRange = probeRange(str, str2, (l4.longValue() - ((long) 2)) + "-" + (l4.longValue() - 1));
        }
        try {
            thread.join(8500L);
        } catch (Throwable th) {
            p064q2.a.b(th);
        }
        return sVar.f877d && zProbeRange;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void serves$lambda$37(E2.s sVar, StreamResolver streamResolver, String str, String str2) {
        sVar.f877d = streamResolver.probeRange(str, str2, "0-");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0154  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ed A[Catch: all -> 0x012f, TryCatch #2 {all -> 0x012f, blocks: (B:20:0x0122, B:22:0x012a, B:27:0x0135, B:29:0x013f, B:31:0x0145, B:33:0x0155, B:36:0x016b, B:38:0x0171, B:41:0x018a, B:43:0x0190, B:47:0x019a, B:48:0x019d, B:50:0x01a5, B:52:0x01ad, B:54:0x01b5, B:57:0x01cc, B:60:0x01d6, B:62:0x01de, B:78:0x01fd, B:70:0x01ed, B:81:0x0213, B:83:0x021b, B:86:0x0223, B:89:0x022a, B:91:0x0230, B:94:0x0248, B:96:0x0250, B:98:0x0258, B:101:0x0260, B:102:0x0269, B:105:0x0271, B:107:0x0282, B:110:0x0288, B:112:0x0290, B:114:0x029a, B:115:0x029e, B:116:0x02a7, B:118:0x02ad, B:121:0x02bd, B:123:0x02c7, B:126:0x02cd, B:128:0x02e0, B:129:0x02e4, B:131:0x02ea, B:135:0x0304, B:136:0x0316, B:138:0x031c, B:140:0x032b, B:144:0x033b, B:145:0x033f, B:150:0x0356, B:152:0x0360, B:154:0x0370, B:156:0x037d, B:157:0x0386, B:159:0x038c, B:161:0x03b5, B:162:0x03b9, B:163:0x03c2, B:165:0x03c8, B:167:0x03da, B:168:0x03e0, B:170:0x03ea, B:173:0x03f7, B:155:0x037b, B:149:0x0348, B:100:0x025e, B:176:0x040f), top: B:192:0x0120, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01fa  */
    private final StreamOutcome tryApp(App app, String str, boolean z3, String str2) throws JSONException {
        String upperCase;
        Iterable iterableObjects;
        List listT;
        JSONArray jSONArrayArr;
        String strText;
        Long lValueOf;
        String strVisitorFor = visitorFor(app);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("clientName", app.getName());
        jSONObject.put("clientVersion", app.getVersion());
        for (Map.Entry<String, Object> entry : app.getDevice().entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        jSONObject.put("hl", "en");
        if (REGION_RE.d(str2)) {
            upperCase = str2.toUpperCase(Locale.ROOT);
            E2.l.d("toUpperCase(...)", upperCase);
        } else {
            upperCase = "US";
        }
        jSONObject.put("gl", upperCase);
        if (strVisitorFor != null) {
            jSONObject.put("visitorData", strVisitorFor);
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("client", jSONObject);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("lockedSafetyMode", false);
        jSONObject3.put("user", jSONObject4);
        jSONObject2.put("context", jSONObject3);
        jSONObject2.put("videoId", str);
        jSONObject2.put("contentCheckOk", true);
        jSONObject2.put("racyCheckOk", true);
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("html5Preference", "HTML5_PREF_WANTS");
        jSONObject5.put("contentPlaybackContext", jSONObject6);
        jSONObject2.put("playbackContext", jSONObject5);
        p pVar = new p();
        pVar.q("https://www.youtube.com/youtubei/v1/player?prettyPrint=false");
        String string = jSONObject2.toString();
        E2.l.d("toString(...)", string);
        pVar.p("POST", AbstractC0551d.g(string, JSON_MEDIA_TYPE));
        pVar.n("Content-Type", "application/json");
        pVar.n("User-Agent", app.getUserAgent());
        pVar.n("X-Youtube-Client-Name", String.valueOf(app.getId()));
        pVar.n("X-Youtube-Client-Version", app.getVersion());
        if (strVisitorFor != null) {
            pVar.n("X-Goog-Visitor-Id", strVisitorFor);
        }
        h hVarA = this.client.a(pVar.h());
        hVarA.f8884g.g(10L, TimeUnit.SECONDS);
        try {
            w wVarE = hVarA.e();
            int i4 = wVarE.f8352g;
            try {
                if (i4 == 429) {
                    String strB = w.b(wVarE, "Retry-After");
                    Double dK0 = strB != null ? u.k0(strB) : null;
                    if (dK0 != null) {
                        double dDoubleValue = dK0.doubleValue();
                        if (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf((long) (dK0.doubleValue() * ((double) 1000)));
                        }
                    } else {
                        lValueOf = null;
                    }
                    StreamOutcome.Err err = new StreamOutcome.Err(new StreamFailure("rate_limited", null, lValueOf, null, 10, null));
                    android.support.v4.media.session.b.C(wVarE, null);
                    return err;
                }
                if (!wVarE.c()) {
                    StreamOutcome.Err err2 = new StreamOutcome.Err(new StreamFailure("server", null, null, Integer.valueOf(i4), 6, null));
                    android.support.v4.media.session.b.C(wVarE, null);
                    return err2;
                }
                try {
                    n nVar = wVarE.f8355j;
                    String strJ = nVar != null ? nVar.j() : null;
                    if (strJ == null) {
                        strJ = "";
                    }
                    JSONObject jSONObject7 = new JSONObject(strJ);
                    JSONObject jSONObjectOptJSONObject = jSONObject7.optJSONObject("playabilityStatus");
                    String strText2 = jSONObjectOptJSONObject != null ? JsonExtKt.text(jSONObjectOptJSONObject, "status") : null;
                    if (E2.l.a(strText2, "ERROR")) {
                        StreamOutcome.Err err3 = new StreamOutcome.Err(new StreamFailure("not_found", null, null, null, 14, null));
                        android.support.v4.media.session.b.C(wVarE, null);
                        return err3;
                    }
                    if (!E2.l.a(strText2, "OK")) {
                        if (jSONObjectOptJSONObject == null || (strText = JsonExtKt.text(jSONObjectOptJSONObject, "reason")) == null) {
                            if (strText2 != null) {
                                if (strText2.length() > 0) {
                                    strText2 = null;
                                }
                                strText = strText2;
                            } else {
                                strText = null;
                            }
                            if (strText == null) {
                                strText = "unplayable";
                            }
                        } else {
                            if (strText.length() <= 0) {
                                strText = null;
                            }
                            if (strText == null) {
                                if (strText2 != null) {
                                    if (strText2.length() > 0) {
                                        strText2 = null;
                                    }
                                    strText = strText2;
                                } else {
                                    strText = null;
                                }
                                if (strText == null) {
                                    strText = "unplayable";
                                }
                            }
                        }
                        StreamOutcome.Err err4 = new StreamOutcome.Err(new StreamFailure("not_playable", strText, null, null, 12, null));
                        android.support.v4.media.session.b.C(wVarE, null);
                        return err4;
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject7.optJSONObject("videoDetails");
                    String strText3 = jSONObjectOptJSONObject2 != null ? JsonExtKt.text(jSONObjectOptJSONObject2, "videoId") : null;
                    if (strText3 != null && strText3.length() != 0 && !strText3.equals(str)) {
                        StreamOutcome.Err err5 = new StreamOutcome.Err(new StreamFailure("not_playable", "another video", null, null, 12, null));
                        android.support.v4.media.session.b.C(wVarE, null);
                        return err5;
                    }
                    JSONObject jSONObjectOptJSONObject3 = jSONObject7.optJSONObject("streamingData");
                    if (jSONObjectOptJSONObject3 == null || (jSONArrayArr = JsonExtKt.arr(jSONObjectOptJSONObject3, "adaptiveFormats")) == null || (iterableObjects = JsonExtKt.objects(jSONArrayArr)) == null) {
                        iterableObjects = t.f10570d;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : iterableObjects) {
                        JSONObject jSONObject8 = (JSONObject) obj;
                        Object objOpt = jSONObject8.opt("mimeType");
                        String str3 = objOpt instanceof String ? (String) objOpt : null;
                        if (str3 != null && v.s0(str3, false, "audio/") && JsonExtKt.text(jSONObject8, "url").length() > 0) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : arrayList) {
                        JSONObject jSONObject9 = (JSONObject) obj2;
                        if (!jSONObject9.optBoolean("isDrc", false)) {
                            Object objOpt2 = jSONObject9.opt("xtags");
                            String str4 = objOpt2 instanceof String ? (String) objOpt2 : null;
                            if (str4 != null) {
                                String lowerCase = str4.toLowerCase(Locale.ROOT);
                                E2.l.d("toLowerCase(...)", lowerCase);
                                if (!o.v0(lowerCase, "drc", false)) {
                                }
                            }
                            arrayList2.add(obj2);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        StreamOutcome.Err err6 = new StreamOutcome.Err(new StreamFailure("not_playable", "no audio", null, null, 12, null));
                        android.support.v4.media.session.b.C(wVarE, null);
                        return err6;
                    }
                    if (z3) {
                        listT = p067r2.l.T(arrayList2, new Comparator() { // from class: com.ar.music.app.data.remote.StreamResolver$tryApp$lambda$25$$inlined$sortedBy$1
                            /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: T */
                            /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: T */
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t4, T t5) {
                                Double dOptDoubleOrNull = StreamResolverKt.optDoubleOrNull((JSONObject) t4, "bitrate");
                                Double dValueOf = Double.valueOf(dOptDoubleOrNull != null ? dOptDoubleOrNull.doubleValue() : Double.POSITIVE_INFINITY);
                                Double dOptDoubleOrNull2 = StreamResolverKt.optDoubleOrNull((JSONObject) t5, "bitrate");
                                return L.h(dValueOf, Double.valueOf(dOptDoubleOrNull2 != null ? dOptDoubleOrNull2.doubleValue() : Double.POSITIVE_INFINITY));
                            }
                        });
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : listT) {
                            Double dOptDoubleOrNull = StreamResolverKt.optDoubleOrNull((JSONObject) obj3, "bitrate");
                            if ((dOptDoubleOrNull != null ? dOptDoubleOrNull.doubleValue() : 0.0d) >= 60000.0d) {
                                arrayList3.add(obj3);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            listT = arrayList3;
                        }
                    } else {
                        final Comparator comparator = new Comparator() { // from class: com.ar.music.app.data.remote.StreamResolver$tryApp$lambda$25$$inlined$compareByDescending$1
                            /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: T */
                            /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: T */
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t4, T t5) {
                                Integer num = 0;
                                return L.h(o.v0(JsonExtKt.text((JSONObject) t5, "mimeType"), "opus", false) ? 1 : num, o.v0(JsonExtKt.text((JSONObject) t4, "mimeType"), "opus", false) ? 1 : 0);
                            }
                        };
                        listT = p067r2.l.T(arrayList2, new Comparator() { // from class: com.ar.music.app.data.remote.StreamResolver$tryApp$lambda$25$$inlined$thenByDescending$1
                            /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: T */
                            /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: T */
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t4, T t5) {
                                int iCompare = comparator.compare(t4, t5);
                                if (iCompare != 0) {
                                    return iCompare;
                                }
                                Double dOptDoubleOrNull2 = StreamResolverKt.optDoubleOrNull((JSONObject) t5, "bitrate");
                                if (dOptDoubleOrNull2 == null) {
                                    dOptDoubleOrNull2 = Double.valueOf(0.0d);
                                }
                                Double dOptDoubleOrNull3 = StreamResolverKt.optDoubleOrNull((JSONObject) t4, "bitrate");
                                if (dOptDoubleOrNull3 == null) {
                                    dOptDoubleOrNull3 = Double.valueOf(0.0d);
                                }
                                return L.h(dOptDoubleOrNull2, dOptDoubleOrNull3);
                            }
                        });
                    }
                    Refused refused = this.refused.get(str);
                    Set setB0 = (refused == null || System.currentTimeMillis() - refused.getAt() >= REFUSED_MS) ? p067r2.v.f10572d : p067r2.l.b0(refused.getVideos());
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj4 : listT) {
                        if (!setB0.contains(app.getName() + ":" + itagString((JSONObject) obj4))) {
                            arrayList4.add(obj4);
                        }
                    }
                    for (JSONObject jSONObject10 : p067r2.l.U(arrayList4, 2)) {
                        String strText4 = JsonExtKt.text(jSONObject10, "url");
                        Long lOptLongOrNull = StreamResolverKt.optLongOrNull(jSONObject10, "contentLength");
                        if (lOptLongOrNull == null) {
                            lOptLongOrNull = queryLong(strText4, "clen");
                        }
                        if (serves(strText4, app.getUserAgent(), lOptLongOrNull)) {
                            StreamOutcome.Ok ok = new StreamOutcome.Ok(playableStream(jSONObject10, app, str));
                            android.support.v4.media.session.b.C(wVarE, null);
                            return ok;
                        }
                    }
                    StreamOutcome.Err err7 = new StreamOutcome.Err(new StreamFailure("not_playable", "refused", null, null, 12, null));
                    android.support.v4.media.session.b.C(wVarE, null);
                    return err7;
                } catch (Exception unused) {
                    StreamOutcome.Err err8 = new StreamOutcome.Err(new StreamFailure("server", null, null, null, 14, null));
                    android.support.v4.media.session.b.C(wVarE, null);
                    return err8;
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
            return new StreamOutcome.Err(new StreamFailure("offline", null, null, null, 14, null));
        } catch (IOException e4) {
            return new StreamOutcome.Err(new StreamFailure("network", e4.getMessage(), null, null, 12, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0112  */
    private final String visitorFor(App app) {
        Object objB;
        String str;
        String strText;
        Visitor visitor = this.visitors.get(app.getName());
        if (visitor != null && System.currentTimeMillis() - visitor.getAt() < VISITOR_TTL_MS) {
            return visitor.getValue();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientName", app.getName());
            jSONObject.put("clientVersion", app.getVersion());
            for (Map.Entry<String, Object> entry : app.getDevice().entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put("hl", "en");
            jSONObject.put("gl", "US");
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("client", jSONObject);
            jSONObject2.put("context", jSONObject3);
            p pVar = new p();
            pVar.q("https://www.youtube.com/youtubei/v1/visitor_id?prettyPrint=false");
            String string = jSONObject2.toString();
            E2.l.d("toString(...)", string);
            pVar.p("POST", AbstractC0551d.g(string, JSON_MEDIA_TYPE));
            pVar.n("Content-Type", "application/json");
            pVar.n("User-Agent", app.getUserAgent());
            pVar.n("X-Youtube-Client-Name", String.valueOf(app.getId()));
            pVar.n("X-Youtube-Client-Version", app.getVersion());
            h hVarA = this.client.a(pVar.h());
            hVarA.f8884g.g(8L, TimeUnit.SECONDS);
            w wVarE = hVarA.e();
            try {
                if (wVarE.c()) {
                    try {
                        n nVar = wVarE.f8355j;
                        String strJ = nVar != null ? nVar.j() : null;
                        if (strJ == null) {
                            strJ = "";
                        }
                        JSONObject jSONObjectOptJSONObject = new JSONObject(strJ).optJSONObject("responseContext");
                        if (jSONObjectOptJSONObject == null || (strText = JsonExtKt.text(jSONObjectOptJSONObject, "visitorData")) == null) {
                            objB = null;
                        } else {
                            int length = strText.length();
                            objB = strText;
                            if (length <= 0) {
                                objB = null;
                            }
                        }
                    } catch (Throwable th) {
                        objB = p064q2.a.b(th);
                    }
                    boolean z3 = objB instanceof k;
                    Object obj = objB;
                    if (z3) {
                        obj = null;
                    }
                    str = (String) obj;
                } else {
                    str = null;
                }
                android.support.v4.media.session.b.C(wVarE, null);
                if (str != null) {
                    this.visitors.put(app.getName(), new Visitor(str, System.currentTimeMillis()));
                }
                return str;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    android.support.v4.media.session.b.C(wVarE, th2);
                    throw th3;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public final void forgetStream(String str) {
        E2.l.e("videoId", str);
        Set<String> setKeySet = this.resolved.keySet();
        E2.l.d("<get-keys>(...)", setKeySet);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str2 = (String) obj;
            if (!E2.l.a(str2, str)) {
                E2.l.b(str2);
                if (v.s0(str2, false, str.concat("|"))) {
                }
            }
            arrayList.add(obj);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.resolved.remove((String) it.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Set<String> setKeySet2 = this.servedVia.keySet();
        E2.l.d("<get-keys>(...)", setKeySet2);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setKeySet2) {
            String str3 = (String) obj2;
            E2.l.b(str3);
            if (v.s0(str3, false, str.concat("|"))) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String strRemove = this.servedVia.remove((String) it2.next());
            if (strRemove != null) {
                linkedHashSet.add(strRemove);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return;
        }
        Refused refused = this.refused.get(str);
        Set<String> linkedHashSet2 = (refused == null || System.currentTimeMillis() - refused.getAt() >= REFUSED_MS) ? new LinkedHashSet<>() : refused.getVideos();
        ConcurrentHashMap<String, Refused> concurrentHashMap = this.refused;
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        linkedHashSet3.addAll(linkedHashSet2);
        linkedHashSet3.addAll(linkedHashSet);
        concurrentHashMap.put(str, new Refused(linkedHashSet3, System.currentTimeMillis()));
    }

    public final int rangeBytesFor(ResolvedStream resolvedStream) {
        Object objB;
        E2.l.e(StreamResolverKt.STREAM_HOST, resolvedStream);
        try {
            String queryParameter = Uri.parse(resolvedStream.getUrl()).getQueryParameter("c");
            objB = Integer.valueOf((E2.l.a(queryParameter, "ANDROID_VR") || (queryParameter != null && v.s0(queryParameter, false, "TVHTML5_SIMPLY"))) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 2097152);
        } catch (Throwable th) {
            objB = p064q2.a.b(th);
        }
        if (objB instanceof k) {
            objB = 2097152;
        }
        return ((Number) objB).intValue();
    }

    public final StreamOutcome resolve(String str, boolean z3, String str2) throws JSONException {
        E2.l.e("videoId", str);
        E2.l.e(TtmlNode.TAG_REGION, str2);
        if (!VIDEO_ID_RE.d(str)) {
            return notFound();
        }
        String str3 = str + "|" + z3;
        ResolvedStream resolvedStream = this.resolved.get(str3);
        if (resolvedStream != null) {
            Long expiresAtMs = resolvedStream.getExpiresAtMs();
            if (expiresAtMs == null || expiresAtMs.longValue() - System.currentTimeMillis() > 60000) {
                return new StreamOutcome.Ok(resolvedStream);
            }
            this.resolved.remove(str3);
        }
        final String str4 = this.lastServed;
        List<App> listT = p067r2.l.T(this.apps, new Comparator() { // from class: com.ar.music.app.data.remote.StreamResolver$resolve$$inlined$sortedBy$1
            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
            /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: T */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t4, T t5) {
                return L.h(Integer.valueOf(!E2.l.a(((StreamResolver.App) t4).getName(), str4) ? 1 : 0), Integer.valueOf(!E2.l.a(((StreamResolver.App) t5).getName(), str4) ? 1 : 0));
            }
        });
        StreamFailure streamFailure = new StreamFailure("not_playable", null, null, null, 14, null);
        for (App app : listT) {
            StreamOutcome streamOutcomeTryApp = tryApp(app, str, z3, str2);
            if (streamOutcomeTryApp instanceof StreamOutcome.Ok) {
                this.lastServed = app.getName();
                StreamOutcome.Ok ok = (StreamOutcome.Ok) streamOutcomeTryApp;
                this.resolved.put(str3, ok.getStream());
                this.servedVia.put(str3, ok.getStream().getServedVia());
                return streamOutcomeTryApp;
            }
            if (!(streamOutcomeTryApp instanceof StreamOutcome.Err)) {
                throw new c();
            }
            streamFailure = ((StreamOutcome.Err) streamOutcomeTryApp).getError();
            String type = streamFailure.getType();
            int iHashCode = type.hashCode();
            if (iHashCode == -1625724613) {
                if (type.equals("rate_limited")) {
                    return streamOutcomeTryApp;
                }
            } else if (iHashCode != -1548612125) {
                if (iHashCode == 1615526678 && type.equals("not_found")) {
                    return streamOutcomeTryApp;
                }
            } else if (type.equals("offline")) {
                return streamOutcomeTryApp;
            }
        }
        return new StreamOutcome.Err(streamFailure);
    }
}
