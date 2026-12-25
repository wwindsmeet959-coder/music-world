package Z;

import V.p;
import p009c0.C0510l;
import p067r2.u;
import p069s0.G;
import p069s0.I;
import p069s0.InterfaceC0761j;
import p069s0.J;
import p069s0.Q;
import p069s0.W;
import p077u0.F;
import p077u0.InterfaceC0816o;
import p077u0.InterfaceC0823w;
import p077u0.N;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p implements InterfaceC0823w, InterfaceC0816o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p027h0.b f5362q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5363r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public V.d f5364s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC0761j f5365t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f5366u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C0510l f5367v;

    public static boolean J0(long j4) {
        if (!p005b0.f.a(j4, 9205357640488583168L)) {
            float fB = p005b0.f.b(j4);
            if (!Float.isInfinite(fB) && !Float.isNaN(fB)) {
                return true;
            }
        }
        return false;
    }

    public static boolean K0(long j4) {
        if (!p005b0.f.a(j4, 9205357640488583168L)) {
            float fE = p005b0.f.e(j4);
            if (!Float.isInfinite(fE) && !Float.isNaN(fE)) {
                return true;
            }
        }
        return false;
    }

    @Override // p077u0.InterfaceC0823w
    public final int H(N n4, G g4, int i4) {
        if (!I0()) {
            return g4.d(i4);
        }
        long jL0 = L0(l.e(i4, 0, 13));
        return Math.max(P0.a.i(jL0), g4.d(i4));
    }

    public final boolean I0() {
        return this.f5363r && this.f5362q.h() != 9205357640488583168L;
    }

    public final long L0(long j4) {
        boolean z3 = false;
        boolean z4 = P0.a.d(j4) && P0.a.c(j4);
        if (P0.a.f(j4) && P0.a.e(j4)) {
            z3 = true;
        }
        if ((!I0() && z4) || z3) {
            return P0.a.a(j4, P0.a.h(j4), 0, P0.a.g(j4), 0, 10);
        }
        long jH = this.f5362q.h();
        long jM = p3.d.m(l.A(K0(jH) ? Math.round(p005b0.f.e(jH)) : P0.a.j(j4), j4), l.z(J0(jH) ? Math.round(p005b0.f.b(jH)) : P0.a.i(j4), j4));
        if (I0()) {
            long jM2 = p3.d.m(!K0(this.f5362q.h()) ? p005b0.f.e(jM) : p005b0.f.e(this.f5362q.h()), !J0(this.f5362q.h()) ? p005b0.f.b(jM) : p005b0.f.b(this.f5362q.h()));
            jM = (p005b0.f.e(jM) == 0.0f || p005b0.f.b(jM) == 0.0f) ? 0L : W.i(jM2, this.f5365t.a(jM2, jM));
        }
        return P0.a.a(j4, l.A(Math.round(p005b0.f.e(jM)), j4), 0, l.z(Math.round(p005b0.f.b(jM)), j4), 0, 10);
    }

    @Override // p077u0.InterfaceC0823w
    public final int V(N n4, G g4, int i4) {
        if (!I0()) {
            return g4.j0(i4);
        }
        long jL0 = L0(l.e(i4, 0, 13));
        return Math.max(P0.a.i(jL0), g4.j0(i4));
    }

    @Override // p077u0.InterfaceC0816o
    public final void d(F f4) {
        long jH = this.f5362q.h();
        boolean zK0 = K0(jH);
        p015e0.b bVar = f4.f11158d;
        long jM = p3.d.m(zK0 ? p005b0.f.e(jH) : p005b0.f.e(bVar.b()), J0(jH) ? p005b0.f.b(jH) : p005b0.f.b(bVar.b()));
        long jI = (p005b0.f.e(bVar.b()) == 0.0f || p005b0.f.b(bVar.b()) == 0.0f) ? 0L : W.i(jM, this.f5365t.a(jM, bVar.b()));
        long jA = this.f5364s.a(p3.d.f(Math.round(p005b0.f.e(jI)), Math.round(p005b0.f.b(jI))), p3.d.f(Math.round(p005b0.f.e(bVar.b())), Math.round(p005b0.f.b(bVar.b()))), f4.getLayoutDirection());
        float f5 = (int) (jA >> 32);
        float f6 = (int) (jA & 4294967295L);
        ((A.G) bVar.f7680e.f1744e).B(f5, f6);
        try {
            this.f5362q.g(f4, jI, this.f5366u, this.f5367v);
            ((A.G) bVar.f7680e.f1744e).B(-f5, -f6);
            f4.c();
        } catch (Throwable th) {
            ((A.G) bVar.f7680e.f1744e).B(-f5, -f6);
            throw th;
        }
    }

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        Q qC = g4.c(L0(j5));
        return j4.R(qC.f10624d, qC.f10625e, u.f10571d, new B.h(qC, 3));
    }

    @Override // p077u0.InterfaceC0823w
    public final int k0(N n4, G g4, int i4) {
        if (!I0()) {
            return g4.i0(i4);
        }
        long jL0 = L0(l.e(0, i4, 7));
        return Math.max(P0.a.j(jL0), g4.i0(i4));
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.f5362q + ", sizeToIntrinsics=" + this.f5363r + ", alignment=" + this.f5364s + ", alpha=" + this.f5366u + ", colorFilter=" + this.f5367v + ')';
    }

    @Override // p077u0.InterfaceC0823w
    public final int u(N n4, G g4, int i4) {
        if (!I0()) {
            return g4.f0(i4);
        }
        long jL0 = L0(l.e(0, i4, 7));
        return Math.max(P0.a.j(jL0), g4.f0(i4));
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
