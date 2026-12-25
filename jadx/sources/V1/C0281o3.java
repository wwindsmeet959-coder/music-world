package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.Track;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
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

/* JADX INFO: renamed from: V1.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0281o3 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W1.a f4820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Track f4821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f4822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S2 f4823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j4 f4824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ W1.b f4825i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f4826j;

    public C0281o3(W1.a aVar, Track track, boolean z3, S2 s3, j4 j4Var, W1.b bVar, float f4) {
        this.f4820d = aVar;
        this.f4821e = track;
        this.f4822f = z3;
        this.f4823g = s3;
        this.f4824h = j4Var;
        this.f4825i = bVar;
        this.f4826j = f4;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0127p c0127p;
        V.n nVar;
        W1.a aVar;
        C0127p c0127p2 = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p2.C()) {
            c0127p2.Q();
        } else {
            V.n nVar2 = V.n.f3688a;
            C0779c c0779c = AbstractC0785i.f10861c;
            V.g gVar = V.b.f3673p;
            C0798w c0798wA = AbstractC0796u.a(c0779c, gVar, c0127p2, 0);
            int i4 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p2.n();
            V.q qVarD = V.a.d(c0127p2, nVar2);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p2.i0();
            }
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p2, c0798wA);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p2, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i4))) {
                p046m0.a.h(i4, c0127p2, i4, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p2, qVarD);
            float f4 = 6;
            float f5 = 8;
            V.q qVarQ = androidx.compose.foundation.layout.a.q(androidx.compose.foundation.layout.a.h(nVar2, 1.0f), 10, f5, f4, f5);
            V.h hVar = V.b.f3671n;
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, hVar, c0127p2, 48);
            int i5 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p2.n();
            V.q qVarD2 = V.a.d(c0127p2, qVarQ);
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p2.i0();
            }
            C0103d.V(c0809h, c0127p2, e0VarB);
            C0103d.V(c0809h2, c0127p2, interfaceC0124n0N2);
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i5))) {
                p046m0.a.h(i5, c0127p2, i5, c0809h3);
            }
            C0103d.V(c0809h4, c0127p2, qVarD2);
            p072t.g0 g0Var = p072t.g0.f10851b;
            Track track = this.f4821e;
            p046m0.d.r(track, androidx.compose.foundation.layout.a.t(nVar2, 46), 13, c0127p2, 432);
            float f6 = 11;
            AbstractC0778b.b(c0127p2, androidx.compose.foundation.layout.a.x(nVar2, f6));
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA2 = AbstractC0796u.a(c0779c, gVar, c0127p2, 0);
            int i6 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p2.n();
            V.q qVarD3 = V.a.d(c0127p2, qVarG);
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p2.i0();
            }
            C0103d.V(c0809h, c0127p2, c0798wA2);
            C0103d.V(c0809h2, c0127p2, interfaceC0124n0N3);
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p2, i6, c0809h3);
            }
            C0103d.V(c0809h4, c0127p2, qVarD3);
            p072t.e0 e0VarB2 = p072t.d0.b(AbstractC0785i.h(f4), hVar, c0127p2, 54);
            int i7 = c0127p2.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p2.n();
            V.q qVarD4 = V.a.d(c0127p2, nVar2);
            c0127p2.Z();
            if (c0127p2.f2058O) {
                c0127p2.m(c0810i);
            } else {
                c0127p2.i0();
            }
            C0103d.V(c0809h, c0127p2, e0VarB2);
            C0103d.V(c0809h2, c0127p2, interfaceC0124n0N4);
            if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p2, i7, c0809h3);
            }
            C0103d.V(c0809h4, c0127p2, qVarD4);
            String title = track.getTitle();
            W1.b bVar = this.f4825i;
            D0.J jB = D0.J.b(bVar.f5203j, 0L, p3.l.M(14), I0.y.f1774j, null, null, 0L, 0L, null, null, 16777209);
            W1.a aVar2 = this.f4820d;
            G.M.b(title, g0Var.g(1.0f, false), aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB, c0127p2, 0, 3120, 55288);
            j4 j4Var = this.f4824h;
            if (j4Var.f4679F) {
                c0127p = c0127p2;
                c0127p.V(-1278482373);
                C0.g(true, null, 0L, 3, 2, f6, c0127p, 224262, 6);
                c0127p.q(false);
                aVar = aVar2;
                nVar = nVar2;
            } else {
                c0127p = c0127p2;
                c0127p.V(-1278349228);
                nVar = nVar2;
                aVar = aVar2;
                AbstractC0078n.a(p3.d.G(), null, androidx.compose.foundation.layout.a.t(nVar, 12), aVar.f5175d, c0127p, 432);
                c0127p.q(false);
            }
            c0127p.q(true);
            String str = j4Var.f4689P;
            String artistLineDisplay = str == null ? track.getArtistLineDisplay() : str;
            D0.J jB2 = D0.J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213);
            long j4 = str != null ? aVar.f5183l : aVar.f5174c;
            V.n nVar3 = nVar;
            W1.a aVar3 = aVar;
            C0127p c0127p3 = c0127p;
            G.M.b(artistLineDisplay, null, j4, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB2, c0127p3, 0, 3120, 55290);
            c0127p3.q(true);
            boolean z3 = this.f4822f;
            C0621f c0621fE = z3 ? p3.l.E() : p3.d.B();
            float f7 = 34;
            float f8 = 17;
            long j5 = aVar3.f5179h;
            long j6 = z3 ? j5 : aVar3.f5175d;
            String str2 = z3 ? "Remove from Liked Songs" : "Add to Liked Songs";
            c0127p3.V(408969828);
            S2 s3 = this.f4823g;
            boolean zI = c0127p3.i(s3) | c0127p3.i(track);
            Object objL = c0127p3.L();
            J.W w3 = C0119l.f2024a;
            if (zI || objL == w3) {
                objL = new P(s3, track, 9);
                c0127p3.f0(objL);
            }
            c0127p3.q(false);
            C0.k(c0621fE, (D2.a) objL, null, str2, false, false, f7, f8, new C0518u(j6), false, c0127p3, 819462144, 52);
            c0127p3.V(408982268);
            boolean zI2 = c0127p3.i(s3);
            Object objL2 = c0127p3.L();
            if (zI2 || objL2 == w3) {
                objL2 = new C0246h3(s3, 4);
                c0127p3.f0(objL2);
            }
            D2.a aVar4 = (D2.a) objL2;
            c0127p3.q(false);
            float f9 = 40;
            boolean z4 = j4Var.f4679F;
            p3.d.h(z4, aVar4, null, f9, false, z4 ? "Pause" : "Play", c0127p3, 3072, 20);
            C0621f c0621fK = p3.l.K();
            float f10 = 38;
            float f11 = 22;
            c0127p3.V(408989046);
            boolean zI3 = c0127p3.i(s3);
            Object objL3 = c0127p3.L();
            if (zI3 || objL3 == w3) {
                objL3 = new C0246h3(s3, 5);
                c0127p3.f0(objL3);
            }
            c0127p3.q(false);
            C0.k(c0621fK, (D2.a) objL3, null, "Next track", false, false, f10, f11, new C0518u(aVar3.f5173b), false, c0127p3, 819465216, 52);
            c0127p3.q(true);
            float f12 = (float) 2.5d;
            V.q qVarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar3, 1.0f), f12), aVar3.f5177f, AbstractC0514p.f7286a);
            p069s0.H hE = AbstractC0790n.e(V.b.f3661d, false);
            int i8 = c0127p3.f2059P;
            InterfaceC0124n0 interfaceC0124n0N5 = c0127p3.n();
            V.q qVarD5 = V.a.d(c0127p3, qVarB);
            c0127p3.Z();
            if (c0127p3.f2058O) {
                c0127p3.m(c0810i);
            } else {
                c0127p3.i0();
            }
            C0103d.V(c0809h, c0127p3, hE);
            C0103d.V(c0809h2, c0127p3, interfaceC0124n0N5);
            if (c0127p3.f2058O || !E2.l.a(c0127p3.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p3, i8, c0809h3);
            }
            C0103d.V(c0809h4, c0127p3, qVarD5);
            AbstractC0790n.a(androidx.compose.foundation.a.a(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar3, this.f4826j), f12), I0.E.m(p067r2.m.u(new C0518u(j5), new C0518u(aVar3.f5180i)))), c0127p3, 0);
            c0127p3.q(true);
            c0127p3.q(true);
        }
        return p064q2.y.f10150a;
    }
}
