package V1;

import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.session.MediaUtils;
import com.ar.music.app.data.LibrarySnapshot;
import com.ar.music.app.data.Settings;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class j4 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f4676A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final h4 f4677B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final boolean f4678C;
    public final Boolean D;
    public final String E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final boolean f4679F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final double f4680G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final List f4681H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final int f4682I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final boolean f4683J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final String f4684K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f4685L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final String f4686M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final boolean f4687N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final String f4688O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final String f4689P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final R0 f4690Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final Q3 f4691R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final W3 f4692S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final C0210a2 f4693T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final boolean f4694U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final U1.n f4695V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Settings f4697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LibrarySnapshot f4699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f4700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f4701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f4702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f4703h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4704i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Set f4705j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f4706k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final T2 f4707l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C1 f4708m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final F0 f4709n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f4710o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f4711p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f4712q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f4713r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f4714s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f4715t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f4716u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f4717v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f4718w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final i4 f4719x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f4720y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f4721z;

    public j4(boolean z3, Settings settings, boolean z4, LibrarySnapshot librarySnapshot, Map map, List list, List list2, List list3, String str, Set set, Map map2, T2 t4, C1 c4, F0 f4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, String str2, boolean z12, i4 i4Var, boolean z13, boolean z14, int i4, h4 h4Var, boolean z15, Boolean bool, String str3, boolean z16, double d4, List list4, int i5, boolean z17, String str4, boolean z18, String str5, boolean z19, String str6, String str7, R0 r0, Q3 q4, W3 w3, C0210a2 c0210a2, boolean z20, U1.n nVar) {
        E2.l.e("settings", settings);
        E2.l.e("library", librarySnapshot);
        E2.l.e("tracks", map);
        E2.l.e("userPlaylists", list);
        E2.l.e("downloads", list2);
        E2.l.e("profiles", list3);
        E2.l.e("downloadingIds", set);
        E2.l.e("downloadProgress", map2);
        E2.l.e("nav", t4);
        E2.l.e("libraryTab", c4);
        E2.l.e("currentTrackId", str3);
        E2.l.e("queue", list4);
        E2.l.e("repeat", str4);
        E2.l.e("radioMood", str5);
        E2.l.e("homeFeed", r0);
        E2.l.e("rec", q4);
        E2.l.e("search", w3);
        E2.l.e("lyrics", c0210a2);
        E2.l.e("performance", nVar);
        this.f4696a = z3;
        this.f4697b = settings;
        this.f4698c = z4;
        this.f4699d = librarySnapshot;
        this.f4700e = map;
        this.f4701f = list;
        this.f4702g = list2;
        this.f4703h = list3;
        this.f4704i = str;
        this.f4705j = set;
        this.f4706k = map2;
        this.f4707l = t4;
        this.f4708m = c4;
        this.f4709n = f4;
        this.f4710o = z5;
        this.f4711p = z6;
        this.f4712q = z7;
        this.f4713r = z8;
        this.f4714s = z9;
        this.f4715t = z10;
        this.f4716u = z11;
        this.f4717v = str2;
        this.f4718w = z12;
        this.f4719x = i4Var;
        this.f4720y = z13;
        this.f4721z = z14;
        this.f4676A = i4;
        this.f4677B = h4Var;
        this.f4678C = z15;
        this.D = bool;
        this.E = str3;
        this.f4679F = z16;
        this.f4680G = d4;
        this.f4681H = list4;
        this.f4682I = i5;
        this.f4683J = z17;
        this.f4684K = str4;
        this.f4685L = z18;
        this.f4686M = str5;
        this.f4687N = z19;
        this.f4688O = str6;
        this.f4689P = str7;
        this.f4690Q = r0;
        this.f4691R = q4;
        this.f4692S = w3;
        this.f4693T = c0210a2;
        this.f4694U = z20;
        this.f4695V = nVar;
    }

    public static j4 a(j4 j4Var, Settings settings, boolean z3, LibrarySnapshot librarySnapshot, LinkedHashMap linkedHashMap, ArrayList arrayList, ArrayList arrayList2, List list, String str, LinkedHashSet linkedHashSet, Map map, T2 t4, C1 c4, F0 f4, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, String str2, boolean z11, i4 i4Var, boolean z12, boolean z13, int i4, h4 h4Var, boolean z14, Boolean bool, String str3, boolean z15, double d4, List list2, int i5, boolean z16, String str4, boolean z17, String str5, boolean z18, String str6, String str7, R0 r0, Q3 q4, W3 w3, C0210a2 c0210a2, boolean z19, U1.n nVar, int i6, int i7) {
        boolean z20 = (i6 & 1) != 0 ? j4Var.f4696a : false;
        Settings settings2 = (i6 & 2) != 0 ? j4Var.f4697b : settings;
        boolean z21 = (i6 & 4) != 0 ? j4Var.f4698c : z3;
        LibrarySnapshot librarySnapshot2 = (i6 & 8) != 0 ? j4Var.f4699d : librarySnapshot;
        Map map2 = (i6 & 16) != 0 ? j4Var.f4700e : linkedHashMap;
        List list3 = (i6 & 32) != 0 ? j4Var.f4701f : arrayList;
        List list4 = (i6 & 64) != 0 ? j4Var.f4702g : arrayList2;
        List list5 = (i6 & 128) != 0 ? j4Var.f4703h : list;
        String str8 = (i6 & 256) != 0 ? j4Var.f4704i : str;
        Set set = (i6 & 512) != 0 ? j4Var.f4705j : linkedHashSet;
        Map map3 = (i6 & 1024) != 0 ? j4Var.f4706k : map;
        T2 t5 = (i6 & 2048) != 0 ? j4Var.f4707l : t4;
        C1 c5 = (i6 & 4096) != 0 ? j4Var.f4708m : c4;
        String str9 = str8;
        F0 f5 = (i6 & 8192) != 0 ? j4Var.f4709n : f4;
        boolean z22 = (i6 & 16384) != 0 ? j4Var.f4710o : z4;
        boolean z23 = (i6 & 32768) != 0 ? j4Var.f4711p : z5;
        boolean z24 = (i6 & androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? j4Var.f4712q : z6;
        boolean z25 = (i6 & 131072) != 0 ? j4Var.f4713r : z7;
        boolean z26 = (i6 & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 ? j4Var.f4714s : z8;
        boolean z27 = (i6 & 524288) != 0 ? j4Var.f4715t : z9;
        boolean z28 = (i6 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? j4Var.f4716u : z10;
        String str10 = (i6 & 2097152) != 0 ? j4Var.f4717v : str2;
        boolean z29 = (i6 & 4194304) != 0 ? j4Var.f4718w : z11;
        i4 i4Var2 = (i6 & 8388608) != 0 ? j4Var.f4719x : i4Var;
        boolean z30 = (i6 & 16777216) != 0 ? j4Var.f4720y : z12;
        boolean z31 = (i6 & 33554432) != 0 ? j4Var.f4721z : z13;
        int i8 = (i6 & androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON) != 0 ? j4Var.f4676A : i4;
        h4 h4Var2 = (i6 & androidx.media3.common.C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? j4Var.f4677B : h4Var;
        boolean z32 = (i6 & 268435456) != 0 ? j4Var.f4678C : z14;
        Boolean bool2 = (i6 & androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE) != 0 ? j4Var.D : bool;
        String str11 = (i6 & 1073741824) != 0 ? j4Var.E : str3;
        boolean z33 = (i6 & Integer.MIN_VALUE) != 0 ? j4Var.f4679F : z15;
        double d5 = (i7 & 1) != 0 ? j4Var.f4680G : d4;
        List list6 = (i7 & 2) != 0 ? j4Var.f4681H : list2;
        int i9 = (i7 & 4) != 0 ? j4Var.f4682I : i5;
        boolean z34 = (i7 & 8) != 0 ? j4Var.f4683J : z16;
        String str12 = (i7 & 16) != 0 ? j4Var.f4684K : str4;
        boolean z35 = (i7 & 32) != 0 ? j4Var.f4685L : z17;
        String str13 = (i7 & 64) != 0 ? j4Var.f4686M : str5;
        boolean z36 = z21;
        boolean z37 = (i7 & 128) != 0 ? j4Var.f4687N : z18;
        String str14 = (i7 & 256) != 0 ? j4Var.f4688O : str6;
        String str15 = (i7 & 512) != 0 ? j4Var.f4689P : str7;
        R0 r4 = (i7 & 1024) != 0 ? j4Var.f4690Q : r0;
        boolean z38 = z20;
        Q3 q5 = (i7 & 2048) != 0 ? j4Var.f4691R : q4;
        W3 w4 = (i7 & 4096) != 0 ? j4Var.f4692S : w3;
        C0210a2 c0210a3 = (i7 & 8192) != 0 ? j4Var.f4693T : c0210a2;
        boolean z39 = (i7 & 16384) != 0 ? j4Var.f4694U : z19;
        U1.n nVar2 = (i7 & 32768) != 0 ? j4Var.f4695V : nVar;
        j4Var.getClass();
        E2.l.e("settings", settings2);
        E2.l.e("library", librarySnapshot2);
        E2.l.e("tracks", map2);
        E2.l.e("userPlaylists", list3);
        E2.l.e("downloads", list4);
        E2.l.e("profiles", list5);
        E2.l.e("downloadingIds", set);
        E2.l.e("downloadProgress", map3);
        boolean z40 = z39;
        E2.l.e("nav", t5);
        C1 c6 = c5;
        E2.l.e("libraryTab", c6);
        E2.l.e("currentTrackId", str11);
        E2.l.e("queue", list6);
        E2.l.e("repeat", str12);
        E2.l.e("radioMood", str13);
        E2.l.e("homeFeed", r4);
        E2.l.e("rec", q5);
        E2.l.e("search", w4);
        E2.l.e("lyrics", c0210a3);
        E2.l.e("performance", nVar2);
        return new j4(z38, settings2, z36, librarySnapshot2, map2, list3, list4, list5, str9, set, map3, t5, c6, f5, z22, z23, z24, z25, z26, z27, z28, str10, z29, i4Var2, z30, z31, i8, h4Var2, z32, bool2, str11, z33, d5, list6, i9, z34, str12, z35, str13, z37, str14, str15, r4, q5, w4, c0210a3, z40, nVar2);
    }

    public final R0 b() {
        return this.f4690Q;
    }

    public final LibrarySnapshot c() {
        return this.f4699d;
    }

    public final String d() {
        return this.f4686M;
    }

    public final Q3 e() {
        return this.f4691R;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4)) {
            return false;
        }
        j4 j4Var = (j4) obj;
        return this.f4696a == j4Var.f4696a && E2.l.a(this.f4697b, j4Var.f4697b) && this.f4698c == j4Var.f4698c && E2.l.a(this.f4699d, j4Var.f4699d) && E2.l.a(this.f4700e, j4Var.f4700e) && E2.l.a(this.f4701f, j4Var.f4701f) && E2.l.a(this.f4702g, j4Var.f4702g) && E2.l.a(this.f4703h, j4Var.f4703h) && E2.l.a(this.f4704i, j4Var.f4704i) && E2.l.a(this.f4705j, j4Var.f4705j) && E2.l.a(this.f4706k, j4Var.f4706k) && this.f4707l == j4Var.f4707l && this.f4708m == j4Var.f4708m && E2.l.a(this.f4709n, j4Var.f4709n) && this.f4710o == j4Var.f4710o && this.f4711p == j4Var.f4711p && this.f4712q == j4Var.f4712q && this.f4713r == j4Var.f4713r && this.f4714s == j4Var.f4714s && this.f4715t == j4Var.f4715t && this.f4716u == j4Var.f4716u && E2.l.a(this.f4717v, j4Var.f4717v) && this.f4718w == j4Var.f4718w && E2.l.a(this.f4719x, j4Var.f4719x) && this.f4720y == j4Var.f4720y && this.f4721z == j4Var.f4721z && this.f4676A == j4Var.f4676A && E2.l.a(this.f4677B, j4Var.f4677B) && this.f4678C == j4Var.f4678C && E2.l.a(this.D, j4Var.D) && E2.l.a(this.E, j4Var.E) && this.f4679F == j4Var.f4679F && Double.compare(this.f4680G, j4Var.f4680G) == 0 && E2.l.a(this.f4681H, j4Var.f4681H) && this.f4682I == j4Var.f4682I && this.f4683J == j4Var.f4683J && E2.l.a(this.f4684K, j4Var.f4684K) && this.f4685L == j4Var.f4685L && E2.l.a(this.f4686M, j4Var.f4686M) && this.f4687N == j4Var.f4687N && E2.l.a(this.f4688O, j4Var.f4688O) && E2.l.a(this.f4689P, j4Var.f4689P) && E2.l.a(this.f4690Q, j4Var.f4690Q) && E2.l.a(this.f4691R, j4Var.f4691R) && E2.l.a(this.f4692S, j4Var.f4692S) && E2.l.a(this.f4693T, j4Var.f4693T) && this.f4694U == j4Var.f4694U && E2.l.a(this.f4695V, j4Var.f4695V);
    }

    public final Map f() {
        return this.f4700e;
    }

    public final int hashCode() {
        int iC = B.j.c(this.f4703h, B.j.c(this.f4702g, B.j.c(this.f4701f, (this.f4700e.hashCode() + ((this.f4699d.hashCode() + p046m0.a.b((this.f4697b.hashCode() + (Boolean.hashCode(this.f4696a) * 31)) * 31, 31, this.f4698c)) * 31)) * 31, 31), 31), 31);
        String str = this.f4704i;
        int iHashCode = (this.f4708m.hashCode() + ((this.f4707l.hashCode() + ((this.f4706k.hashCode() + ((this.f4705j.hashCode() + ((iC + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31;
        F0 f4 = this.f4709n;
        int iB = p046m0.a.b(p046m0.a.b(p046m0.a.b(p046m0.a.b(p046m0.a.b(p046m0.a.b(p046m0.a.b((iHashCode + (f4 == null ? 0 : f4.hashCode())) * 31, 31, this.f4710o), 31, this.f4711p), 31, this.f4712q), 31, this.f4713r), 31, this.f4714s), 31, this.f4715t), 31, this.f4716u);
        String str2 = this.f4717v;
        int iB2 = p046m0.a.b((iB + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f4718w);
        i4 i4Var = this.f4719x;
        int iA = AbstractC0649j.a(this.f4676A, p046m0.a.b(p046m0.a.b((iB2 + (i4Var == null ? 0 : i4Var.hashCode())) * 31, 31, this.f4720y), 31, this.f4721z), 31);
        h4 h4Var = this.f4677B;
        int iB3 = p046m0.a.b((iA + (h4Var == null ? 0 : h4Var.hashCode())) * 31, 31, this.f4678C);
        Boolean bool = this.D;
        int iB4 = p046m0.a.b(B.j.b(p046m0.a.b(B.j.b(p046m0.a.b(AbstractC0649j.a(this.f4682I, B.j.c(this.f4681H, (Double.hashCode(this.f4680G) + p046m0.a.b(B.j.b((iB3 + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.E), 31, this.f4679F)) * 31, 31), 31), 31, this.f4683J), 31, this.f4684K), 31, this.f4685L), 31, this.f4686M), 31, this.f4687N);
        String str3 = this.f4688O;
        int iHashCode2 = (iB4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f4689P;
        return this.f4695V.hashCode() + p046m0.a.b((this.f4693T.hashCode() + ((this.f4692S.hashCode() + ((this.f4691R.hashCode() + ((this.f4690Q.hashCode() + ((iHashCode2 + (str4 != null ? str4.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f4694U);
    }

    public final String toString() {
        return "UiState(booting=" + this.f4696a + ", settings=" + this.f4697b + ", settingsLoaded=" + this.f4698c + ", library=" + this.f4699d + ", tracks=" + this.f4700e + ", userPlaylists=" + this.f4701f + ", downloads=" + this.f4702g + ", profiles=" + this.f4703h + ", activeProfileId=" + this.f4704i + ", downloadingIds=" + this.f4705j + ", downloadProgress=" + this.f4706k + ", nav=" + this.f4707l + ", libraryTab=" + this.f4708m + ", detail=" + this.f4709n + ", playerOpen=" + this.f4710o + ", queueOpen=" + this.f4711p + ", lyricsOpen=" + this.f4712q + ", settingsOpen=" + this.f4713r + ", aboutOpen=" + this.f4714s + ", guideOpen=" + this.f4715t + ", profileEditorOpen=" + this.f4716u + ", profileEditorId=" + this.f4717v + ", playlistModalOpen=" + this.f4718w + ", trackMenu=" + this.f4719x + ", launchVisible=" + this.f4720y + ", launchPreview=" + this.f4721z + ", launchNonce=" + this.f4676A + ", toast=" + this.f4677B + ", playerReady=" + this.f4678C + ", backendOnline=" + this.D + ", currentTrackId=" + this.E + ", isPlaying=" + this.f4679F + ", durationSec=" + this.f4680G + ", queue=" + this.f4681H + ", queueIndex=" + this.f4682I + ", shuffle=" + this.f4683J + ", repeat=" + this.f4684K + ", radioActive=" + this.f4685L + ", radioMood=" + this.f4686M + ", radioLoading=" + this.f4687N + ", radioError=" + this.f4688O + ", playbackError=" + this.f4689P + ", homeFeed=" + this.f4690Q + ", rec=" + this.f4691R + ", search=" + this.f4692S + ", lyrics=" + this.f4693T + ", visualizerGranted=" + this.f4694U + ", performance=" + this.f4695V + ")";
    }
}
