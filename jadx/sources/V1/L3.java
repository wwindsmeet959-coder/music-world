package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import com.ar.music.app.data.ProfileKt;
import com.ar.music.app.data.ProfileTheme;
import com.ar.music.app.data.UserProfile;
import java.util.List;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p031i0.C0620e;
import p031i0.C0621f;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0782f;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class L3 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProfileTheme f4031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ UserProfile f4032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f4033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f4034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S2 f4035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ j4 f4036i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ List f4037j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f4038k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ W1.b f4039l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ W1.a f4040m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f4041n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4042o;

    public L3(ProfileTheme profileTheme, UserProfile userProfile, boolean z3, List list, S2 s3, j4 j4Var, List list2, long j4, W1.b bVar, W1.a aVar, String str, InterfaceC0102c0 interfaceC0102c0) {
        this.f4031d = profileTheme;
        this.f4032e = userProfile;
        this.f4033f = z3;
        this.f4034g = list;
        this.f4035h = s3;
        this.f4036i = j4Var;
        this.f4037j = list2;
        this.f4038k = j4;
        this.f4039l = bVar;
        this.f4040m = aVar;
        this.f4041n = str;
        this.f4042o = interfaceC0102c0;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:116:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:120:0x06e3  */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0809h c0809h;
        W1.b bVar;
        W1.a aVar;
        float f4;
        int i4;
        boolean z3;
        C0809h c0809h2;
        int i5;
        W1.b bVar2;
        W1.a aVar2;
        J.W w3;
        V.h hVar;
        String str;
        boolean zG;
        Object objL;
        S2 s3;
        long jW;
        float f5;
        C0127p c0127p = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p.C()) {
            c0127p.Q();
        } else {
            V.n nVar = V.n.f3688a;
            C0779c c0779c = AbstractC0785i.f10861c;
            V.g gVar = V.b.f3673p;
            C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p, 0);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, nVar);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0809h c0809h3 = C0811j.f11351f;
            C0103d.V(c0809h3, c0127p, c0798wA);
            C0809h c0809h4 = C0811j.f11350e;
            C0103d.V(c0809h4, c0127p, interfaceC0124n0N);
            C0809h c0809h5 = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h5);
            }
            C0809h c0809h6 = C0811j.f11349d;
            C0103d.V(c0809h6, c0127p, qVarD);
            V.q qVarN = G2.a.n(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar, 1.0f), 4), p086x.e.f12236a);
            ProfileTheme profileTheme = this.f4031d;
            AbstractC0790n.a(androidx.compose.foundation.a.a(qVarN, I0.E.m(p067r2.m.u(new C0518u(AbstractC0514p.d(profileTheme.getC1())), new C0518u(AbstractC0514p.d(profileTheme.getC2())), new C0518u(AbstractC0514p.d(profileTheme.getC3()))))), c0127p, 0);
            float f6 = 16;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f6));
            V.h hVar2 = V.b.f3671n;
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, hVar2, c0127p, 48);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            V.q qVarD2 = V.a.d(c0127p, nVar);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h3, c0127p, e0VarB);
            C0103d.V(c0809h4, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h5);
            }
            C0103d.V(c0809h6, c0127p, qVarD2);
            float f7 = C0.w(c0127p) ? 74 : 90;
            long jM = C0.w(c0127p) ? p3.l.M(26) : p3.l.M(32);
            int i8 = UserProfile.$stable | 64;
            UserProfile userProfile = this.f4032e;
            S2 s4 = this.f4035h;
            V.g gVar2 = gVar;
            p3.d.j(userProfile, s4, f7, null, false, jM, c0127p, i8, 24);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, f6));
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar2, c0127p, 0);
            int i9 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            V.q qVarD3 = V.a.d(c0127p, qVarG);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h3, c0127p, c0798wA2);
            C0103d.V(c0809h4, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                c0809h = c0809h5;
                p046m0.a.h(i9, c0127p, i9, c0809h);
            } else {
                c0809h = c0809h5;
            }
            C0103d.V(c0809h6, c0127p, qVarD3);
            C0809h c0809h7 = c0809h;
            C0.i(B.j.k("Local profile · ", profileTheme.getLabel(), " theme"), null, null, c0127p, 0, 6);
            float f8 = 2;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f8));
            String displayName = userProfile.getDisplayName();
            W1.b bVar3 = this.f4039l;
            D0.J jB = D0.J.b(bVar3.f5201h, 0L, C0.w(c0127p) ? p3.l.M(26) : p3.l.M(32), null, null, null, 0L, 0L, null, null, 16777213);
            W1.a aVar3 = this.f4040m;
            G.M.b(displayName, null, aVar3.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, jB, c0127p, 0, 3120, 55290);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f8));
            String strY = B.j.y("@", userProfile.getUsername());
            I0.y yVar = I0.y.f1774j;
            G.M.b(strY, null, aVar3.f5179h, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar3.f5204k, 0L, 0L, yVar, null, null, 0L, 0L, null, null, 16777211), c0127p, 0, 3120, 55290);
            c0127p.V(-290145973);
            if (N2.o.G0(userProfile.getBio())) {
                bVar = bVar3;
                aVar = aVar3;
            } else {
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 5));
                aVar = aVar3;
                bVar = bVar3;
                G.M.b(userProfile.getBio(), null, aVar3.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar3.f5204k, c0127p, 0, 0, 65530);
            }
            c0127p.q(false);
            float f9 = 8;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f9));
            float f10 = 6;
            float f11 = f10;
            p072t.I.a(null, AbstractC0785i.h(f10), AbstractC0785i.h(f10), 0, 0, null, R.f.b(-1701631476, new C0276n3(userProfile, this.f4041n, 1), c0127p), c0127p, 1573296, 57);
            c0127p.q(true);
            c0127p.q(true);
            c0127p.V(585148164);
            if (userProfile.getGenres().isEmpty() && userProfile.getFavoriteArtists().isEmpty()) {
                bVar = bVar;
                z3 = false;
                i4 = 2;
            } else {
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 14));
                c0127p.V(585152373);
                if (userProfile.getGenres().isEmpty()) {
                    f4 = f11;
                } else {
                    C0.i("Favourite genres", null, null, c0127p, 6, 6);
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f11));
                    f4 = f11;
                    p072t.I.a(null, AbstractC0785i.h(f11), AbstractC0785i.h(f11), 0, 0, null, R.f.b(704974440, new G3(1, userProfile), c0127p), c0127p, 1573296, 57);
                }
                c0127p.q(false);
                if (userProfile.getFavoriteArtists().isEmpty()) {
                    f11 = f4;
                    i4 = 2;
                } else {
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, (float) 10));
                    C0.i("Favourite artists", null, null, c0127p, 6, 6);
                    float f12 = f4;
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f12));
                    i4 = 2;
                    f11 = f12;
                    p072t.I.a(null, AbstractC0785i.h(f12), AbstractC0785i.h(f12), 0, 0, null, R.f.b(-1126410465, new G3(2, userProfile), c0127p), c0127p, 1573296, 57);
                }
                z3 = false;
            }
            c0127p.q(z3);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f6));
            C0782f c0782fH = AbstractC0785i.h(f9);
            C0782f c0782fH2 = AbstractC0785i.h(f9);
            InterfaceC0102c0 interfaceC0102c0 = this.f4042o;
            p072t.I.a(null, c0782fH, c0782fH2, 0, 0, null, R.f.b(-63008910, new C0224d1(s4, userProfile, interfaceC0102c0, 4), c0127p), c0127p, 1573296, 57);
            String str2 = (String) interfaceC0102c0.getValue();
            c0127p.V(585213576);
            V.h hVar3 = V.b.f3670m;
            J.W w4 = C0119l.f2024a;
            if (str2 == null) {
                s3 = s4;
                i5 = 12;
                hVar = hVar3;
                w3 = w4;
                bVar2 = bVar;
                aVar2 = aVar;
            } else {
                float f13 = 20;
                V.q qVarN2 = G2.a.n(B.j.e(nVar, 12, c0127p, nVar, 1.0f), p086x.e.a(f13));
                W1.a aVar4 = aVar;
                long j4 = aVar4.f5183l;
                V.q qVarN3 = androidx.compose.foundation.layout.a.n(p013d1.S.d(androidx.compose.foundation.a.b(qVarN2, C0518u.c(0.1f, j4), AbstractC0514p.f7286a), 1, C0518u.c(0.35f, j4), p086x.e.a(f13)), 14);
                C0798w c0798wA3 = AbstractC0796u.a(AbstractC0785i.h(f9), gVar2, c0127p, 6);
                int i10 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
                V.q qVarD4 = V.a.d(c0127p, qVarN3);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h3, c0127p, c0798wA3);
                C0103d.V(c0809h4, c0127p, interfaceC0124n0N4);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                    c0809h2 = c0809h7;
                    p046m0.a.h(i10, c0127p, i10, c0809h2);
                } else {
                    c0809h2 = c0809h7;
                }
                C0103d.V(c0809h6, c0127p, qVarD4);
                W1.b bVar4 = bVar;
                C0809h c0809h8 = c0809h2;
                i5 = 12;
                G.M.b(str2.equals("delete") ? B.j.k("Delete “", userProfile.getDisplayName(), "”?") : B.j.k("Reset “", userProfile.getDisplayName(), "” details?"), null, aVar4.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar4.f5203j, 0L, 0L, yVar, null, null, 0L, 0L, null, null, 16777211), c0127p, 0, 0, 65530);
                bVar2 = bVar4;
                aVar2 = aVar4;
                G.M.b(str2.equals("delete") ? "Removes this local profile and its picture from this device. Your library, downloads and listening history stay; this cannot be undone." : "Clears bio, location, picture, theme, genres, favourite artists and privacy switches back to defaults. Your name and username stay.", null, aVar4.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar4.f5204k, 0L, p3.l.M(12), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65530);
                p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(f9), hVar3, c0127p, 6);
                int i11 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                V.q qVarD5 = V.a.d(c0127p, nVar);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h3, c0127p, e0VarB2);
                C0103d.V(c0809h4, c0127p, interfaceC0124n0N5);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i11))) {
                    p046m0.a.h(i11, c0127p, i11, c0809h8);
                }
                C0103d.V(c0809h6, c0127p, qVarD5);
                c0127p.V(123688499);
                boolean zG2 = c0127p.g(interfaceC0102c0);
                Object objL2 = c0127p.L();
                if (zG2) {
                    w3 = w4;
                } else {
                    w3 = w4;
                    if (objL2 == w3) {
                    }
                    c0127p.q(false);
                    hVar = hVar3;
                    C0.j("Cancel", (D2.a) objL2, null, null, null, false, false, false, false, true, c0127p, 805306374, 508);
                    if (str2.equals("delete")) {
                        str = "Yes, delete";
                    } else {
                        str = "Yes, reset";
                    }
                    boolean zA = E2.l.a(str2, "delete");
                    c0127p.V(123695613);
                    zG = c0127p.g(interfaceC0102c0) | c0127p.g(str2) | c0127p.i(s4) | c0127p.i(userProfile);
                    objL = c0127p.L();
                    if (zG || objL == w3) {
                        objL = new C0278o0(str2, s4, userProfile, interfaceC0102c0);
                        c0127p.f0(objL);
                    }
                    c0127p.q(false);
                    s3 = s4;
                    C0.j(str, (D2.a) objL, null, null, null, zA, false, false, false, true, c0127p, 805306368, 476);
                    c0127p.q(true);
                    c0127p.s();
                }
                objL2 = new C0267m(interfaceC0102c0, 15);
                c0127p.f0(objL2);
                c0127p.q(false);
                hVar = hVar3;
                C0.j("Cancel", (D2.a) objL2, null, null, null, false, false, false, false, true, c0127p, 805306374, 508);
                if (str2.equals("delete")) {
                    str = "Yes, delete";
                } else {
                    str = "Yes, reset";
                }
                boolean zA2 = E2.l.a(str2, "delete");
                c0127p.V(123695613);
                zG = c0127p.g(interfaceC0102c0) | c0127p.g(str2) | c0127p.i(s4) | c0127p.i(userProfile);
                objL = c0127p.L();
                if (zG) {
                    objL = new C0278o0(str2, s4, userProfile, interfaceC0102c0);
                    c0127p.f0(objL);
                } else {
                    objL = new C0278o0(str2, s4, userProfile, interfaceC0102c0);
                    c0127p.f0(objL);
                }
                c0127p.q(false);
                s3 = s4;
                C0.j(str, (D2.a) objL, null, null, null, zA2, false, false, false, true, c0127p, 805306368, 476);
                c0127p.q(true);
                c0127p.s();
            }
            c0127p.t();
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 18));
            if (this.f4033f) {
                c0127p.V(964141681);
                p064q2.i iVarF = p064q2.a.f("Liked songs", String.valueOf(this.f4034g.size()));
                C0621f c0621fE = p3.l.E();
                c0127p.V(585296101);
                boolean zI = c0127p.i(s3);
                Object objL3 = c0127p.L();
                if (zI || objL3 == w3) {
                    objL3 = new C0246h3(s3, 15);
                    c0127p.f0(objL3);
                }
                c0127p.t();
                p064q2.o oVar = new p064q2.o(iVarF, c0621fE, (D2.a) objL3);
                p064q2.i iVarF2 = p064q2.a.f("Total playlists", String.valueOf(this.f4036i.f4701f.size()));
                C0621f c0621fZ = G2.a.z();
                c0127p.V(585301321);
                boolean zI2 = c0127p.i(s3);
                Object objL4 = c0127p.L();
                if (zI2 || objL4 == w3) {
                    objL4 = new C0246h3(s3, 16);
                    c0127p.f0(objL4);
                }
                c0127p.t();
                p064q2.o oVar2 = new p064q2.o(iVarF2, c0621fZ, (D2.a) objL4);
                p064q2.i iVarF3 = p064q2.a.f("Recently played", String.valueOf(this.f4037j.size()));
                C0621f c0621fX = G2.a.x();
                c0127p.V(585306309);
                boolean zI3 = c0127p.i(s3);
                Object objL5 = c0127p.L();
                if (zI3 || objL5 == w3) {
                    objL5 = new C0246h3(s3, 17);
                    c0127p.f0(objL5);
                }
                c0127p.t();
                p064q2.o oVar3 = new p064q2.o(iVarF3, c0621fX, (D2.a) objL5);
                p064q2.i iVarF4 = p064q2.a.f("Collection time", (this.f4038k / ((long) 60)) + " min");
                C0621f c0621fB = p3.l.f10042g;
                if (c0621fB == null) {
                    C0620e c0620e = new C0620e("Rounded.DiscFull", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i12 = p031i0.G.f8411a;
                    p009c0.S s5 = new p009c0.S(C0518u.f7293b);
                    E2.z zVar = new E2.z(3, false);
                    zVar.m(20.0f, 16.0f);
                    zVar.j(2.0f);
                    zVar.r(-2.0f);
                    zVar.j(-2.0f);
                    zVar.r(2.0f);
                    zVar.f();
                    zVar.m(20.0f, 8.0f);
                    zVar.r(3.0f);
                    zVar.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                    zVar.o(1.0f, -0.45f, 1.0f, -1.0f);
                    zVar.k(22.0f, 8.0f);
                    zVar.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    zVar.o(-1.0f, 0.45f, -1.0f, 1.0f);
                    zVar.f();
                    zVar.m(10.0f, 4.0f);
                    zVar.h(-4.42f, 0.0f, -8.0f, 3.58f, -8.0f, 8.0f);
                    zVar.o(3.58f, 8.0f, 8.0f, 8.0f);
                    zVar.o(8.0f, -3.58f, 8.0f, -8.0f);
                    zVar.o(-3.58f, -8.0f, -8.0f, -8.0f);
                    zVar.f();
                    zVar.m(10.0f, 14.0f);
                    zVar.h(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
                    zVar.o(0.9f, -2.0f, 2.0f, -2.0f);
                    zVar.o(2.0f, 0.9f, 2.0f, 2.0f);
                    zVar.o(-0.9f, 2.0f, -2.0f, 2.0f);
                    zVar.f();
                    C0620e.a(c0620e, zVar.f883d, s5);
                    c0621fB = c0620e.b();
                    p3.l.f10042g = c0621fB;
                }
                for (List<p064q2.o> list : p067r2.l.C(C0.w(c0127p) ? i4 : 4, p067r2.m.u(oVar, oVar2, oVar3, new p064q2.o(iVarF4, c0621fB, null)))) {
                    V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    float f14 = 10;
                    char c4 = 6;
                    p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.h(f14), hVar, c0127p, 6);
                    int iH = C0103d.H(c0127p);
                    InterfaceC0124n0 interfaceC0124n0Y = c0127p.y();
                    V.q qVarD6 = V.a.d(c0127p, qVarH);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810iA = C0811j.a();
                    c0127p.Z();
                    if (c0127p.B()) {
                        c0127p.m(c0810iA);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(C0811j.c(), c0127p, e0VarB3);
                    C0103d.V(C0811j.e(), c0127p, interfaceC0124n0Y);
                    C0809h c0809hB = C0811j.b();
                    if (c0127p.B() || !E2.l.a(c0127p.L(), Integer.valueOf(iH))) {
                        p046m0.a.h(iH, c0127p, iH, c0809hB);
                    }
                    C0103d.V(C0811j.d(), c0127p, qVarD6);
                    c0127p.V(-289935643);
                    for (p064q2.o oVar4 : list) {
                        p064q2.i iVar = (p064q2.i) oVar4.f10138d;
                        C0621f c0621f = (C0621f) oVar4.f10139e;
                        D2.a aVar5 = (D2.a) oVar4.f10140f;
                        String str3 = (String) iVar.f10128d;
                        String str4 = (String) iVar.f10129e;
                        float f15 = 20;
                        V.q qVarN4 = G2.a.n(p072t.g0.f10851b.g(1.0f, true), p086x.e.a(f15));
                        if (aVar2.f()) {
                            int i13 = C0518u.f7300i;
                            jW = AbstractC0514p.w();
                            f5 = 0.05f;
                        } else {
                            int i14 = C0518u.f7300i;
                            jW = AbstractC0514p.w();
                            f5 = 0.55f;
                        }
                        V.q qVarD7 = p013d1.S.d(androidx.compose.foundation.a.b(qVarN4, C0518u.c(f5, jW), AbstractC0514p.f7286a), 1, aVar2.e(), p086x.e.a(f15));
                        if (aVar5 != null) {
                            qVarD7 = androidx.compose.foundation.a.f(qVarD7, false, null, null, aVar5, 7);
                        }
                        V.q qVarN5 = androidx.compose.foundation.layout.a.n(qVarD7, i5);
                        V.g gVar3 = gVar2;
                        C0798w c0798wA4 = AbstractC0796u.a(AbstractC0785i.f10861c, gVar3, c0127p, 0);
                        int iH2 = C0103d.H(c0127p);
                        InterfaceC0124n0 interfaceC0124n0Y2 = c0127p.y();
                        V.q qVarD8 = V.a.d(c0127p, qVarN5);
                        InterfaceC0812k.f11355c.getClass();
                        C0810i c0810iA2 = C0811j.a();
                        c0127p.Z();
                        if (c0127p.B()) {
                            c0127p.m(c0810iA2);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.c(), c0127p, c0798wA4);
                        C0103d.V(C0811j.e(), c0127p, interfaceC0124n0Y2);
                        C0809h c0809hB2 = C0811j.b();
                        if (c0127p.B() || !E2.l.a(c0127p.L(), Integer.valueOf(iH2))) {
                            p046m0.a.h(iH2, c0127p, iH2, c0809hB2);
                        }
                        C0103d.V(C0811j.d(), c0127p, qVarD8);
                        V.h hVar4 = hVar2;
                        p072t.e0 e0VarB4 = p072t.d0.b(AbstractC0785i.h(f11), hVar4, c0127p, 54);
                        int iH3 = C0103d.H(c0127p);
                        InterfaceC0124n0 interfaceC0124n0Y3 = c0127p.y();
                        V.q qVarD9 = V.a.d(c0127p, nVar);
                        C0810i c0810iA3 = C0811j.a();
                        c0127p.Z();
                        if (c0127p.B()) {
                            c0127p.m(c0810iA3);
                        } else {
                            c0127p.i0();
                        }
                        C0103d.V(C0811j.c(), c0127p, e0VarB4);
                        C0103d.V(C0811j.e(), c0127p, interfaceC0124n0Y3);
                        C0809h c0809hB3 = C0811j.b();
                        if (c0127p.B() || !E2.l.a(c0127p.L(), Integer.valueOf(iH3))) {
                            p046m0.a.h(iH3, c0127p, iH3, c0809hB3);
                        }
                        C0103d.V(C0811j.d(), c0127p, qVarD9);
                        AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, 14), aVar2.a(), c0127p, 432);
                        G.M.b(str3, null, aVar2.c(), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar2.b(), 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 3120, 55290);
                        c0127p.s();
                        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f11));
                        G.M.b(str4, null, aVar2.b(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.c(), 0L, p3.l.M(26), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65530);
                        c0127p.s();
                        c4 = 6;
                        gVar2 = gVar3;
                        hVar2 = hVar4;
                        i5 = 12;
                        hVar = hVar;
                    }
                    c0127p.t();
                    c0127p.s();
                    AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f14));
                    hVar = hVar;
                }
                c0127p.t();
            } else {
                c0127p.V(966607452);
                G.M.b("Listening stats, top artists, moods and recently played are hidden on this profile because “Private local presentation” is on. Turn it off in Edit profile to show them.", null, aVar2.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.b(), 0L, p3.l.M(i5), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 6, 0, 65530);
                c0127p.t();
            }
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f8));
            G.M.b(ProfileKt.consentLine(), null, aVar2.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.b(), 0L, p3.l.M(11), null, null, null, 0L, 0L, null, null, 16777213), c0127p, 0, 0, 65530);
            c0127p.s();
        }
        return p064q2.y.f10150a;
    }
}
