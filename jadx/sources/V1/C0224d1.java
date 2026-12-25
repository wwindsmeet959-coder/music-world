package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.RendererCapabilities;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.ProfileKt;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserProfile;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p031i0.C0620e;
import p031i0.C0621f;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0224d1 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4526g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0224d1(h4 h4Var, S2 s3, W1.b bVar) {
        this.f4523d = 1;
        this.f4525f = h4Var;
        this.f4526g = s3;
        this.f4524e = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:104:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:106:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:111:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:171:0x0a49 A[PHI: r27 r36
      0x0a49: PHI (r27v4 java.lang.Object) = (r27v1 java.lang.Object), (r27v5 java.lang.Object), (r27v10 java.lang.Object) binds: [B:170:0x0a47, B:163:0x092b, B:153:0x07fc] A[DONT_GENERATE, DONT_INLINE]
      0x0a49: PHI (r36v2 V1.h4) = (r36v0 V1.h4), (r36v3 V1.h4), (r36v8 V1.h4) binds: [B:170:0x0a47, B:163:0x092b, B:153:0x07fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:194:0x0b73  */
    /* JADX WARN: Code duplicated, block: B:72:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x03da  */
    /* JADX WARN: Code duplicated, block: B:78:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:81:0x0401  */
    /* JADX WARN: Code duplicated, block: B:83:0x0405  */
    /* JADX WARN: Code duplicated, block: B:86:0x0441  */
    /* JADX WARN: Code duplicated, block: B:87:0x0445  */
    /* JADX WARN: Code duplicated, block: B:92:0x0460  */
    /* JADX WARN: Code duplicated, block: B:95:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:96:0x04b0  */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0621f c0621fB;
        long jD;
        String title;
        p064q2.y yVar;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        S2 s3;
        boolean zI;
        Object objL;
        J.W w3 = C0119l.f2024a;
        V.n nVar = V.n.f3688a;
        int i9 = 1;
        p064q2.y yVar2 = p064q2.y.f10150a;
        Object obj4 = this.f4524e;
        Object obj5 = this.f4525f;
        Object obj6 = this.f4526g;
        switch (this.f4523d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((17 & iIntValue) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    G.M.b(E2.l.a(((Q3) obj5).f4150a, "loading") ? "Finding songs in your recent moods and from artists you have been playing…" : "Play a few more songs to tune this shelf.", null, ((W1.a) obj6).f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((W1.b) obj4).f5203j, c0127p, 0, 0, 65530);
                }
                return yVar2;
            case 1:
                Object obj7 = obj4;
                C0127p c0127p2 = (C0127p) obj2;
                ((Number) obj3).intValue();
                E2.l.e("$this$AnimatedVisibility", (p049n.j) obj);
                h4 h4Var = (h4) obj5;
                if (h4Var != null) {
                    long jD2 = AbstractC0514p.d(((W1.a) c0127p2.l(W1.c.f5208c)).f5172a ? 4281084977L : 4280163611L);
                    String str = h4Var.f4639c;
                    int iHashCode = str.hashCode();
                    if (iHashCode == -1867169789) {
                        h4Var = h4Var;
                        obj7 = obj7;
                        if (str.equals("success")) {
                            c0621fB = p000a.a.f5544d;
                            if (c0621fB == null) {
                                C0620e c0620e = new C0620e("Rounded.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i10 = p031i0.G.f8411a;
                                p009c0.S s4 = new p009c0.S(C0518u.f7293b);
                                E2.z zVarD = B.j.d(12.0f, 2.0f);
                                zVarD.g(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                zVarD.o(4.48f, 10.0f, 10.0f, 10.0f);
                                zVarD.o(10.0f, -4.48f, 10.0f, -10.0f);
                                zVarD.n(17.52f, 2.0f, 12.0f, 2.0f);
                                zVarD.f();
                                zVarD.m(9.29f, 16.29f);
                                zVarD.k(5.7f, 12.7f);
                                zVarD.h(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
                                zVarD.h(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
                                zVarD.k(10.0f, 14.17f);
                                zVarD.l(6.88f, -6.88f);
                                zVarD.h(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
                                zVarD.h(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
                                zVarD.l(-7.59f, 7.59f);
                                zVarD.h(-0.38f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
                                zVarD.f();
                                C0620e.a(c0620e, zVarD.f883d, s4);
                                c0621fB = c0620e.b();
                                p000a.a.f5544d = c0621fB;
                            }
                        } else {
                            c0621fB = p3.d.C();
                        }
                    } else if (iHashCode == 96784904) {
                        h4Var = h4Var;
                        obj7 = obj7;
                        if (str.equals("error")) {
                            c0621fB = p046m0.d.f8945b;
                            if (c0621fB == null) {
                                C0620e c0620e2 = new C0620e("Rounded.ErrorOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i11 = p031i0.G.f8411a;
                                p009c0.S s5 = new p009c0.S(C0518u.f7293b);
                                E2.z zVarD2 = B.j.d(12.0f, 7.0f);
                                zVarD2.h(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                                zVarD2.r(4.0f);
                                zVarD2.h(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                                zVarD2.o(-1.0f, -0.45f, -1.0f, -1.0f);
                                zVarD2.k(11.0f, 8.0f);
                                zVarD2.h(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                                zVarD2.f();
                                zVarD2.m(11.99f, 2.0f);
                                zVarD2.g(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                                zVarD2.o(4.47f, 10.0f, 9.99f, 10.0f);
                                zVarD2.g(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
                                zVarD2.n(17.52f, 2.0f, 11.99f, 2.0f);
                                zVarD2.f();
                                zVarD2.m(12.0f, 20.0f);
                                zVarD2.h(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
                                zVarD2.o(3.58f, -8.0f, 8.0f, -8.0f);
                                zVarD2.o(8.0f, 3.58f, 8.0f, 8.0f);
                                zVarD2.o(-3.58f, 8.0f, -8.0f, 8.0f);
                                zVarD2.f();
                                zVarD2.m(13.0f, 17.0f);
                                zVarD2.j(-2.0f);
                                zVarD2.r(-2.0f);
                                zVarD2.j(2.0f);
                                zVarD2.r(2.0f);
                                zVarD2.f();
                                C0620e.a(c0620e2, zVarD2.f883d, s5);
                                c0621fB = c0620e2.b();
                                p046m0.d.f8945b = c0621fB;
                            }
                        } else {
                            c0621fB = p3.d.C();
                        }
                    } else if (iHashCode == 1124446108 && str.equals("warning")) {
                        C0621f c0621fB2 = G2.a.f1415j;
                        if (c0621fB2 == null) {
                            C0620e c0620e3 = new C0620e("Rounded.WarningAmber", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i12 = p031i0.G.f8411a;
                            p009c0.S s6 = new p009c0.S(C0518u.f7293b);
                            E2.z zVar = new E2.z(3, false);
                            zVar.m(12.0f, 5.99f);
                            zVar.k(19.53f, 19.0f);
                            zVar.k(4.47f, 19.0f);
                            zVar.k(12.0f, 5.99f);
                            zVar.m(2.74f, 18.0f);
                            zVar.h(-0.77f, 1.33f, 0.19f, 3.0f, 1.73f, 3.0f);
                            zVar.j(15.06f);
                            zVar.h(1.54f, 0.0f, 2.5f, -1.67f, 1.73f, -3.0f);
                            zVar.k(13.73f, 4.99f);
                            zVar.h(-0.77f, -1.33f, -2.69f, -1.33f, -3.46f, 0.0f);
                            zVar.k(2.74f, 18.0f);
                            zVar.f();
                            zVar.m(11.0f, 11.0f);
                            zVar.r(2.0f);
                            zVar.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                            zVar.o(1.0f, -0.45f, 1.0f, -1.0f);
                            zVar.r(-2.0f);
                            zVar.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                            zVar.o(-1.0f, 0.45f, -1.0f, 1.0f);
                            zVar.f();
                            zVar.m(11.0f, 16.0f);
                            zVar.j(2.0f);
                            zVar.r(2.0f);
                            zVar.j(-2.0f);
                            zVar.f();
                            C0620e.a(c0620e3, zVar.f883d, s6);
                            c0621fB2 = c0620e3.b();
                            G2.a.f1415j = c0621fB2;
                        }
                        c0621fB = c0621fB2;
                    } else {
                        h4Var = h4Var;
                        obj7 = obj7;
                        c0621fB = p3.d.C();
                    }
                    int iHashCode2 = str.hashCode();
                    if (iHashCode2 != -1867169789) {
                        if (iHashCode2 != 96784904) {
                            if (iHashCode2 == 1124446108 && str.equals("warning")) {
                                jD = AbstractC0514p.d(4293308766L);
                            } else {
                                jD = AbstractC0514p.d(4294940009L);
                            }
                        } else if (str.equals("error")) {
                            jD = AbstractC0514p.d(4294938490L);
                        } else {
                            jD = AbstractC0514p.d(4294940009L);
                        }
                    } else if (str.equals("success")) {
                        jD = AbstractC0514p.d(4286567331L);
                    } else {
                        jD = AbstractC0514p.d(4294940009L);
                    }
                    long j4 = jD;
                    V.q qVarY = androidx.compose.foundation.layout.a.y(nVar, 460);
                    p086x.d dVar = p086x.e.f12236a;
                    V.q qVarD = p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(qVarY, dVar), C0518u.c(0.96f, jD2), AbstractC0514p.f7286a), 1, C0518u.c(0.14f, C0518u.f7295d), dVar);
                    c0127p2.V(1260991598);
                    S2 s7 = (S2) obj6;
                    boolean zI2 = c0127p2.i(s7);
                    Object objL2 = c0127p2.L();
                    if (zI2 || objL2 == w3) {
                        objL2 = new C0219c1(s7, 22);
                        c0127p2.f0(objL2);
                    }
                    c0127p2.q(false);
                    V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(qVarD, false, null, null, (D2.a) objL2, 7), 16, 11);
                    p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(9), V.b.f3671n, c0127p2, 54);
                    int i13 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p2.n();
                    V.q qVarD2 = V.a.d(c0127p2, qVarO);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i = C0811j.f11347b;
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, e0VarB);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N);
                    C0809h c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i13))) {
                        p046m0.a.h(i13, c0127p2, i13, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD2);
                    AbstractC0078n.a(c0621fB, null, androidx.compose.foundation.layout.a.t(nVar, 17), j4, c0127p2, 432);
                    G.M.b(h4Var.f4638b, null, AbstractC0514p.d(4294308847L), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, D0.J.b(((W1.b) obj7).f5204k, 0L, 0L, I0.y.f1773i, null, null, 0L, 0L, null, null, 16777211), c0127p2, RendererCapabilities.DECODER_SUPPORT_MASK, 3120, 55290);
                    c0127p2.q(true);
                }
                return yVar2;
            case 2:
                C0127p c0127p3 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue2 & 17) == 16 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.h(4), V.b.f3673p, c0127p3, 6);
                    int i14 = c0127p3.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p3.n();
                    V.q qVarD3 = V.a.d(c0127p3, nVar);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i2 = C0811j.f11347b;
                    c0127p3.Z();
                    if (c0127p3.f2058O) {
                        c0127p3.m(c0810i2);
                    } else {
                        c0127p3.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p3, c0798wA);
                    C0103d.V(C0811j.f11350e, c0127p3, interfaceC0124n0N2);
                    C0809h c0809h2 = C0811j.f11352g;
                    if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i14))) {
                        p046m0.a.h(i14, c0127p3, i14, c0809h2);
                    }
                    C0103d.V(C0811j.f11349d, c0127p3, qVarD3);
                    W1.b bVar = (W1.b) obj4;
                    W1.a aVar = (W1.a) obj6;
                    G.M.b("Now playing", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.M(10), null, null, null, 0L, 0L, null, null, 16777213), c0127p3, 6, 0, 65530);
                    j4 j4Var = (j4) obj5;
                    Track track = (Track) j4Var.f4700e.get(j4Var.E);
                    if (track == null || (title = track.getTitle()) == null) {
                        title = "Nothing playing";
                    }
                    G.M.b(title, null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5202i, c0127p3, 0, 0, 65530);
                    c0127p3.V(98584913);
                    if (j4Var.f4685L) {
                        G.M.b(B.j.y("Mood radio · ", ModelsKt.moodLabel(j4Var.f4686M)), null, aVar.f5179h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p3, 0, 0, 65530);
                    }
                    c0127p3.q(false);
                    c0127p3.q(true);
                }
                return yVar2;
            case 3:
                C0127p c0127p4 = (C0127p) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue3 & 17) == 16 && c0127p4.C()) {
                    c0127p4.Q();
                    return yVar2;
                }
                C0779c c0779c = AbstractC0785i.f10861c;
                V.g gVar = V.b.f3673p;
                C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar, c0127p4, 0);
                int i15 = c0127p4.f2059P;
                InterfaceC0124n0 interfaceC0124n0N3 = c0127p4.n();
                V.q qVarD4 = V.a.d(c0127p4, nVar);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i3 = C0811j.f11347b;
                c0127p4.Z();
                if (c0127p4.f2058O) {
                    c0127p4.m(c0810i3);
                } else {
                    c0127p4.i0();
                }
                C0809h c0809h3 = C0811j.f11351f;
                C0103d.V(c0809h3, c0127p4, c0798wA2);
                C0809h c0809h4 = C0811j.f11350e;
                C0103d.V(c0809h4, c0127p4, interfaceC0124n0N3);
                C0809h c0809h5 = C0811j.f11352g;
                if (!c0127p4.f2058O) {
                    yVar = yVar2;
                    if (!E2.l.a(c0127p4.L(), Integer.valueOf(i15))) {
                    }
                    C0809h c0809h6 = C0811j.f11349d;
                    C0103d.V(c0809h6, c0127p4, qVarD4);
                    p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p4, 48);
                    i4 = c0127p4.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p4.n();
                    V.q qVarD5 = V.a.d(c0127p4, nVar);
                    c0127p4.Z();
                    if (c0127p4.f2058O) {
                        c0127p4.m(c0810i3);
                    } else {
                        c0127p4.i0();
                    }
                    C0103d.V(c0809h3, c0127p4, e0VarB2);
                    C0103d.V(c0809h4, c0127p4, interfaceC0124n0N4);
                    if (c0127p4.f2058O || !E2.l.a(c0127p4.L(), Integer.valueOf(i4))) {
                        p046m0.a.h(i4, c0127p4, i4, c0809h5);
                    }
                    C0103d.V(c0809h6, c0127p4, qVarD5);
                    if (C0.w(c0127p4)) {
                        i5 = 70;
                    } else {
                        i5 = 86;
                    }
                    V.q qVarT = androidx.compose.foundation.layout.a.t(nVar, i5);
                    p086x.d dVar2 = p086x.e.f12236a;
                    W1.a aVar2 = (W1.a) obj6;
                    V.q qVarD6 = p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(qVarT, dVar2), aVar2.f5181j, AbstractC0514p.f7286a), 1, aVar2.f5177f, dVar2);
                    p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
                    i6 = c0127p4.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N5 = c0127p4.n();
                    V.q qVarD7 = V.a.d(c0127p4, qVarD6);
                    c0127p4.Z();
                    if (c0127p4.f2058O) {
                        c0127p4.m(c0810i3);
                    } else {
                        c0127p4.i0();
                    }
                    C0103d.V(c0809h3, c0127p4, hE);
                    C0103d.V(c0809h4, c0127p4, interfaceC0124n0N5);
                    if (c0127p4.f2058O || !E2.l.a(c0127p4.L(), Integer.valueOf(i6))) {
                        p046m0.a.h(i6, c0127p4, i6, c0809h5);
                    }
                    C0103d.V(c0809h6, c0127p4, qVarD7);
                    AbstractC0078n.a(E1.b.P(), null, androidx.compose.foundation.layout.a.t(nVar, 34), aVar2.f5179h, c0127p4, 432);
                    c0127p4.q(true);
                    AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.x(nVar, 16));
                    V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                    C0798w c0798wA3 = AbstractC0796u.a(c0779c, gVar, c0127p4, 0);
                    i7 = c0127p4.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N6 = c0127p4.n();
                    V.q qVarD8 = V.a.d(c0127p4, qVarG);
                    c0127p4.Z();
                    if (c0127p4.f2058O) {
                        c0127p4.m(c0810i3);
                    } else {
                        c0127p4.i0();
                    }
                    C0103d.V(c0809h3, c0127p4, c0798wA3);
                    C0103d.V(c0809h4, c0127p4, interfaceC0124n0N6);
                    if (c0127p4.f2058O || !E2.l.a(c0127p4.L(), Integer.valueOf(i7))) {
                        p046m0.a.h(i7, c0127p4, i7, c0809h5);
                    }
                    C0103d.V(c0809h6, c0127p4, qVarD8);
                    C0.i("Local profile", null, null, c0127p4, 6, 6);
                    AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar, 2));
                    W1.b bVar2 = (W1.b) obj4;
                    D0.J j5 = bVar2.f5201h;
                    if (C0.w(c0127p4)) {
                        i8 = 25;
                    } else {
                        i8 = 30;
                    }
                    G.M.b("Create your profile", null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(j5, 0L, p3.l.M(i8), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 6, 0, 65530);
                    AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar, 3));
                    G.M.b("A name, a unique-on-this-device username, a bio and a theme. Everything stays on this device — no account or sign-in is needed.", null, aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar2.f5204k, c0127p4, 6, 0, 65530);
                    AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar, 10));
                    c0127p4.V(-290209606);
                    s3 = (S2) obj5;
                    zI = c0127p4.i(s3);
                    objL = c0127p4.L();
                    if (zI || objL == w3) {
                        objL = new C0246h3(s3, 14);
                        c0127p4.f0(objL);
                    }
                    c0127p4.q(false);
                    C0.j("Create profile", (D2.a) objL, null, p3.l.D(), null, true, false, false, false, false, c0127p4, 196614, 980);
                    c0127p4.q(true);
                    c0127p4.q(true);
                    AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar, 14));
                    G.M.b(ProfileKt.consentLine(), null, aVar2.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar2.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 0, 0, 65530);
                    c0127p4.q(true);
                    return yVar;
                }
                yVar = yVar2;
                p046m0.a.h(i15, c0127p4, i15, c0809h5);
                C0809h c0809h7 = C0811j.f11349d;
                C0103d.V(c0809h7, c0127p4, qVarD4);
                p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p4, 48);
                i4 = c0127p4.f2059P;
                InterfaceC0124n0 interfaceC0124n0N7 = c0127p4.n();
                V.q qVarD9 = V.a.d(c0127p4, nVar);
                c0127p4.Z();
                if (c0127p4.f2058O) {
                    c0127p4.m(c0810i3);
                } else {
                    c0127p4.i0();
                }
                C0103d.V(c0809h3, c0127p4, e0VarB3);
                C0103d.V(c0809h4, c0127p4, interfaceC0124n0N7);
                if (c0127p4.f2058O) {
                    p046m0.a.h(i4, c0127p4, i4, c0809h5);
                } else {
                    p046m0.a.h(i4, c0127p4, i4, c0809h5);
                }
                C0103d.V(c0809h7, c0127p4, qVarD9);
                if (C0.w(c0127p4)) {
                    i5 = 70;
                } else {
                    i5 = 86;
                }
                V.q qVarT2 = androidx.compose.foundation.layout.a.t(nVar, i5);
                p086x.d dVar3 = p086x.e.f12236a;
                W1.a aVar3 = (W1.a) obj6;
                V.q qVarD10 = p013d1.S.d(androidx.compose.foundation.a.b(G2.a.n(qVarT2, dVar3), aVar3.f5181j, AbstractC0514p.f7286a), 1, aVar3.f5177f, dVar3);
                p069s0.H hE2 = AbstractC0790n.e(V.b.f3665h, false);
                i6 = c0127p4.f2059P;
                InterfaceC0124n0 interfaceC0124n0N8 = c0127p4.n();
                V.q qVarD11 = V.a.d(c0127p4, qVarD10);
                c0127p4.Z();
                if (c0127p4.f2058O) {
                    c0127p4.m(c0810i3);
                } else {
                    c0127p4.i0();
                }
                C0103d.V(c0809h3, c0127p4, hE2);
                C0103d.V(c0809h4, c0127p4, interfaceC0124n0N8);
                if (c0127p4.f2058O) {
                    p046m0.a.h(i6, c0127p4, i6, c0809h5);
                } else {
                    p046m0.a.h(i6, c0127p4, i6, c0809h5);
                }
                C0103d.V(c0809h7, c0127p4, qVarD11);
                AbstractC0078n.a(E1.b.P(), null, androidx.compose.foundation.layout.a.t(nVar, 34), aVar3.f5179h, c0127p4, 432);
                c0127p4.q(true);
                AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.x(nVar, 16));
                V.q qVarG2 = p072t.g0.f10851b.g(1.0f, true);
                C0798w c0798wA4 = AbstractC0796u.a(c0779c, gVar, c0127p4, 0);
                i7 = c0127p4.f2059P;
                InterfaceC0124n0 interfaceC0124n0N9 = c0127p4.n();
                V.q qVarD12 = V.a.d(c0127p4, qVarG2);
                c0127p4.Z();
                if (c0127p4.f2058O) {
                    c0127p4.m(c0810i3);
                } else {
                    c0127p4.i0();
                }
                C0103d.V(c0809h3, c0127p4, c0798wA4);
                C0103d.V(c0809h4, c0127p4, interfaceC0124n0N9);
                if (c0127p4.f2058O) {
                    p046m0.a.h(i7, c0127p4, i7, c0809h5);
                } else {
                    p046m0.a.h(i7, c0127p4, i7, c0809h5);
                }
                C0103d.V(c0809h7, c0127p4, qVarD12);
                C0.i("Local profile", null, null, c0127p4, 6, 6);
                AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar, 2));
                W1.b bVar3 = (W1.b) obj4;
                D0.J j6 = bVar3.f5201h;
                if (C0.w(c0127p4)) {
                    i8 = 25;
                } else {
                    i8 = 30;
                }
                G.M.b("Create your profile", null, aVar3.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(j6, 0L, p3.l.M(i8), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 6, 0, 65530);
                AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar, 3));
                G.M.b("A name, a unique-on-this-device username, a bio and a theme. Everything stays on this device — no account or sign-in is needed.", null, aVar3.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar3.f5204k, c0127p4, 6, 0, 65530);
                AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar, 10));
                c0127p4.V(-290209606);
                s3 = (S2) obj5;
                zI = c0127p4.i(s3);
                objL = c0127p4.L();
                if (zI) {
                    objL = new C0246h3(s3, 14);
                    c0127p4.f0(objL);
                } else {
                    objL = new C0246h3(s3, 14);
                    c0127p4.f0(objL);
                }
                c0127p4.q(false);
                C0.j("Create profile", (D2.a) objL, null, p3.l.D(), null, true, false, false, false, false, c0127p4, 196614, 980);
                c0127p4.q(true);
                c0127p4.q(true);
                AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar, 14));
                G.M.b(ProfileKt.consentLine(), null, aVar3.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar3.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 0, 0, 65530);
                c0127p4.q(true);
                return yVar;
            case 4:
                C0127p c0127p5 = (C0127p) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue4 & 17) == 16 && c0127p5.C()) {
                    c0127p5.Q();
                } else {
                    c0127p5.V(-2014779935);
                    S2 s8 = (S2) obj5;
                    UserProfile userProfile = (UserProfile) obj4;
                    boolean zI3 = c0127p5.i(s8) | c0127p5.i(userProfile);
                    Object objL3 = c0127p5.L();
                    if (zI3 || objL3 == w3) {
                        objL3 = new K3(s8, userProfile, i9);
                        c0127p5.f0(objL3);
                    }
                    D2.a aVar4 = (D2.a) objL3;
                    c0127p5.q(false);
                    C0621f c0621fB3 = p000a.a.f5545e;
                    if (c0621fB3 == null) {
                        C0620e c0620e4 = new C0620e("Rounded.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i16 = p031i0.G.f8411a;
                        p009c0.S s9 = new p009c0.S(C0518u.f7293b);
                        E2.z zVar2 = new E2.z(3, false);
                        zVar2.m(3.0f, 17.46f);
                        zVar2.r(3.04f);
                        zVar2.h(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
                        zVar2.j(3.04f);
                        zVar2.h(0.13f, 0.0f, 0.26f, -0.05f, 0.35f, -0.15f);
                        zVar2.k(17.81f, 9.94f);
                        zVar2.l(-3.75f, -3.75f);
                        zVar2.k(3.15f, 17.1f);
                        zVar2.h(-0.1f, 0.1f, -0.15f, 0.22f, -0.15f, 0.36f);
                        zVar2.f();
                        zVar2.m(20.71f, 7.04f);
                        zVar2.h(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                        zVar2.l(-2.34f, -2.34f);
                        zVar2.h(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                        zVar2.l(-1.83f, 1.83f);
                        zVar2.l(3.75f, 3.75f);
                        zVar2.l(1.83f, -1.83f);
                        zVar2.f();
                        C0620e.a(c0620e4, zVar2.f883d, s9);
                        c0621fB3 = c0620e4.b();
                        p000a.a.f5545e = c0621fB3;
                    }
                    C0.j("Edit profile", aVar4, null, c0621fB3, null, true, false, false, false, true, c0127p5, 805502982, 468);
                    c0127p5.V(-2014774922);
                    boolean zI4 = c0127p5.i(s8);
                    Object objL4 = c0127p5.L();
                    if (zI4 || objL4 == w3) {
                        objL4 = new C0246h3(s8, 18);
                        c0127p5.f0(objL4);
                    }
                    c0127p5.q(false);
                    C0.j("About the Creator", (D2.a) objL4, null, p3.d.C(), null, false, false, false, false, true, c0127p5, 805306374, 500);
                    c0127p5.V(-2014770922);
                    boolean zI5 = c0127p5.i(s8);
                    Object objL5 = c0127p5.L();
                    if (zI5 || objL5 == w3) {
                        objL5 = new C0246h3(s8, 19);
                        c0127p5.f0(objL5);
                    }
                    c0127p5.q(false);
                    C0.j("Help & Guide", (D2.a) objL5, null, p046m0.d.R(), null, false, false, false, false, true, c0127p5, 805306374, 500);
                    c0127p5.V(-2014766727);
                    InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) obj6;
                    boolean zG = c0127p5.g(interfaceC0102c0);
                    Object objL6 = c0127p5.L();
                    if (zG || objL6 == w3) {
                        objL6 = new C0267m(interfaceC0102c0, 16);
                        c0127p5.f0(objL6);
                    }
                    c0127p5.q(false);
                    C0.j("Delete profile", (D2.a) objL6, null, null, null, false, false, false, false, true, c0127p5, 805306374, 508);
                    c0127p5.V(-2014763560);
                    boolean zG2 = c0127p5.g(interfaceC0102c0);
                    Object objL7 = c0127p5.L();
                    if (zG2 || objL7 == w3) {
                        objL7 = new C0267m(interfaceC0102c0, 17);
                        c0127p5.f0(objL7);
                    }
                    c0127p5.q(false);
                    C0.j("Reset details", (D2.a) objL7, null, null, null, false, false, false, false, true, c0127p5, 805306374, 508);
                }
                return yVar2;
            default:
                C0127p c0127p6 = (C0127p) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((17 & iIntValue5) == 16 && c0127p6.C()) {
                    c0127p6.Q();
                } else {
                    p072t.e0 e0VarB4 = p072t.d0.b(AbstractC0785i.h(10), V.b.f3671n, c0127p6, 54);
                    int i17 = c0127p6.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N10 = c0127p6.n();
                    V.q qVarD13 = V.a.d(c0127p6, nVar);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i4 = C0811j.f11347b;
                    c0127p6.Z();
                    if (c0127p6.f2058O) {
                        c0127p6.m(c0810i4);
                    } else {
                        c0127p6.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p6, e0VarB4);
                    C0103d.V(C0811j.f11350e, c0127p6, interfaceC0124n0N10);
                    C0809h c0809h8 = C0811j.f11352g;
                    if (c0127p6.f2058O || !E2.l.a(c0127p6.L(), Integer.valueOf(i17))) {
                        p046m0.a.h(i17, c0127p6, i17, c0809h8);
                    }
                    C0103d.V(C0811j.f11349d, c0127p6, qVarD13);
                    W1.a aVar5 = (W1.a) obj6;
                    C0.o(aVar5.f5179h, 0.0f, c0127p6, 0, 2);
                    G.M.b(B.j.k("Searching AR Stream for “", N2.o.b1(((W3) obj5).f4353a).toString(), "”…"), null, aVar5.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((W1.b) obj4).f5203j, c0127p6, 0, 0, 65530);
                    c0127p6.q(true);
                }
                return yVar2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0224d1(W1.a aVar, W3 w3, W1.b bVar) {
        this.f4523d = 5;
        this.f4526g = aVar;
        this.f4525f = w3;
        this.f4524e = bVar;
    }

    public /* synthetic */ C0224d1(W1.b bVar, W1.a aVar, Object obj, int i4) {
        this.f4523d = i4;
        this.f4524e = bVar;
        this.f4526g = aVar;
        this.f4525f = obj;
    }

    public /* synthetic */ C0224d1(Object obj, Object obj2, Object obj3, int i4) {
        this.f4523d = i4;
        this.f4525f = obj;
        this.f4524e = obj2;
        this.f4526g = obj3;
    }
}
