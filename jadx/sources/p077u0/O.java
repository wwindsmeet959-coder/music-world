package p077u0;

import D2.c;
import E2.l;
import P0.h;
import P0.k;
import java.util.LinkedHashMap;
import p064q2.y;
import p069s0.F;
import p069s0.G;
import p069s0.I;
import p069s0.r;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class O extends N implements G {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Z f11239o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public LinkedHashMap f11241q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public I f11243s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f11240p = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final F f11242r = new F(this);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final LinkedHashMap f11244t = new LinkedHashMap();

    public O(Z z3) {
        this.f11239o = z3;
    }

    public static final void J0(O o4, I i4) {
        y yVar;
        LinkedHashMap linkedHashMap;
        if (i4 != null) {
            o4.t0(d.f(i4.k(), i4.d()));
            yVar = y.f10150a;
        } else {
            yVar = null;
        }
        if (yVar == null) {
            o4.t0(0L);
        }
        if (!l.a(o4.f11243s, i4) && i4 != null && ((((linkedHashMap = o4.f11241q) != null && !linkedHashMap.isEmpty()) || !i4.l().isEmpty()) && !l.a(i4.l(), o4.f11241q))) {
            I i5 = o4.f11239o.f11290o.f11149z.f11224s;
            l.b(i5);
            i5.f11174s.f();
            LinkedHashMap linkedHashMap2 = o4.f11241q;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                o4.f11241q = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(i4.l());
        }
        o4.f11243s = i4;
    }

    @Override // p077u0.N
    public final N A0() {
        Z z3 = this.f11239o.f11291p;
        if (z3 != null) {
            return z3.T0();
        }
        return null;
    }

    @Override // p077u0.N
    public final r B0() {
        return this.f11242r;
    }

    @Override // p077u0.N
    public final boolean C0() {
        return this.f11243s != null;
    }

    @Override // p077u0.N
    public final D D0() {
        return this.f11239o.f11290o;
    }

    @Override // p077u0.N
    public final I E0() {
        I i4 = this.f11243s;
        if (i4 != null) {
            return i4;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // p077u0.N
    public final N F0() {
        Z z3 = this.f11239o.f11292q;
        if (z3 != null) {
            return z3.T0();
        }
        return null;
    }

    @Override // p077u0.N
    public final long G0() {
        return this.f11240p;
    }

    @Override // p077u0.N
    public final void I0() {
        q0(this.f11240p, 0.0f, null);
    }

    public void K0() {
        E0().m();
    }

    public final void L0(long j4) {
        if (!h.a(this.f11240p, j4)) {
            this.f11240p = j4;
            Z z3 = this.f11239o;
            I i4 = z3.f11290o.f11149z.f11224s;
            if (i4 != null) {
                i4.z0();
            }
            N.H0(z3);
        }
        if (this.f11235k) {
            return;
        }
        y0(new j0(E0(), this));
    }

    public final long M0(O o4, boolean z3) {
        long jC = 0;
        O oT0 = this;
        while (!oT0.equals(o4)) {
            if (!oT0.f11233i || !z3) {
                jC = h.c(jC, oT0.f11240p);
            }
            Z z4 = oT0.f11239o.f11292q;
            l.b(z4);
            oT0 = z4.T0();
            l.b(oT0);
        }
        return jC;
    }

    @Override // P0.b
    public final float a() {
        return this.f11239o.a();
    }

    @Override // p069s0.InterfaceC0766o
    public final k getLayoutDirection() {
        return this.f11239o.f11290o.f11144u;
    }

    @Override // p069s0.Q, p069s0.G
    public final Object j() {
        return this.f11239o.j();
    }

    @Override // P0.b
    public final float p() {
        return this.f11239o.p();
    }

    @Override // p069s0.Q
    public final void q0(long j4, float f4, c cVar) {
        L0(j4);
        if (this.f11234j) {
            return;
        }
        K0();
    }

    @Override // p077u0.N, p069s0.InterfaceC0766o
    public final boolean w() {
        return true;
    }
}
