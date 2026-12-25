package p069s0;

import E2.l;
import P0.h;
import android.support.v4.media.session.b;
import p000a.a;
import p005b0.c;
import p013d1.r;
import p077u0.O;
import p077u0.Z;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class F implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O f10615d;

    public F(O o4) {
        this.f10615d = o4;
    }

    @Override // p069s0.r
    public final long M(long j4) {
        return c.h(this.f10615d.f11239o.M(j4), a());
    }

    @Override // p069s0.r
    public final boolean U() {
        return this.f10615d.f11239o.V0().f3701p;
    }

    @Override // p069s0.r
    public final void V(float[] fArr) {
        this.f10615d.f11239o.V(fArr);
    }

    @Override // p069s0.r
    public final long Y() {
        O o4 = this.f10615d;
        return d.f(o4.f10624d, o4.f10625e);
    }

    public final long a() {
        O o4 = this.f10615d;
        O oH = W.h(o4);
        return c.g(b(oH.f11242r, 0L), o4.f11239o.d1(oH.f11239o, 0L));
    }

    @Override // p069s0.r
    public final long a0(long j4) {
        return this.f10615d.f11239o.a0(c.h(j4, a()));
    }

    public final long b(r rVar, long j4) {
        boolean z3 = rVar instanceof F;
        O o4 = this.f10615d;
        if (!z3) {
            O oH = W.h(o4);
            long jB = b(oH.f11242r, j4);
            Z z4 = oH.f11239o;
            z4.getClass();
            return c.h(jB, z4.d1(rVar, 0L));
        }
        O o5 = ((F) rVar).f10615d;
        o5.f11239o.e1();
        O oT0 = o4.f11239o.R0(o5.f11239o).T0();
        if (oT0 != null) {
            long jB2 = h.b(h.c(o5.M0(oT0, false), b.X(j4)), o4.M0(oT0, false));
            return a.P((int) (jB2 >> 32), (int) (jB2 & 4294967295L));
        }
        O oH2 = W.h(o5);
        long jC = h.c(h.c(o5.M0(oH2, false), oH2.f11240p), b.X(j4));
        O oH3 = W.h(o4);
        long jB3 = h.b(jC, h.c(o4.M0(oH3, false), oH3.f11240p));
        long jP = a.P((int) (jB3 >> 32), (int) (jB3 & 4294967295L));
        Z z5 = oH3.f11239o.f11292q;
        l.b(z5);
        Z z6 = oH2.f11239o.f11292q;
        l.b(z6);
        return z5.d1(z6, jP);
    }

    @Override // p069s0.r
    public final long e(long j4) {
        return c.h(this.f10615d.f11239o.e(j4), a());
    }

    @Override // p069s0.r
    public final long h(r rVar, long j4) {
        return b(rVar, j4);
    }

    @Override // p069s0.r
    public final long i(long j4) {
        return this.f10615d.f11239o.i(c.h(j4, a()));
    }

    @Override // p069s0.r
    public final r k() {
        O oT0;
        if (!U()) {
            r.r("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        Z z3 = ((Z) this.f10615d.f11239o.f11290o.f11148y.f2108d).f11292q;
        if (z3 == null || (oT0 = z3.T0()) == null) {
            return null;
        }
        return oT0.f11242r;
    }

    @Override // p069s0.r
    public final void k0(r rVar, float[] fArr) {
        this.f10615d.f11239o.k0(rVar, fArr);
    }

    @Override // p069s0.r
    public final p005b0.d u(r rVar, boolean z3) {
        return this.f10615d.f11239o.u(rVar, z3);
    }
}
