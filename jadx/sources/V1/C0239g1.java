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
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0239g1 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W1.a f4604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Track f4605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ W1.b f4607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f4608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f4609i;

    public C0239g1(W1.a aVar, Track track, S2 s3, W1.b bVar, boolean z3, float f4) {
        this.f4604d = aVar;
        this.f4605e = track;
        this.f4606f = s3;
        this.f4607g = bVar;
        this.f4608h = z3;
        this.f4609i = f4;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        W1.a aVar;
        boolean z3;
        boolean z4;
        C0127p c0127p = (C0127p) obj2;
        int iIntValue = ((Number) obj3).intValue();
        E2.l.e("$this$GlassPanel", (p072t.r) obj);
        if ((iIntValue & 17) == 16 && c0127p.C()) {
            c0127p.Q();
        } else {
            V.h hVar = V.b.f3671n;
            V.n nVar = V.n.f3688a;
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10859a, hVar, c0127p, 48);
            int i4 = c0127p.f2059P;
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
            C0809h c0809h = C0811j.f11351f;
            C0103d.V(c0809h, c0127p, e0VarB);
            C0809h c0809h2 = C0811j.f11350e;
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N);
            C0809h c0809h3 = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i4))) {
                p046m0.a.h(i4, c0127p, i4, c0809h3);
            }
            C0809h c0809h4 = C0811j.f11349d;
            C0103d.V(c0809h4, c0127p, qVarD);
            float f4 = 64;
            V.q qVarT = androidx.compose.foundation.layout.a.t(nVar, f4);
            V.i iVar = V.b.f3661d;
            p069s0.H hE = AbstractC0790n.e(iVar, false);
            int i5 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N2 = c0127p.n();
            V.q qVarD2 = V.a.d(c0127p, qVarT);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, hE);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N2);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i5))) {
                p046m0.a.h(i5, c0127p, i5, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD2);
            androidx.compose.foundation.layout.b bVar = androidx.compose.foundation.layout.b.f5765a;
            V.q qVarT2 = androidx.compose.foundation.layout.a.t(nVar, f4);
            float f5 = 16;
            int i6 = Track.$stable | 432;
            Track track = this.f4605e;
            p046m0.d.r(track, qVarT2, f5, c0127p, i6);
            V.q qVarT3 = androidx.compose.foundation.layout.a.t(nVar, 26);
            V.i iVar2 = V.b.f3665h;
            V.q qVarA = bVar.a(qVarT3, iVar2);
            p086x.d dVar = p086x.e.f12236a;
            V.q qVarN = G2.a.n(qVarA, dVar);
            long jC = C0518u.c(0.42f, C0518u.f7293b);
            I0.E e4 = AbstractC0514p.f7286a;
            V.q qVarB = androidx.compose.foundation.a.b(qVarN, jC, e4);
            p069s0.H hE2 = AbstractC0790n.e(iVar2, false);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N3 = c0127p.n();
            V.q qVarD3 = V.a.d(c0127p, qVarB);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, hE2);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N3);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD3);
            AbstractC0078n.a(p000a.a.n0(), null, androidx.compose.foundation.layout.a.t(nVar, f5), C0518u.f7295d, c0127p, 3504);
            c0127p.q(true);
            c0127p.q(true);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.x(nVar, 11));
            V.q qVarG = p072t.g0.f10851b.g(1.0f, true);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10861c, V.b.f3673p, c0127p, 0);
            int i8 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N4 = c0127p.n();
            V.q qVarD4 = V.a.d(c0127p, qVarG);
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(c0809h, c0127p, c0798wA);
            C0103d.V(c0809h2, c0127p, interfaceC0124n0N4);
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p, i8, c0809h3);
            }
            C0103d.V(c0809h4, c0127p, qVarD4);
            String title = track.getTitle();
            W1.b bVar2 = this.f4607g;
            D0.J jB = D0.J.b(bVar2.f5203j, 0L, 0L, I0.y.f1774j, null, null, 0L, 0L, null, null, 16777211);
            W1.a aVar2 = this.f4604d;
            G.M.b(title, null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, jB, c0127p, 0, 3120, 55290);
            G.M.b(track.getArtistLineDisplay(), null, aVar2.f5174c, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, bVar2.f5204k, c0127p, 0, 3120, 55290);
            c0127p.V(1680159343);
            if (this.f4608h) {
                AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, 7));
                float f6 = 3;
                aVar = aVar2;
                V.q qVarB2 = androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar, 1.0f), f6), dVar), aVar.f5177f, e4);
                z4 = false;
                p069s0.H hE3 = AbstractC0790n.e(iVar, false);
                int i9 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N5 = c0127p.n();
                V.q qVarD5 = V.a.d(c0127p, qVarB2);
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(c0809h, c0127p, hE3);
                C0103d.V(c0809h2, c0127p, interfaceC0124n0N5);
                if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i9))) {
                    p046m0.a.h(i9, c0127p, i9, c0809h3);
                }
                C0103d.V(c0809h4, c0127p, qVarD5);
                AbstractC0790n.a(androidx.compose.foundation.a.b(G2.a.n(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.a.h(nVar, this.f4609i), f6), dVar), E1.b.t(track.getPalette().getAccent()), e4), c0127p, 0);
                z3 = true;
                c0127p.q(true);
            } else {
                aVar = aVar2;
                z3 = true;
                z4 = false;
            }
            c0127p.q(z4);
            c0127p.q(z3);
            C0621f c0621fM0 = p000a.a.m0();
            float f7 = 32;
            float f8 = 15;
            String str = "Open " + track.getTitle();
            c0127p.V(-684337754);
            S2 s3 = this.f4606f;
            boolean zI = c0127p.i(s3) | c0127p.i(track);
            Object objL = c0127p.L();
            if (zI || objL == C0119l.f2024a) {
                objL = new P(s3, track, 5);
                c0127p.f0(objL);
            }
            c0127p.q(z4);
            C0.k(c0621fM0, (D2.a) objL, null, str, false, false, f7, f8, new C0518u(aVar.f5175d), false, c0127p, 819462144, 52);
            c0127p.q(z3);
        }
        return p064q2.y.f10150a;
    }
}
