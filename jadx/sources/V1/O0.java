package V1;

import D0.C0042a;
import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import com.ar.music.app.data.DownloadRecord;
import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserPlaylist;
import com.ar.music.app.data.UserProfile;
import java.util.Iterator;
import java.util.List;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p013d1.AbstractC0551d;
import p031i0.C0620e;
import p031i0.C0621f;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p072t.AbstractC0796u;
import p072t.C0779c;
import p072t.C0780d;
import p072t.C0782f;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p090y.AbstractC0931k;
import p090y.C0912a0;

/* JADX INFO: loaded from: classes.dex */
public final class O0 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f4089i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public O0(j4 j4Var, S2 s3, UserProfile userProfile, W1.a aVar, W1.b bVar) {
        this.f4084d = 7;
        this.f4086f = j4Var;
        this.f4085e = s3;
        this.f4089i = userProfile;
        this.f4088h = aVar;
        this.f4087g = bVar;
    }

    private final Object d(Object obj, Object obj2, Object obj3) {
        C0810i c0810i;
        C0809h c0809h;
        C0809h c0809h2;
        long j4;
        long jC;
        C0810i c0810i2;
        C0809h c0809h3;
        C0809h c0809h4;
        C0810i c0810i3;
        C0127p c0127p;
        C0127p c0127p2 = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p2.C()) {
            c0127p2.Q();
        } else {
            V.n nVar = V.n.f3688a;
            V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            C0779c c0779c = AbstractC0785i.f10861c;
            V.g gVar = V.b.f3673p;
            C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p2, 0);
            int i4 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p2.n();
            V.q qVarD = V.a.d(c0127p2, qVarH);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i4 = C0811j.f11347b;
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i4);
            } else {
                c0127p2.i0();
            }
            C0809h c0809h5 = C0811j.f11351f;
            C0103d.V(c0809h5, c0127p2, c0798wA);
            C0809h c0809h6 = C0811j.f11350e;
            C0103d.V(c0809h6, c0127p2, interfaceC0124n0N);
            C0809h c0809h7 = C0811j.f11352g;
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i4))) {
                p046m0.a.h(i4, c0127p2, i4, c0809h7);
            }
            C0809h c0809h8 = C0811j.f11349d;
            C0103d.V(c0809h8, c0127p2, qVarD);
            V.h hVar = V.b.f3670m;
            p072t.g0 g0Var = AbstractC0785i.f10859a;
            p072t.e0 e0VarB = p072t.d0.b(g0Var, hVar, c0127p2, 48);
            int i5 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p2.n();
            V.q qVarD2 = V.a.d(c0127p2, nVar);
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i4);
            } else {
                c0127p2.i0();
            }
            C0103d.V(c0809h5, c0127p2, e0VarB);
            C0103d.V(c0809h6, c0127p2, interfaceC0124n0N2);
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i5))) {
                p046m0.a.h(i5, c0127p2, i5, c0809h7);
            }
            C0103d.V(c0809h8, c0127p2, qVarD2);
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar, c0127p2, 0);
            int i6 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p2.n();
            V.q qVarD3 = V.a.d(c0127p2, qVarG);
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i4);
            } else {
                c0127p2.i0();
            }
            C0103d.V(c0809h5, c0127p2, c0798wA2);
            C0103d.V(c0809h6, c0127p2, interfaceC0124n0N3);
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p2, i6, c0809h7);
            }
            C0103d.V(c0809h8, c0127p2, qVarD3);
            C0.i("Your library", null, null, c0127p2, 6, 6);
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, 4));
            W1.b bVar = (W1.b) this.f4087g;
            D0.J jB = D0.J.b(bVar.f5200g, 0L, p3.l.M(32), null, null, null, 0L, 0L, null, null, 16777213);
            W1.a aVar = (W1.a) this.f4088h;
            G.M.b("New playlist", null, aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p2, 6, 0, 65530);
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, 5));
            G.M.b("Give it a name. You can add songs from any track’s ••• menu afterwards.", null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p2, 6, 0, 65530);
            c0127p2.q(true);
            C0621f c0621fM = p046m0.d.M();
            float f4 = 34;
            float f5 = 17;
            c0127p2.V(1752883621);
            S2 s3 = (S2) this.f4085e;
            boolean zI = c0127p2.i(s3);
            Object objL = c0127p2.L();
            J.W w3 = C0119l.f2024a;
            if (zI || objL == w3) {
                objL = new C0219c1(s3, 20);
                c0127p2.f0(objL);
            }
            c0127p2.q(false);
            C0.k(c0621fM, (D2.a) objL, null, "Close", false, false, f4, f5, null, false, c0127p2, 14158848, 820);
            c0127p2.q(true);
            float f6 = 16;
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f6));
            V.h hVar2 = V.b.f3671n;
            p072t.e0 e0VarB2 = p072t.d0.b(g0Var, hVar2, c0127p2, 48);
            int i7 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p2.n();
            V.q qVarD4 = V.a.d(c0127p2, nVar);
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0810i = c0810i4;
                c0127p2.m(c0810i);
            } else {
                c0810i = c0810i4;
                c0127p2.i0();
            }
            C0103d.V(c0809h5, c0127p2, e0VarB2);
            C0103d.V(c0809h6, c0127p2, interfaceC0124n0N4);
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i7))) {
                c0809h = c0809h7;
                p046m0.a.h(i7, c0127p2, i7, c0809h);
            } else {
                c0809h = c0809h7;
            }
            C0103d.V(c0809h8, c0127p2, qVarD4);
            V.q qVarN = G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 46), p086x.e.a(15));
            long j5 = aVar.f5179h;
            V.q qVarA = androidx.compose.foundation.a.a(qVarN, new p009c0.C(p067r2.m.u(new C0518u(j5), new C0518u(aVar.f5180i)), null, 0L, 9187343241974906880L, 0));
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i8 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N5 = c0127p2.n();
            V.q qVarD5 = V.a.d(c0127p2, qVarA);
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p2.i0();
            }
            C0103d.V(c0809h5, c0127p2, hE);
            C0103d.V(c0809h6, c0127p2, interfaceC0124n0N5);
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p2, i8, c0809h);
            }
            C0103d.V(c0809h8, c0127p2, qVarD5);
            C0621f c0621fT = p046m0.d.T();
            long j6 = C0518u.f7295d;
            C0809h c0809h9 = c0809h;
            AbstractC0078n.a(c0621fT, null, androidx.compose.foundation.layout.a.t(nVar, 23), j6, c0127p2, 3504);
            c0127p2.q(true);
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.x(nVar, 12));
            float f7 = 6;
            p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.h(f7), hVar2, c0127p2, 54);
            int i9 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N6 = c0127p2.n();
            V.q qVarD6 = V.a.d(c0127p2, nVar);
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p2.i0();
            }
            C0103d.V(c0809h5, c0127p2, e0VarB3);
            C0103d.V(c0809h6, c0127p2, interfaceC0124n0N6);
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i9))) {
                c0809h2 = c0809h9;
                p046m0.a.h(i9, c0127p2, i9, c0809h2);
            } else {
                c0809h2 = c0809h9;
            }
            C0103d.V(c0809h8, c0127p2, qVarD6);
            AbstractC0078n.a(G2.a.x(), null, androidx.compose.foundation.layout.a.t(nVar, 13), aVar.f5179h, c0127p2, 432);
            C0809h c0809h10 = c0809h2;
            C0810i c0810i5 = c0810i;
            G.M.b("Personal playlists live only on this device.", null, aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p2, 6, 0, 65530);
            c0127p2.q(true);
            c0127p2.q(true);
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f6));
            G.M.b("Playlist name", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.L(10.5d), null, null, null, p3.l.L(1.2d), 0L, null, null, 16777085), c0127p2, 6, 0, 65530);
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.j(nVar, f7));
            float f8 = 18;
            p086x.d dVarA = p086x.e.a(f8);
            V.q qVarB = androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.h(nVar, 1.0f), dVarA), C0518u.c(aVar.f5172a ? 0.07f : 0.72f, j6), AbstractC0514p.f7286a);
            float f9 = 1;
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) this.f4089i;
            if (N2.o.G0((String) interfaceC0102c0.getValue())) {
                j4 = j5;
                jC = aVar.f5178g;
            } else {
                j4 = j5;
                jC = C0518u.c(0.45f, j4);
            }
            V.q qVarO = androidx.compose.foundation.layout.a.o(p013d1.S.d(qVarB, f9, jC, dVarA), f6, 14);
            p069s0.H hE2 = AbstractC0790n.e(V.b.f3661d, false);
            int i10 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N7 = c0127p2.n();
            V.q qVarD7 = V.a.d(c0127p2, qVarO);
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0810i2 = c0810i5;
                c0127p2.m(c0810i2);
            } else {
                c0810i2 = c0810i5;
                c0127p2.i0();
            }
            C0103d.V(c0809h5, c0127p2, hE2);
            C0103d.V(c0809h6, c0127p2, interfaceC0124n0N7);
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i10))) {
                c0809h3 = c0809h10;
                p046m0.a.h(i10, c0127p2, i10, c0809h3);
            } else {
                c0809h3 = c0809h10;
            }
            C0103d.V(c0809h8, c0127p2, qVarD7);
            c0127p2.V(1752941572);
            if (((String) interfaceC0102c0.getValue()).length() == 0) {
                c0809h4 = c0809h8;
                c0810i3 = c0810i2;
                G.M.b("e.g. Rainy window, slow coffee", null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5203j, 0L, p3.l.M(16), null, null, null, 0L, 0L, null, null, 16777213), c0127p2, 6, 0, 65530);
                c0127p = c0127p2;
            } else {
                c0809h4 = c0809h8;
                c0810i3 = c0810i2;
                c0127p = c0127p2;
            }
            c0127p.q(false);
            String str = (String) interfaceC0102c0.getValue();
            D0.J j7 = new D0.J(aVar.f5173b, p3.l.M(16), I0.y.f1773i, null, bVar.f5195b, 0L, 0, 0L, 16777176);
            p009c0.S s4 = new p009c0.S(j4);
            C0912a0 c0912a0 = new C0912a0(7, 119);
            c0127p.V(1752963503);
            boolean zG = c0127p.g(interfaceC0102c0) | c0127p.i(s3);
            Object objL2 = c0127p.L();
            if (zG || objL2 == w3) {
                objL2 = new R2.c(s3, interfaceC0102c0, 6);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            p090y.Z z3 = new p090y.Z((D2.c) objL2, null, 62);
            V.q qVarA2 = androidx.compose.ui.focus.a.a(androidx.compose.foundation.layout.a.h(nVar, 1.0f), (p001a0.p) this.f4086f);
            c0127p.V(1752950265);
            boolean zG2 = c0127p.g(interfaceC0102c0);
            Object objL3 = c0127p.L();
            if (zG2 || objL3 == w3) {
                objL3 = new C0262l(interfaceC0102c0, 3);
                c0127p.f0(objL3);
            }
            c0127p.q(false);
            C0127p c0127p3 = c0127p;
            AbstractC0931k.a(str, (D2.c) objL3, qVarA2, false, false, j7, c0912a0, z3, true, 0, 0, null, null, null, s4, null, c0127p3, 102236160, 0, 48664);
            c0127p3.q(true);
            AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, 7));
            G.M.b(N2.o.b1((String) interfaceC0102c0.getValue()).toString().length() + "/42 · " + (N2.o.b1((String) interfaceC0102c0.getValue()).toString().length() == 0 ? "A name is required." : "Ready when you are."), null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p3, 0, 0, 65530);
            V.q qVarE = B.j.e(nVar, f8, c0127p3, nVar, 1.0f);
            p072t.e0 e0VarB4 = p072t.d0.b(new C0782f((float) 8, new C0042a(9, V.b.f3675r)), hVar, c0127p3, 6);
            int i11 = c0127p3.f2059P;
            InterfaceC0124n0 interfaceC0124n0N8 = c0127p3.n();
            V.q qVarD8 = V.a.d(c0127p3, qVarE);
            c0127p3.Z();
            if (c0127p3.f2058O) {
                c0127p3.m(c0810i3);
            } else {
                c0127p3.i0();
            }
            C0103d.V(c0809h5, c0127p3, e0VarB4);
            C0103d.V(c0809h6, c0127p3, interfaceC0124n0N8);
            if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i11))) {
                p046m0.a.h(i11, c0127p3, i11, c0809h3);
            }
            C0103d.V(c0809h4, c0127p3, qVarD8);
            c0127p3.V(1752984741);
            boolean zI2 = c0127p3.i(s3);
            Object objL4 = c0127p3.L();
            if (zI2 || objL4 == w3) {
                objL4 = new C0219c1(s3, 21);
                c0127p3.f0(objL4);
            }
            c0127p3.q(false);
            C0.j("Cancel", (D2.a) objL4, null, null, null, false, false, false, false, true, c0127p3, 805306374, 508);
            c0127p3.V(1752988015);
            boolean zG3 = c0127p3.g(interfaceC0102c0) | c0127p3.i(s3);
            Object objL5 = c0127p3.L();
            if (zG3 || objL5 == w3) {
                objL5 = new B(s3, interfaceC0102c0, 2);
                c0127p3.f0(objL5);
            }
            c0127p3.q(false);
            C0.j("Create playlist", (D2.a) objL5, null, p3.l.D(), null, true, false, !N2.o.G0((String) interfaceC0102c0.getValue()), false, true, c0127p3, 805502982, 340);
            c0127p3.q(true);
            c0127p3.q(true);
        }
        return p064q2.y.f10150a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        C0810i c0810i;
        C0809h c0809h;
        C0127p c0127p = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p.C()) {
            c0127p.Q();
        } else {
            V.n nVar = V.n.f3688a;
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i4 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, nVar);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i2 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i2);
            } else {
                c0127p.i0();
            }
            C0809h c0809h2 = C0811j.f11351f;
            C0103d.V(c0809h2, c0127p, c0798wA);
            C0809h c0809h3 = C0811j.f11350e;
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N);
            C0809h c0809h4 = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                p046m0.a.h(i4, c0127p, i4, c0809h4);
            }
            C0809h c0809h5 = C0811j.f11349d;
            C0103d.V(c0809h5, c0127p, qVarD);
            V.h hVar = V.b.f3671n;
            C0780d c0780d = AbstractC0785i.f10864f;
            V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
            p072t.e0 e0VarB = p072t.d0.b(c0780d, hVar, c0127p, 54);
            int i5 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            V.q qVarD2 = V.a.d(c0127p, qVarH);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i2);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, e0VarB);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i5))) {
                p046m0.a.h(i5, c0127p, i5, c0809h4);
            }
            C0103d.V(c0809h5, c0127p, qVarD2);
            C0.i("Favourite artists", null, null, c0127p, 6, 6);
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) this.f4089i;
            String str = ((List) interfaceC0102c0.getValue()).size() + "/8";
            W1.b bVar = (W1.b) this.f4087g;
            D0.J jB = D0.J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, 0L, 0L, null, null, 16777213);
            W1.a aVar = (W1.a) this.f4088h;
            G.M.b(str, null, aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p, 0, 0, 65530);
            c0127p.q(true);
            float f4 = 10;
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f4));
            p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(8), hVar, c0127p, 54);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            V.q qVarD3 = V.a.d(c0127p, nVar);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0810i = c0810i2;
                c0127p.m(c0810i);
            } else {
                c0810i = c0810i2;
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, e0VarB2);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                c0809h = c0809h4;
                p046m0.a.h(i6, c0127p, i6, c0809h);
            } else {
                c0809h = c0809h4;
            }
            C0103d.V(r46, c0127p, qVarD3);
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
            V.q qVarD4 = V.a.d(c0127p, qVarG);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h2, c0127p, hE);
            C0103d.V(c0809h3, c0127p, interfaceC0124n0N4);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(c0809h5, c0127p, qVarD4);
            InterfaceC0102c0 interfaceC0102c1 = (InterfaceC0102c0) this.f4086f;
            String str2 = (String) interfaceC0102c1.getValue();
            c0127p.V(1167117399);
            boolean zG = c0127p.g(interfaceC0102c1);
            Object objL = c0127p.L();
            J.W w3 = C0119l.f2024a;
            if (zG || objL == w3) {
                objL = new C0262l(interfaceC0102c1, 8);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            p3.l.m("Add an artist", str2, (D2.c) objL, "Type a name and tap Add", null, false, 30, null, null, c0127p, 1575942, 432);
            c0127p.q(true);
            C0621f c0621fD = p3.l.D();
            boolean z3 = !N2.o.G0((String) interfaceC0102c1.getValue()) && ((List) interfaceC0102c0.getValue()).size() < 8;
            c0127p.V(-2071046634);
            boolean zG2 = c0127p.g(interfaceC0102c1) | c0127p.g(interfaceC0102c0);
            InterfaceC0102c0 interfaceC0102c2 = (InterfaceC0102c0) this.f4085e;
            boolean zG3 = zG2 | c0127p.g(interfaceC0102c2);
            Object objL2 = c0127p.L();
            if (zG3 || objL2 == w3) {
                objL2 = new P0(interfaceC0102c1, interfaceC0102c0, interfaceC0102c2, 4);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            C0.j("Add", (D2.a) objL2, null, c0621fD, null, false, false, z3, false, true, c0127p, 805306374, 372);
            c0127p.q(true);
            c0127p.V(-968896999);
            if (!((List) interfaceC0102c0.getValue()).isEmpty()) {
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f4));
                float f5 = 7;
                p072t.I.a(null, AbstractC0785i.h(f5), AbstractC0785i.h(f5), 0, 0, null, R.f.b(-794490285, new C0272n(interfaceC0102c0, aVar, bVar), c0127p), c0127p, 1573296, 57);
            }
            c0127p.q(false);
            c0127p.q(true);
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:289:0x06cb */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:293:0x0bc8 */
    /* JADX WARN: Code duplicated, block: B:118:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:119:0x0500  */
    /* JADX WARN: Code duplicated, block: B:124:0x051b  */
    /* JADX WARN: Code duplicated, block: B:127:0x053d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0541  */
    /* JADX WARN: Code duplicated, block: B:133:0x055c  */
    /* JADX WARN: Code duplicated, block: B:136:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:139:0x0645  */
    /* JADX WARN: Code duplicated, block: B:140:0x0649  */
    /* JADX WARN: Code duplicated, block: B:145:0x0664  */
    /* JADX WARN: Code duplicated, block: B:149:0x067c  */
    /* JADX WARN: Code duplicated, block: B:154:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:287:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:37:0x0125  */
    /* JADX WARN: Code duplicated, block: B:38:0x0129  */
    /* JADX WARN: Code duplicated, block: B:43:0x014a  */
    /* JADX WARN: Code duplicated, block: B:46:0x018a  */
    /* JADX WARN: Code duplicated, block: B:48:0x018f  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:56:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:91:0x0408  */
    /* JADX WARN: Code duplicated, block: B:94:0x0426  */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        boolean z3;
        C0809h c0809h;
        C0621f c0621f;
        int i4;
        boolean z4;
        Object obj4;
        p064q2.y yVar;
        int i5;
        int i6;
        Object objF;
        Object obj5;
        int i7;
        String str;
        S2 s3;
        boolean zI;
        Object objL;
        boolean z5;
        boolean z6;
        Object obj6;
        S2 s4;
        boolean zI2;
        Object obj7;
        Iterator it;
        long jC;
        long jC2;
        long jC3;
        S2 s5;
        boolean zI3;
        boolean z7;
        Object obj8;
        int i8;
        C0810i c0810i;
        C0809h c0809h2;
        I0.y yVar2;
        long j4;
        V.n nVar = V.n.f3688a;
        p064q2.y yVar3 = p064q2.y.f10150a;
        Object obj9 = this.f4087g;
        Object obj10 = this.f4088h;
        Object obj11 = this.f4089i;
        J.W w3 = C0119l.f2024a;
        Object obj12 = this.f4086f;
        Object obj13 = this.f4085e;
        switch (this.f4084d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((17 & iIntValue) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    V.q qVarH = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3671n, c0127p, 54);
                    int i9 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    V.q qVarD = V.a.d(c0127p, qVarH);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i2 = C0811j.f11347b;
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i2);
                    } else {
                        c0127p.i0();
                    }
                    C0809h c0809h3 = C0811j.f11351f;
                    C0103d.V(c0809h3, c0127p, e0VarB);
                    C0809h c0809h4 = C0811j.f11350e;
                    C0103d.V(c0809h4, c0127p, interfaceC0124n0N);
                    C0809h c0809h5 = C0811j.f11352g;
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                        p046m0.a.h(i9, c0127p, i9, c0809h5);
                    }
                    C0809h c0809h6 = C0811j.f11349d;
                    C0103d.V(c0809h6, c0127p, qVarD);
                    UserPlaylist userPlaylist = (UserPlaylist) obj12;
                    W1.a aVar = (W1.a) obj10;
                    G.M.b(B.j.k("Delete “", userPlaylist.getName(), "”? This can't be undone."), p072t.g0.f10851b.g(1.0f, true), aVar.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((W1.b) obj9).f5204k, c0127p, 0, 0, 65528);
                    p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3670m, c0127p, 0);
                    int i10 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
                    V.q qVarD2 = V.a.d(c0127p, nVar);
                    c0127p.Z();
                    if (c0127p.f2058O) {
                        c0127p.m(c0810i2);
                    } else {
                        c0127p.i0();
                    }
                    C0103d.V(c0809h3, c0127p, e0VarB2);
                    C0103d.V(c0809h4, c0127p, interfaceC0124n0N2);
                    if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i10))) {
                        p046m0.a.h(i10, c0127p, i10, c0809h5);
                    }
                    C0103d.V(c0809h6, c0127p, qVarD2);
                    c0127p.V(-1949699064);
                    S2 s6 = (S2) obj13;
                    boolean zI4 = c0127p.i(s6) | c0127p.i(userPlaylist);
                    Object objL2 = c0127p.L();
                    Object obj14 = objL2;
                    if (zI4 || objL2 == w3) {
                        r rVar = new r(s6, userPlaylist, 2);
                        c0127p.f0(rVar);
                        obj14 = rVar;
                    }
                    c0127p.q(false);
                    C0.t("Yes, delete", (D2.a) obj14, null, null, new C0518u(aVar.f5179h), false, c0127p, 6, 44);
                    c0127p.V(-1949695603);
                    InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) obj11;
                    boolean zG = c0127p.g(interfaceC0102c0);
                    Object objL3 = c0127p.L();
                    Object obj15 = objL3;
                    if (zG || objL3 == w3) {
                        C0267m c0267m = new C0267m(interfaceC0102c0, 2);
                        c0127p.f0(c0267m);
                        obj15 = c0267m;
                    }
                    c0127p.q(false);
                    C0.t("Keep", (D2.a) obj15, null, null, new C0518u(aVar.f5174c), false, c0127p, 6, 44);
                    c0127p.q(true);
                    c0127p.q(true);
                }
                return yVar3;
            case 1:
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((17 & iIntValue2) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p2, 0);
                    int i11 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N3 = c0127p2.n();
                    V.q qVarD3 = V.a.d(c0127p2, nVar);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i3 = C0811j.f11347b;
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i3);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, c0798wA);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N3);
                    C0809h c0809h7 = C0811j.f11352g;
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i11))) {
                        p046m0.a.h(i11, c0127p2, i11, c0809h7);
                    }
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD3);
                    c0127p2.V(1439560115);
                    int i12 = 0;
                    for (Object obj16 : (List) obj9) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            p067r2.m.x();
                            throw null;
                        }
                        Track track = (Track) obj16;
                        boolean z8 = !C0.w(c0127p2);
                        UserPlaylist userPlaylist2 = (UserPlaylist) obj12;
                        String id = userPlaylist2.getId();
                        c0127p2.V(-1949671676);
                        S2 s7 = (S2) obj13;
                        boolean zI5 = c0127p2.i(s7) | c0127p2.i(userPlaylist2) | c0127p2.i(track);
                        Object objL4 = c0127p2.L();
                        if (zI5 || objL4 == w3) {
                            z3 = false;
                            objL4 = new P0(s7, userPlaylist2, track, false ? 1 : 0);
                            c0127p2.f0(objL4);
                        } else {
                            z3 = false;
                        }
                        c0127p2.q(z3);
                        C0.u(track, i12, (j4) obj10, s7, (List) obj11, null, false, z8, null, id, (D2.a) objL4, c0127p2, Track.$stable | 1577472, 0, 288);
                        i12 = i13;
                    }
                    c0127p2.q(false);
                    c0127p2.q(true);
                }
                return yVar3;
            case 2:
                C0127p c0127p3 = (C0127p) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue3 & 17) == 16 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    p072t.e0 e0VarB3 = p072t.d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p3, 48);
                    int i14 = c0127p3.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N4 = c0127p3.n();
                    V.q qVarD4 = V.a.d(c0127p3, nVar);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i4 = C0811j.f11347b;
                    c0127p3.Z();
                    if (c0127p3.f2058O) {
                        c0127p3.m(c0810i4);
                    } else {
                        c0127p3.i0();
                    }
                    C0809h c0809h8 = C0811j.f11351f;
                    C0103d.V(c0809h8, c0127p3, e0VarB3);
                    C0809h c0809h9 = C0811j.f11350e;
                    C0103d.V(c0809h9, c0127p3, interfaceC0124n0N4);
                    C0809h c0809h10 = C0811j.f11352g;
                    if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i14))) {
                        p046m0.a.h(i14, c0127p3, i14, c0809h10);
                    }
                    C0809h c0809h11 = C0811j.f11349d;
                    C0103d.V(c0809h11, c0127p3, qVarD4);
                    Track track2 = (Track) obj12;
                    W1.a aVar2 = (W1.a) obj10;
                    if (track2 != null) {
                        c0127p3.V(1760987703);
                        p046m0.d.r(track2, androidx.compose.foundation.layout.a.t(nVar, 52), 13, c0127p3, Track.$stable | 432);
                        c0127p3.q(false);
                        c0809h = c0809h8;
                        obj9 = obj9;
                        i4 = 0;
                    } else {
                        c0127p3.V(1761112323);
                        V.q qVarB = androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.t(nVar, 52), p086x.e.a(13)), aVar2.f5181j, AbstractC0514p.f7286a);
                        p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
                        int i15 = c0127p3.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N5 = c0127p3.n();
                        V.q qVarD5 = V.a.d(c0127p3, qVarB);
                        c0127p3.Z();
                        if (c0127p3.f2058O) {
                            c0127p3.m(c0810i4);
                        } else {
                            c0127p3.i0();
                        }
                        c0809h = c0809h8;
                        C0103d.V(c0809h, c0127p3, hE);
                        C0103d.V(c0809h9, c0127p3, interfaceC0124n0N5);
                        if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i15))) {
                            p046m0.a.h(i15, c0127p3, i15, c0809h10);
                        }
                        C0103d.V(c0809h11, c0127p3, qVarD5);
                        C0621f c0621f2 = G2.a.f1411f;
                        if (c0621f2 != null) {
                            c0621f = c0621f2;
                        } else {
                            C0620e c0620e = new C0620e("Rounded.MusicNote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i16 = p031i0.G.f8411a;
                            p009c0.S s8 = new p009c0.S(C0518u.f7293b);
                            E2.z zVar = new E2.z(3, false);
                            zVar.m(12.0f, 5.0f);
                            zVar.r(8.55f);
                            zVar.h(-0.94f, -0.54f, -2.1f, -0.75f, -3.33f, -0.32f);
                            zVar.h(-1.34f, 0.48f, -2.37f, 1.67f, -2.61f, 3.07f);
                            zVar.h(-0.46f, 2.74f, 1.86f, 5.08f, 4.59f, 4.65f);
                            zVar.h(1.96f, -0.31f, 3.35f, -2.11f, 3.35f, -4.1f);
                            zVar.q(7.0f);
                            zVar.j(2.0f);
                            zVar.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                            zVar.o(-0.9f, -2.0f, -2.0f, -2.0f);
                            zVar.j(-2.0f);
                            zVar.h(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                            zVar.f();
                            C0620e.a(c0620e, zVar.f883d, s8);
                            C0621f c0621fB = c0620e.b();
                            G2.a.f1411f = c0621fB;
                            c0621f = c0621fB;
                        }
                        AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, 22), aVar2.f5179h, c0127p3, 432);
                        c0127p3.q(true);
                        i4 = 0;
                        c0127p3.q(false);
                    }
                    AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.x(nVar, 12));
                    V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
                    C0798w c0798wA2 = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p3, i4);
                    int i17 = c0127p3.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N6 = c0127p3.n();
                    V.q qVarD6 = V.a.d(c0127p3, qVarG);
                    c0127p3.Z();
                    if (c0127p3.f2058O) {
                        c0127p3.m(c0810i4);
                    } else {
                        c0127p3.i0();
                    }
                    C0103d.V(c0809h, c0127p3, c0798wA2);
                    C0103d.V(c0809h9, c0127p3, interfaceC0124n0N6);
                    if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i17))) {
                        p046m0.a.h(i17, c0127p3, i17, c0809h10);
                    }
                    C0103d.V(c0809h11, c0127p3, qVarD6);
                    final DownloadRecord downloadRecord = (DownloadRecord) obj11;
                    W1.b bVar = (W1.b) obj9;
                    G.M.b(downloadRecord.getTitle(), null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, D0.J.b(bVar.f5203j, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211), c0127p3, 0, 3120, 55290);
                    G.M.b(downloadRecord.getArtist(), null, aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bVar.f5204k, c0127p3, 0, 3120, 55290);
                    AbstractC0778b.b(c0127p3, androidx.compose.foundation.layout.a.j(nVar, 4));
                    String quality = downloadRecord.getQuality();
                    if (quality == null) {
                        quality = "High quality";
                    }
                    G.M.b(quality + " · " + ModelsKt.formatBytes(downloadRecord.getSizeBytes()), null, aVar2.f5182k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(bVar.f5198e, 0L, p3.l.L(9.5d), null, null, null, p3.l.L(0.5d), 0L, null, null, 16777085), c0127p3, 0, 3072, 57338);
                    c0127p3.q(true);
                    C0621f c0621fN0 = p000a.a.n0();
                    float f4 = (float) 36;
                    float f5 = (float) 18;
                    boolean z9 = track2 != null;
                    c0127p3.V(195391698);
                    final S2 s9 = (S2) obj13;
                    boolean zI6 = c0127p3.i(s9) | c0127p3.g(downloadRecord);
                    Object objL5 = c0127p3.L();
                    if (zI6 || objL5 == w3) {
                        z4 = false;
                        final boolean z10 = false ? 1 : 0;
                        D2.a aVar3 = new D2.a() { // from class: V1.v1
                            @Override // D2.a
                            public final Object a() {
                                switch (z10) {
                                    case 0:
                                        DownloadRecord downloadRecord2 = downloadRecord;
                                        s9.K(downloadRecord2.getTrackId(), p016e1.f.l(downloadRecord2.getTrackId()));
                                        break;
                                    default:
                                        s9.d0(downloadRecord.getTrackId());
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p3.f0(aVar3);
                        obj4 = aVar3;
                    } else {
                        z4 = false;
                        obj4 = objL5;
                    }
                    c0127p3.q(z4);
                    C0.k(c0621fN0, (D2.a) obj4, null, "Play offline", false, z9, f4, f5, new C0518u(aVar2.f5179h), false, c0127p3, 14158848, 532);
                    C0621f c0621fA = p3.d.A();
                    float f6 = 17;
                    c0127p3.V(195399071);
                    boolean zI7 = c0127p3.i(s9) | c0127p3.g(downloadRecord);
                    Object objL6 = c0127p3.L();
                    Object obj17 = objL6;
                    if (zI7 || objL6 == w3) {
                        final int i18 = 1;
                        D2.a aVar4 = new D2.a() { // from class: V1.v1
                            @Override // D2.a
                            public final Object a() {
                                switch (i18) {
                                    case 0:
                                        DownloadRecord downloadRecord2 = downloadRecord;
                                        s9.K(downloadRecord2.getTrackId(), p016e1.f.l(downloadRecord2.getTrackId()));
                                        break;
                                    default:
                                        s9.d0(downloadRecord.getTrackId());
                                        break;
                                }
                                return p064q2.y.f10150a;
                            }
                        };
                        c0127p3.f0(aVar4);
                        obj17 = aVar4;
                    }
                    c0127p3.q(false);
                    C0.k(c0621fA, (D2.a) obj17, null, "Remove download", false, false, f4, f6, new C0518u(aVar2.f5175d), false, c0127p3, 819465216, 52);
                    c0127p3.q(true);
                }
                return yVar3;
            case 3:
                C0127p c0127p4 = (C0127p) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                E2.l.e("$this$GlassPanel", (p072t.r) obj);
                if ((iIntValue4 & 17) == 16 && c0127p4.C()) {
                    c0127p4.Q();
                    return yVar3;
                }
                C0779c c0779c = AbstractC0785i.f10861c;
                V.g gVar = V.b.f3673p;
                C0798w c0798wA3 = AbstractC0796u.a(c0779c, gVar, c0127p4, 0);
                int i19 = c0127p4.f2059P;
                InterfaceC0124n0 interfaceC0124n0N7 = c0127p4.n();
                V.q qVarD7 = V.a.d(c0127p4, nVar);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i5 = C0811j.f11347b;
                c0127p4.Z();
                if (c0127p4.f2058O) {
                    c0127p4.m(c0810i5);
                } else {
                    c0127p4.i0();
                }
                C0809h c0809h12 = C0811j.f11351f;
                C0103d.V(c0809h12, c0127p4, c0798wA3);
                C0809h c0809h13 = C0811j.f11350e;
                C0103d.V(c0809h13, c0127p4, interfaceC0124n0N7);
                C0809h c0809h14 = C0811j.f11352g;
                if (!c0127p4.f2058O) {
                    yVar = yVar3;
                    if (!E2.l.a(c0127p4.L(), Integer.valueOf(i19))) {
                    }
                    C0809h c0809h15 = C0811j.f11349d;
                    C0103d.V(c0809h15, c0127p4, qVarD7);
                    V.q qVarH2 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                    p072t.e0 e0VarB4 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3670m, c0127p4, 54);
                    i5 = c0127p4.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N8 = c0127p4.n();
                    V.q qVarD8 = V.a.d(c0127p4, qVarH2);
                    c0127p4.Z();
                    if (c0127p4.f2058O) {
                        c0127p4.m(c0810i5);
                    } else {
                        c0127p4.i0();
                    }
                    C0103d.V(c0809h12, c0127p4, e0VarB4);
                    C0103d.V(c0809h13, c0127p4, interfaceC0124n0N8);
                    if (c0127p4.f2058O || !E2.l.a(c0127p4.L(), Integer.valueOf(i5))) {
                        p046m0.a.h(i5, c0127p4, i5, c0809h14);
                    }
                    C0103d.V(c0809h15, c0127p4, qVarD8);
                    V.q qVarG2 = p072t.g0.f10851b.g(1.0f, true);
                    C0798w c0798wA4 = AbstractC0796u.a(c0779c, gVar, c0127p4, 0);
                    i6 = c0127p4.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N9 = c0127p4.n();
                    V.q qVarD9 = V.a.d(c0127p4, qVarG2);
                    c0127p4.Z();
                    if (c0127p4.f2058O) {
                        c0127p4.m(c0810i5);
                    } else {
                        c0127p4.i0();
                    }
                    C0103d.V(c0809h12, c0127p4, c0798wA4);
                    C0103d.V(c0809h13, c0127p4, interfaceC0124n0N9);
                    if (c0127p4.f2058O || !E2.l.a(c0127p4.L(), Integer.valueOf(i6))) {
                        p046m0.a.h(i6, c0127p4, i6, c0809h14);
                    }
                    C0103d.V(c0809h15, c0127p4, qVarD9);
                    C0.i("Lyric styles", null, null, c0127p4, 6, 6);
                    AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar, 3));
                    W1.a aVar5 = (W1.a) obj10;
                    G.M.b("How should the words move?", null, aVar5.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(((W1.b) obj9).f5201h, 0L, p3.l.M(22), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 6, 0, 65530);
                    objF = B.j.f(c0127p4, true, 1540424229);
                    obj5 = objF;
                    if (objF == w3) {
                        C0267m c0267m2 = new C0267m((InterfaceC0102c0) obj11, 9);
                        c0127p4.f0(c0267m2);
                        obj5 = c0267m2;
                    }
                    c0127p4.q(false);
                    C0.t("Done", (D2.a) obj5, null, null, new C0518u(aVar5.f5174c), false, c0127p4, 54, 44);
                    c0127p4.q(true);
                    AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar, 10));
                    V.q qVarR = AbstractC0551d.r(androidx.compose.foundation.layout.a.k(Float.NaN, 310), AbstractC0551d.o(c0127p4));
                    C0798w c0798wA5 = AbstractC0796u.a(AbstractC0785i.h(8), gVar, c0127p4, 6);
                    i7 = c0127p4.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N10 = c0127p4.n();
                    V.q qVarD10 = V.a.d(c0127p4, qVarR);
                    c0127p4.Z();
                    if (c0127p4.f2058O) {
                        c0127p4.m(c0810i5);
                    } else {
                        c0127p4.i0();
                    }
                    C0103d.V(c0809h12, c0127p4, c0798wA5);
                    C0103d.V(c0809h13, c0127p4, interfaceC0124n0N10);
                    if (c0127p4.f2058O || !E2.l.a(c0127p4.L(), Integer.valueOf(i7))) {
                        p046m0.a.h(i7, c0127p4, i7, c0809h14);
                    }
                    C0103d.V(c0809h15, c0127p4, qVarD10);
                    c0127p4.V(1540437452);
                    for (p064q2.i iVar : g4.f4618a) {
                        p064q2.o oVar = (p064q2.o) iVar.f10128d;
                        String str2 = (String) iVar.f10129e;
                        str = (String) oVar.f10138d;
                        String str3 = (String) oVar.f10139e;
                        String str4 = (String) oVar.f10140f;
                        boolean zA = E2.l.a((String) obj12, str);
                        c0127p4.V(1562238558);
                        s3 = (S2) obj13;
                        zI = c0127p4.i(s3) | c0127p4.g(str);
                        objL = c0127p4.L();
                        if (!zI || objL == w3) {
                            z5 = false;
                            objL = new P1(s3, str, 0);
                            c0127p4.f0(objL);
                        } else {
                            z5 = false;
                        }
                        c0127p4.q(z5);
                        g4.a(str, str3, str4, str2, zA, (D2.a) objL, c0127p4, 0);
                    }
                    c0127p4.q(false);
                    c0127p4.q(true);
                    c0127p4.q(true);
                    return yVar;
                }
                yVar = yVar3;
                p046m0.a.h(i19, c0127p4, i19, c0809h14);
                C0809h c0809h16 = C0811j.f11349d;
                C0103d.V(c0809h16, c0127p4, qVarD7);
                V.q qVarH3 = androidx.compose.foundation.layout.a.h(nVar, 1.0f);
                p072t.e0 e0VarB5 = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3670m, c0127p4, 54);
                i5 = c0127p4.f2059P;
                InterfaceC0124n0 interfaceC0124n0N11 = c0127p4.n();
                V.q qVarD11 = V.a.d(c0127p4, qVarH3);
                c0127p4.Z();
                if (c0127p4.f2058O) {
                    c0127p4.m(c0810i5);
                } else {
                    c0127p4.i0();
                }
                C0103d.V(c0809h12, c0127p4, e0VarB5);
                C0103d.V(c0809h13, c0127p4, interfaceC0124n0N11);
                if (c0127p4.f2058O) {
                    p046m0.a.h(i5, c0127p4, i5, c0809h14);
                } else {
                    p046m0.a.h(i5, c0127p4, i5, c0809h14);
                }
                C0103d.V(c0809h16, c0127p4, qVarD11);
                V.q qVarG3 = p072t.g0.f10851b.g(1.0f, true);
                C0798w c0798wA6 = AbstractC0796u.a(c0779c, gVar, c0127p4, 0);
                i6 = c0127p4.f2059P;
                InterfaceC0124n0 interfaceC0124n0N12 = c0127p4.n();
                V.q qVarD12 = V.a.d(c0127p4, qVarG3);
                c0127p4.Z();
                if (c0127p4.f2058O) {
                    c0127p4.m(c0810i5);
                } else {
                    c0127p4.i0();
                }
                C0103d.V(c0809h12, c0127p4, c0798wA6);
                C0103d.V(c0809h13, c0127p4, interfaceC0124n0N12);
                if (c0127p4.f2058O) {
                    p046m0.a.h(i6, c0127p4, i6, c0809h14);
                } else {
                    p046m0.a.h(i6, c0127p4, i6, c0809h14);
                }
                C0103d.V(c0809h16, c0127p4, qVarD12);
                C0.i("Lyric styles", null, null, c0127p4, 6, 6);
                AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar, 3));
                W1.a aVar6 = (W1.a) obj10;
                G.M.b("How should the words move?", null, aVar6.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(((W1.b) obj9).f5201h, 0L, p3.l.M(22), null, null, null, 0L, 0L, null, null, 16777213), c0127p4, 6, 0, 65530);
                objF = B.j.f(c0127p4, true, 1540424229);
                obj5 = objF;
                if (objF == w3) {
                    C0267m c0267m3 = new C0267m((InterfaceC0102c0) obj11, 9);
                    c0127p4.f0(c0267m3);
                    obj5 = c0267m3;
                }
                c0127p4.q(false);
                C0.t("Done", (D2.a) obj5, null, null, new C0518u(aVar6.f5174c), false, c0127p4, 54, 44);
                c0127p4.q(true);
                AbstractC0778b.b(c0127p4, androidx.compose.foundation.layout.a.j(nVar, 10));
                V.q qVarR2 = AbstractC0551d.r(androidx.compose.foundation.layout.a.k(Float.NaN, 310), AbstractC0551d.o(c0127p4));
                C0798w c0798wA7 = AbstractC0796u.a(AbstractC0785i.h(8), gVar, c0127p4, 6);
                i7 = c0127p4.f2059P;
                InterfaceC0124n0 interfaceC0124n0N13 = c0127p4.n();
                V.q qVarD13 = V.a.d(c0127p4, qVarR2);
                c0127p4.Z();
                if (c0127p4.f2058O) {
                    c0127p4.m(c0810i5);
                } else {
                    c0127p4.i0();
                }
                C0103d.V(c0809h12, c0127p4, c0798wA7);
                C0103d.V(c0809h13, c0127p4, interfaceC0124n0N13);
                if (c0127p4.f2058O) {
                    p046m0.a.h(i7, c0127p4, i7, c0809h14);
                } else {
                    p046m0.a.h(i7, c0127p4, i7, c0809h14);
                }
                C0103d.V(c0809h16, c0127p4, qVarD13);
                c0127p4.V(1540437452);
                while (r0.hasNext()) {
                    p064q2.o oVar2 = (p064q2.o) iVar.f10128d;
                    String str5 = (String) iVar.f10129e;
                    str = (String) oVar2.f10138d;
                    String str6 = (String) oVar2.f10139e;
                    String str7 = (String) oVar2.f10140f;
                    boolean zA2 = E2.l.a((String) obj12, str);
                    c0127p4.V(1562238558);
                    s3 = (S2) obj13;
                    zI = c0127p4.i(s3) | c0127p4.g(str);
                    objL = c0127p4.L();
                    if (zI) {
                        z5 = false;
                        objL = new P1(s3, str, 0);
                        c0127p4.f0(objL);
                    } else {
                        z5 = false;
                        objL = new P1(s3, str, 0);
                        c0127p4.f0(objL);
                    }
                    c0127p4.q(z5);
                    g4.a(str, str6, str7, str5, zA2, (D2.a) objL, c0127p4, 0);
                }
                c0127p4.q(false);
                c0127p4.q(true);
                c0127p4.q(true);
                return yVar;
            case 4:
                return d(obj, obj2, obj3);
            case 5:
                C0127p c0127p5 = (C0127p) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue5 & 17) == 16 && c0127p5.C()) {
                    c0127p5.Q();
                } else {
                    c0127p5.V(-2071339961);
                    d.i iVar2 = (d.i) obj12;
                    boolean zI8 = c0127p5.i(iVar2);
                    Object objL7 = c0127p5.L();
                    if (zI8 || objL7 == w3) {
                        z6 = false;
                        H3 h4 = new H3(iVar2, 0);
                        c0127p5.f0(h4);
                        obj6 = h4;
                    } else {
                        z6 = false;
                        obj6 = objL7;
                    }
                    D2.a aVar7 = (D2.a) obj6;
                    c0127p5.q(z6);
                    C0621f c0621fB2 = p046m0.d.f8946c;
                    if (c0621fB2 == null) {
                        C0620e c0620e2 = new C0620e("Rounded.Image", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i20 = p031i0.G.f8411a;
                        p009c0.S s10 = new p009c0.S(C0518u.f7293b);
                        E2.z zVar2 = new E2.z(3, false);
                        zVar2.m(21.0f, 19.0f);
                        zVar2.q(5.0f);
                        zVar2.h(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        zVar2.i(5.0f);
                        zVar2.h(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        zVar2.r(14.0f);
                        zVar2.h(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        zVar2.j(14.0f);
                        zVar2.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        zVar2.f();
                        zVar2.m(8.9f, 13.98f);
                        zVar2.l(2.1f, 2.53f);
                        zVar2.l(3.1f, -3.99f);
                        zVar2.h(0.2f, -0.26f, 0.6f, -0.26f, 0.8f, 0.01f);
                        zVar2.l(3.51f, 4.68f);
                        zVar2.h(0.25f, 0.33f, 0.01f, 0.8f, -0.4f, 0.8f);
                        zVar2.i(6.02f);
                        zVar2.h(-0.42f, 0.0f, -0.65f, -0.48f, -0.39f, -0.81f);
                        zVar2.k(8.12f, 14.0f);
                        zVar2.h(0.19f, -0.26f, 0.57f, -0.27f, 0.78f, -0.02f);
                        zVar2.f();
                        C0620e.a(c0620e2, zVar2.f883d, s10);
                        c0621fB2 = c0620e2.b();
                        p046m0.d.f8946c = c0621fB2;
                    }
                    C0.j("Choose picture", aVar7, null, c0621fB2, null, false, false, false, false, true, c0127p5, 805306374, 500);
                    InterfaceC0102c0 interfaceC0102c1 = (InterfaceC0102c0) obj11;
                    InterfaceC0102c0 interfaceC0102c2 = (InterfaceC0102c0) obj10;
                    if (((String) interfaceC0102c1.getValue()) != null) {
                        c0127p5.V(-2071327531);
                        s4 = (S2) obj13;
                        zI2 = c0127p5.i(s4) | c0127p5.g(interfaceC0102c1) | c0127p5.g(interfaceC0102c2);
                        Object objL8 = c0127p5.L();
                        obj7 = objL8;
                        if (zI2 || objL8 == w3) {
                            C0261k3 c0261k3 = new C0261k3(s4, interfaceC0102c1, interfaceC0102c2, 2);
                            c0127p5.f0(c0261k3);
                            obj7 = c0261k3;
                        }
                        c0127p5.q(false);
                        C0.j("Remove picture", (D2.a) obj7, null, p3.d.A(), null, false, false, false, false, true, c0127p5, 805306374, 500);
                    } else {
                        UserProfile userProfile = (UserProfile) obj9;
                        if ((userProfile != null ? userProfile.getAvatarFile() : null) != null && !((Boolean) interfaceC0102c2.getValue()).booleanValue()) {
                            c0127p5.V(-2071327531);
                            s4 = (S2) obj13;
                            zI2 = c0127p5.i(s4) | c0127p5.g(interfaceC0102c1) | c0127p5.g(interfaceC0102c2);
                            Object objL9 = c0127p5.L();
                            obj7 = objL9;
                            if (zI2) {
                                C0261k3 c0261k4 = new C0261k3(s4, interfaceC0102c1, interfaceC0102c2, 2);
                                c0127p5.f0(c0261k4);
                                obj7 = c0261k4;
                            } else {
                                C0261k3 c0261k5 = new C0261k3(s4, interfaceC0102c1, interfaceC0102c2, 2);
                                c0127p5.f0(c0261k5);
                                obj7 = c0261k5;
                            }
                            c0127p5.q(false);
                            C0.j("Remove picture", (D2.a) obj7, null, p3.d.A(), null, false, false, false, false, true, c0127p5, 805306374, 500);
                        }
                    }
                }
                return yVar3;
            case 6:
                return e(obj, obj2, obj3);
            default:
                C0127p c0127p6 = (C0127p) obj2;
                int iIntValue6 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue6 & 17) == 16 && c0127p6.C()) {
                    c0127p6.Q();
                } else {
                    c0127p6.V(-320480596);
                    Iterator it2 = ((j4) obj12).f4703h.iterator();
                    while (it2.hasNext()) {
                        UserProfile userProfile2 = (UserProfile) it2.next();
                        UserProfile userProfile3 = (UserProfile) obj11;
                        boolean zA3 = E2.l.a(userProfile2.getId(), userProfile3 != null ? userProfile3.getId() : null);
                        p086x.d dVar = p086x.e.f12236a;
                        V.q qVarN = G2.a.n(nVar, dVar);
                        W1.a aVar8 = (W1.a) obj10;
                        if (zA3) {
                            it = it2;
                            jC2 = aVar8.f5181j;
                        } else {
                            it = it2;
                            if (aVar8.f5172a) {
                                jC2 = C0518u.c(0.05f, C0518u.f7295d);
                            } else {
                                jC = C0518u.c(0.55f, C0518u.f7295d);
                            }
                            V.q qVarB2 = androidx.compose.foundation.a.b(qVarN, jC, AbstractC0514p.f7286a);
                            float f7 = 1;
                            if (zA3) {
                                jC3 = C0518u.c(0.55f, aVar8.f5179h);
                            } else {
                                jC3 = aVar8.f5177f;
                            }
                            V.q qVarD14 = p013d1.S.d(qVarB2, f7, jC3, dVar);
                            c0127p6.V(584969432);
                            s5 = (S2) obj13;
                            zI3 = c0127p6.i(s5) | c0127p6.i(userProfile2);
                            Object objL10 = c0127p6.L();
                            if (!zI3 || objL10 == w3) {
                                z7 = false;
                                K3 k4 = new K3(s5, userProfile2, false ? 1 : 0);
                                c0127p6.f0(k4);
                                obj8 = k4;
                            } else {
                                z7 = false;
                                obj8 = objL10;
                            }
                            c0127p6.q(z7);
                            float f8 = 5;
                            V.q qVarQ = androidx.compose.foundation.layout.a.q(androidx.compose.foundation.a.f(qVarD14, false, null, null, (D2.a) obj8, 7), 6, f8, 12, f8);
                            p072t.e0 e0VarB6 = p072t.d0.b(AbstractC0785i.h(7), V.b.f3671n, c0127p6, 54);
                            i8 = c0127p6.f2059P;
                            InterfaceC0124n0 interfaceC0124n0N14 = c0127p6.n();
                            V.q qVarD15 = V.a.d(c0127p6, qVarQ);
                            InterfaceC0812k.f11355c.getClass();
                            c0810i = C0811j.f11347b;
                            c0127p6.Z();
                            Object obj18 = obj10;
                            if (c0127p6.f2058O) {
                                c0127p6.m(c0810i);
                            } else {
                                c0127p6.i0();
                            }
                            C0103d.V(C0811j.f11351f, c0127p6, e0VarB6);
                            C0103d.V(C0811j.f11350e, c0127p6, interfaceC0124n0N14);
                            c0809h2 = C0811j.f11352g;
                            if (c0127p6.f2058O || !E2.l.a(c0127p6.L(), Integer.valueOf(i8))) {
                                p046m0.a.h(i8, c0127p6, i8, c0809h2);
                            }
                            C0103d.V(C0811j.f11349d, c0127p6, qVarD15);
                            p3.d.j(userProfile2, s5, 24, null, false, p3.l.M(8), c0127p6, UserProfile.$stable | 197056, 24);
                            String strY = B.j.y("@", userProfile2.getUsername());
                            D0.J j5 = ((W1.b) obj9).f5204k;
                            long jL = p3.l.L(12.5d);
                            if (zA3) {
                                yVar2 = I0.y.f1774j;
                            } else {
                                yVar2 = I0.y.f1772h;
                            }
                            D0.J jB = D0.J.b(j5, 0L, jL, yVar2, null, null, 0L, 0L, null, null, 16777209);
                            if (zA3) {
                                j4 = aVar8.f5179h;
                            } else {
                                j4 = aVar8.f5174c;
                            }
                            G.M.b(strY, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB, c0127p6, 0, 3072, 57338);
                            c0127p6.V(-2014982214);
                            if (zA3) {
                                AbstractC0078n.a(android.support.v4.media.session.b.M(), null, androidx.compose.foundation.layout.a.t(nVar, 13), aVar8.f5179h, c0127p6, 432);
                            }
                            c0127p6.q(false);
                            c0127p6.q(true);
                            it2 = it;
                            obj11 = obj11;
                            obj10 = obj18;
                        }
                        jC = jC2;
                        V.q qVarB3 = androidx.compose.foundation.a.b(qVarN, jC, AbstractC0514p.f7286a);
                        float f9 = 1;
                        if (zA3) {
                            jC3 = C0518u.c(0.55f, aVar8.f5179h);
                        } else {
                            jC3 = aVar8.f5177f;
                        }
                        V.q qVarD16 = p013d1.S.d(qVarB3, f9, jC3, dVar);
                        c0127p6.V(584969432);
                        s5 = (S2) obj13;
                        zI3 = c0127p6.i(s5) | c0127p6.i(userProfile2);
                        Object objL11 = c0127p6.L();
                        if (zI3) {
                            z7 = false;
                            K3 k5 = new K3(s5, userProfile2, false ? 1 : 0);
                            c0127p6.f0(k5);
                            obj8 = k5;
                        } else {
                            z7 = false;
                            K3 k6 = new K3(s5, userProfile2, false ? 1 : 0);
                            c0127p6.f0(k6);
                            obj8 = k6;
                        }
                        c0127p6.q(z7);
                        float f10 = 5;
                        V.q qVarQ2 = androidx.compose.foundation.layout.a.q(androidx.compose.foundation.a.f(qVarD16, false, null, null, (D2.a) obj8, 7), 6, f10, 12, f10);
                        p072t.e0 e0VarB7 = p072t.d0.b(AbstractC0785i.h(7), V.b.f3671n, c0127p6, 54);
                        i8 = c0127p6.f2059P;
                        InterfaceC0124n0 interfaceC0124n0N15 = c0127p6.n();
                        V.q qVarD17 = V.a.d(c0127p6, qVarQ2);
                        InterfaceC0812k.f11355c.getClass();
                        c0810i = C0811j.f11347b;
                        c0127p6.Z();
                        Object obj19 = obj10;
                        if (c0127p6.f2058O) {
                            c0127p6.m(c0810i);
                        } else {
                            c0127p6.i0();
                        }
                        C0103d.V(C0811j.f11351f, c0127p6, e0VarB7);
                        C0103d.V(C0811j.f11350e, c0127p6, interfaceC0124n0N15);
                        c0809h2 = C0811j.f11352g;
                        if (c0127p6.f2058O) {
                            p046m0.a.h(i8, c0127p6, i8, c0809h2);
                        } else {
                            p046m0.a.h(i8, c0127p6, i8, c0809h2);
                        }
                        C0103d.V(C0811j.f11349d, c0127p6, qVarD17);
                        p3.d.j(userProfile2, s5, 24, null, false, p3.l.M(8), c0127p6, UserProfile.$stable | 197056, 24);
                        String strY2 = B.j.y("@", userProfile2.getUsername());
                        D0.J j6 = ((W1.b) obj9).f5204k;
                        long jL2 = p3.l.L(12.5d);
                        if (zA3) {
                            yVar2 = I0.y.f1774j;
                        } else {
                            yVar2 = I0.y.f1772h;
                        }
                        D0.J jB2 = D0.J.b(j6, 0L, jL2, yVar2, null, null, 0L, 0L, null, null, 16777209);
                        if (zA3) {
                            j4 = aVar8.f5179h;
                        } else {
                            j4 = aVar8.f5174c;
                        }
                        G.M.b(strY2, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, jB2, c0127p6, 0, 3072, 57338);
                        c0127p6.V(-2014982214);
                        if (zA3) {
                            AbstractC0078n.a(android.support.v4.media.session.b.M(), null, androidx.compose.foundation.layout.a.t(nVar, 13), aVar8.f5179h, c0127p6, 432);
                        }
                        c0127p6.q(false);
                        c0127p6.q(true);
                        it2 = it;
                        obj11 = obj11;
                        obj10 = obj19;
                    }
                    c0127p6.q(false);
                    c0127p6.V(-320441059);
                    S2 s11 = (S2) obj13;
                    boolean zI9 = c0127p6.i(s11);
                    Object objL12 = c0127p6.L();
                    Object obj20 = objL12;
                    if (zI9 || objL12 == w3) {
                        C0246h3 c0246h3 = new C0246h3(s11, 13);
                        c0127p6.f0(c0246h3);
                        obj20 = c0246h3;
                    }
                    c0127p6.q(false);
                    C0.j("New profile", (D2.a) obj20, null, p3.l.D(), null, false, false, false, false, true, c0127p6, 805306374, 500);
                }
                return yVar3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public O0(W1.a aVar, W1.b bVar, InterfaceC0102c0 interfaceC0102c0, String str, S2 s3) {
        this.f4084d = 3;
        this.f4088h = aVar;
        this.f4087g = bVar;
        this.f4089i = interfaceC0102c0;
        this.f4086f = str;
        this.f4085e = s3;
    }

    public O0(W1.b bVar, W1.a aVar, InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1, InterfaceC0102c0 interfaceC0102c2) {
        this.f4084d = 6;
        this.f4087g = bVar;
        this.f4088h = aVar;
        this.f4089i = interfaceC0102c0;
        this.f4086f = interfaceC0102c1;
        this.f4085e = interfaceC0102c2;
    }

    public O0(Track track, W1.a aVar, S2 s3, DownloadRecord downloadRecord, W1.b bVar) {
        this.f4084d = 2;
        this.f4086f = track;
        this.f4088h = aVar;
        this.f4085e = s3;
        this.f4089i = downloadRecord;
        this.f4087g = bVar;
    }

    public O0(UserPlaylist userPlaylist, W1.b bVar, W1.a aVar, S2 s3, InterfaceC0102c0 interfaceC0102c0) {
        this.f4084d = 0;
        this.f4086f = userPlaylist;
        this.f4087g = bVar;
        this.f4088h = aVar;
        this.f4085e = s3;
        this.f4089i = interfaceC0102c0;
    }

    public O0(d.i iVar, UserProfile userProfile, S2 s3, InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1) {
        this.f4084d = 5;
        this.f4086f = iVar;
        this.f4087g = userProfile;
        this.f4085e = s3;
        this.f4089i = interfaceC0102c0;
        this.f4088h = interfaceC0102c1;
    }

    public /* synthetic */ O0(Object obj, Object obj2, S2 s3, Object obj3, Object obj4, int i4) {
        this.f4084d = i4;
        this.f4087g = obj;
        this.f4088h = obj2;
        this.f4085e = s3;
        this.f4089i = obj3;
        this.f4086f = obj4;
    }
}
