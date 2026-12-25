package G1;

import p009c0.C0510l;
import p069s0.G;
import p069s0.I;
import p069s0.InterfaceC0761j;
import p069s0.J;
import p069s0.Q;
import p069s0.V;
import p069s0.W;
import p077u0.F;
import p077u0.InterfaceC0816o;
import p077u0.InterfaceC0823w;
import p077u0.N;

/* JADX INFO: loaded from: classes.dex */
public final class y extends V.p implements InterfaceC0816o, InterfaceC0823w {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public r f1390q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public V.d f1391r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public InterfaceC0761j f1392s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f1393t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C0510l f1394u;

    @Override // p077u0.InterfaceC0823w
    public final int H(N n4, G g4, int i4) {
        if (this.f1390q.h() == 9205357640488583168L) {
            return g4.d(i4);
        }
        int iD = g4.d(P0.a.h(J0(p3.l.e(i4, 0, 13))));
        return Math.max(G2.a.H(p005b0.f.b(I0(p3.d.m(i4, iD)))), iD);
    }

    public final long I0(long j4) {
        if (p005b0.f.f(j4)) {
            return 0L;
        }
        long jH = this.f1390q.h();
        if (jH == 9205357640488583168L) {
            return j4;
        }
        float fE = p005b0.f.e(jH);
        if (Float.isInfinite(fE) || Float.isNaN(fE)) {
            fE = p005b0.f.e(j4);
        }
        float fB = p005b0.f.b(jH);
        if (Float.isInfinite(fB) || Float.isNaN(fB)) {
            fB = p005b0.f.b(j4);
        }
        long jM = p3.d.m(fE, fB);
        long jA = this.f1392s.a(jM, j4);
        long j5 = V.f10635a;
        if (jA == j5) {
            p013d1.r.r("ScaleFactor is unspecified");
            throw null;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jA >> 32));
        if (!Float.isInfinite(fIntBitsToFloat) && !Float.isNaN(fIntBitsToFloat)) {
            if (jA == j5) {
                p013d1.r.r("ScaleFactor is unspecified");
                throw null;
            }
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & jA));
            if (!Float.isInfinite(fIntBitsToFloat2) && !Float.isNaN(fIntBitsToFloat2)) {
                return W.i(jM, jA);
            }
        }
        return j4;
    }

    public final long J0(long j4) {
        float fJ;
        int i4;
        float fB;
        boolean zF = P0.a.f(j4);
        boolean zE = P0.a.e(j4);
        if (zF && zE) {
            return j4;
        }
        boolean z3 = P0.a.d(j4) && P0.a.c(j4);
        long jH = this.f1390q.h();
        if (jH == 9205357640488583168L) {
            return z3 ? P0.a.a(j4, P0.a.h(j4), 0, P0.a.g(j4), 0, 10) : j4;
        }
        if (!z3 || (!zF && !zE)) {
            float fE = p005b0.f.e(jH);
            float fB2 = p005b0.f.b(jH);
            if (Float.isInfinite(fE) || Float.isNaN(fE)) {
                fJ = P0.a.j(j4);
            } else {
                Q1.e eVar = D.f1316b;
                fJ = E1.b.B(fE, P0.a.j(j4), P0.a.h(j4));
            }
            if (Float.isInfinite(fB2) || Float.isNaN(fB2)) {
                i4 = P0.a.i(j4);
            } else {
                Q1.e eVar2 = D.f1316b;
                fB = E1.b.B(fB2, P0.a.i(j4), P0.a.g(j4));
            }
            long jI0 = I0(p3.d.m(fJ, fB));
            return P0.a.a(j4, p3.l.A(G2.a.H(p005b0.f.e(jI0)), j4), 0, p3.l.z(G2.a.H(p005b0.f.b(jI0)), j4), 0, 10);
        }
        fJ = P0.a.h(j4);
        i4 = P0.a.g(j4);
        fB = i4;
        long jI1 = I0(p3.d.m(fJ, fB));
        return P0.a.a(j4, p3.l.A(G2.a.H(p005b0.f.e(jI1)), j4), 0, p3.l.z(G2.a.H(p005b0.f.b(jI1)), j4), 0, 10);
    }

    @Override // p077u0.InterfaceC0823w
    public final int V(N n4, G g4, int i4) {
        if (this.f1390q.h() == 9205357640488583168L) {
            return g4.j0(i4);
        }
        int iJ0 = g4.j0(P0.a.h(J0(p3.l.e(i4, 0, 13))));
        return Math.max(G2.a.H(p005b0.f.b(I0(p3.d.m(i4, iJ0)))), iJ0);
    }

    @Override // p077u0.InterfaceC0816o
    public final void d(F f4) {
        p015e0.b bVar = f4.f11158d;
        long jI0 = I0(bVar.b());
        V.d dVar = this.f1391r;
        Q1.e eVar = D.f1316b;
        long jF = p3.d.f(G2.a.H(p005b0.f.e(jI0)), G2.a.H(p005b0.f.b(jI0)));
        long jB = bVar.b();
        long jA = dVar.a(jF, p3.d.f(G2.a.H(p005b0.f.e(jB)), G2.a.H(p005b0.f.b(jB))), f4.getLayoutDirection());
        float f5 = (int) (jA >> 32);
        float f6 = (int) (jA & 4294967295L);
        ((A.G) bVar.f7680e.f1744e).B(f5, f6);
        this.f1390q.g(f4, jI0, this.f1393t, this.f1394u);
        ((A.G) bVar.f7680e.f1744e).B(-f5, -f6);
        f4.c();
    }

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        Q qC = g4.c(J0(j5));
        return j4.R(qC.f10624d, qC.f10625e, p067r2.u.f10571d, new v(qC, 1));
    }

    @Override // p077u0.InterfaceC0823w
    public final int k0(N n4, G g4, int i4) {
        if (this.f1390q.h() == 9205357640488583168L) {
            return g4.i0(i4);
        }
        int iI0 = g4.i0(P0.a.g(J0(p3.l.e(0, i4, 7))));
        return Math.max(G2.a.H(p005b0.f.e(I0(p3.d.m(iI0, i4)))), iI0);
    }

    @Override // p077u0.InterfaceC0823w
    public final int u(N n4, G g4, int i4) {
        if (this.f1390q.h() == 9205357640488583168L) {
            return g4.f0(i4);
        }
        int iF0 = g4.f0(P0.a.g(J0(p3.l.e(0, i4, 7))));
        return Math.max(G2.a.H(p005b0.f.e(I0(p3.d.m(iF0, i4)))), iF0);
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
