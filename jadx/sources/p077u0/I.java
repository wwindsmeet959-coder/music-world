package p077u0;

import D2.c;
import E2.l;
import L.d;
import L0.e;
import P0.a;
import P0.h;
import androidx.media3.common.util.Log;
import p013d1.r;
import p053o.AbstractC0649j;
import p069s0.A;
import p069s0.G;
import p069s0.Q;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final class I extends Q implements G, InterfaceC0802a, T {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11164i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11168m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11169n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f11170o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f11172q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f11173r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f11177v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Object f11179x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f11180y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final /* synthetic */ K f11181z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11165j = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11166k = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11167l = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f11171p = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final E f11174s = new E(this, 1);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f11175t = new d(new I[16]);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f11176u = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f11178w = true;

    public I(K k4) {
        this.f11181z = k4;
        this.f11179x = k4.f11223r.f11198s;
    }

    public final void A0() {
        int i4;
        K k4 = this.f11181z;
        D.P(k4.f11206a, false, 7);
        D d4 = k4.f11206a;
        D dS = d4.s();
        if (dS == null || d4.f11125H != 3) {
            return;
        }
        int iB = AbstractC0649j.b(dS.f11149z.f11208c);
        if (iB != 0) {
            i4 = 2;
            if (iB != 2) {
                i4 = dS.f11125H;
            }
        } else {
            i4 = 1;
        }
        d4.f11125H = i4;
    }

    @Override // p077u0.InterfaceC0802a
    public final InterfaceC0802a B() {
        K k4;
        D dS = this.f11181z.f11206a.s();
        if (dS == null || (k4 = dS.f11149z) == null) {
            return null;
        }
        return k4.f11224s;
    }

    public final void B0() {
        K k4;
        int i4;
        this.f11180y = true;
        D dS = this.f11181z.f11206a.s();
        if (!this.f11173r) {
            x0();
            if (this.f11164i && dS != null) {
                dS.O(false);
            }
        }
        if (dS == null) {
            this.f11166k = 0;
        } else if (!this.f11164i && ((i4 = (k4 = dS.f11149z).f11208c) == 3 || i4 == 4)) {
            if (this.f11166k != Integer.MAX_VALUE) {
                r.r("Place was called on a node which was placed already");
                throw null;
            }
            int i5 = k4.f11215j;
            this.f11166k = i5;
            k4.f11215j = i5 + 1;
        }
        H();
    }

    public final void C0(long j4, c cVar) {
        K k4 = this.f11181z;
        if (k4.f11206a.f11124G) {
            r.q("place is called on a deactivated node");
            throw null;
        }
        k4.f11208c = 4;
        this.f11168m = true;
        this.f11180y = false;
        if (!h.a(j4, this.f11171p)) {
            if (k4.f11221p || k4.f11220o) {
                k4.f11213h = true;
            }
            z0();
        }
        D d4 = k4.f11206a;
        f0 f0VarA = G.a(d4);
        if (k4.f11213h || !this.f11173r) {
            k4.f(false);
            this.f11174s.f11154e = false;
            h0 snapshotObserver = ((C0897t) f0VarA).getSnapshotObserver();
            H h4 = new H(k4, f0VarA, j4);
            snapshotObserver.getClass();
            if (d4.f11129f != null) {
                snapshotObserver.a(d4, snapshotObserver.f11340g, h4);
            } else {
                snapshotObserver.a(d4, snapshotObserver.f11339f, h4);
            }
        } else {
            O oT0 = k4.a().T0();
            l.b(oT0);
            oT0.L0(h.c(j4, oT0.f10628h));
            B0();
        }
        this.f11171p = j4;
        this.f11172q = cVar;
        k4.f11208c = 5;
    }

    public final boolean D0(long j4) {
        K k4 = this.f11181z;
        D d4 = k4.f11206a;
        if (d4.f11124G) {
            r.q("measure is called on a deactivated node");
            throw null;
        }
        D dS = d4.s();
        D d5 = k4.f11206a;
        d5.f11147x = d5.f11147x || (dS != null && dS.f11147x);
        if (!d5.f11149z.f11212g) {
            a aVar = this.f11170o;
            if (aVar == null ? false : a.b(aVar.f2755a, j4)) {
                C0897t c0897t = d5.f11135l;
                if (c0897t != null) {
                    c0897t.l(d5, true);
                }
                d5.T();
                return false;
            }
        }
        this.f11170o = new a(j4);
        w0(j4);
        this.f11174s.f11153d = false;
        d dVarV = d5.v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                I i6 = ((D) objArr[i5]).f11149z.f11224s;
                l.b(i6);
                i6.f11174s.getClass();
                i5++;
            } while (i5 < i4);
        }
        long jF = this.f11169n ? this.f10626f : p3.d.f(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.f11169n = true;
        O oT0 = k4.a().T0();
        if (!(oT0 != null)) {
            r.r("Lookahead result from lookaheadRemeasure cannot be null");
            throw null;
        }
        k4.f11208c = 2;
        k4.f11212g = false;
        h0 snapshotObserver = ((C0897t) G.a(d5)).getSnapshotObserver();
        e eVar = new e(k4, j4, 1);
        snapshotObserver.getClass();
        if (d5.f11129f != null) {
            snapshotObserver.a(d5, snapshotObserver.f11335b, eVar);
        } else {
            snapshotObserver.a(d5, snapshotObserver.f11336c, eVar);
        }
        k4.f11213h = true;
        k4.f11214i = true;
        if (AbstractC0807f.r(d5)) {
            k4.f11210e = true;
            k4.f11211f = true;
        } else {
            k4.f11209d = true;
        }
        k4.f11208c = 5;
        t0(p3.d.f(oT0.f10624d, oT0.f10625e));
        return (((int) (jF >> 32)) == oT0.f10624d && ((int) (4294967295L & jF)) == oT0.f10625e) ? false : true;
    }

    @Override // p077u0.InterfaceC0802a
    public final void H() {
        d dVarV;
        int i4;
        this.f11177v = true;
        E e4 = this.f11174s;
        e4.h();
        K k4 = this.f11181z;
        boolean z3 = k4.f11213h;
        D d4 = k4.f11206a;
        if (z3 && (i4 = (dVarV = d4.v()).f2478f) > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                D d5 = (D) objArr[i5];
                if (d5.f11149z.f11212g && d5.q() == 1) {
                    K k5 = d5.f11149z;
                    I i6 = k5.f11224s;
                    l.b(i6);
                    I i7 = k5.f11224s;
                    a aVar = i7 != null ? i7.f11170o : null;
                    l.b(aVar);
                    if (i6.D0(aVar.f2755a)) {
                        D.P(d4, false, 7);
                    }
                }
                i5++;
            } while (i5 < i4);
        }
        C0819s c0819s = v().f11373N;
        l.b(c0819s);
        if (k4.f11214i || (!c0819s.f11235k && k4.f11213h)) {
            k4.f11213h = false;
            int i8 = k4.f11208c;
            k4.f11208c = 4;
            f0 f0VarA = G.a(d4);
            k4.g(false);
            h0 snapshotObserver = ((C0897t) f0VarA).getSnapshotObserver();
            h3.e eVar = new h3.e(this, c0819s, k4, 5);
            snapshotObserver.getClass();
            if (d4.f11129f != null) {
                snapshotObserver.a(d4, snapshotObserver.f11341h, eVar);
            } else {
                snapshotObserver.a(d4, snapshotObserver.f11338e, eVar);
            }
            k4.f11208c = i8;
            if (k4.f11220o && c0819s.f11235k) {
                requestLayout();
            }
            k4.f11214i = false;
        }
        if (e4.f11151b && e4.e()) {
            e4.g();
        }
        this.f11177v = false;
    }

    @Override // p077u0.InterfaceC0802a
    public final boolean K() {
        return this.f11173r;
    }

    @Override // p077u0.T
    public final void X(boolean z3) {
        O oT0;
        K k4 = this.f11181z;
        O oT1 = k4.a().T0();
        if (Boolean.valueOf(z3).equals(oT1 != null ? Boolean.valueOf(oT1.f11233i) : null) || (oT0 = k4.a().T0()) == null) {
            return;
        }
        oT0.f11233i = z3;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // p069s0.G
    public final Q c(long j4) {
        K k4 = this.f11181z;
        D dS = k4.f11206a.s();
        int i4 = dS != null ? dS.f11149z.f11208c : 0;
        int i5 = 2;
        D d4 = k4.f11206a;
        if (i4 == 2) {
            k4.f11207b = false;
        } else {
            D dS2 = d4.s();
            if ((dS2 != null ? dS2.f11149z.f11208c : 0) == 4) {
                k4.f11207b = false;
            }
        }
        D dS3 = d4.s();
        if (dS3 == null) {
            this.f11167l = 3;
        } else {
            if (this.f11167l != 3 && !d4.f11147x) {
                r.r("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            K k5 = dS3.f11149z;
            int iB = AbstractC0649j.b(k5.f11208c);
            if (iB == 0 || iB == 1) {
                i5 = 1;
            } else if (iB != 2 && iB != 3) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(p046m0.a.m(k5.f11208c)));
            }
            this.f11167l = i5;
        }
        if (d4.f11125H == 3) {
            d4.f();
        }
        D0(j4);
        return this;
    }

    @Override // p069s0.G
    public final int d(int i4) {
        A0();
        O oT0 = this.f11181z.a().T0();
        l.b(oT0);
        return oT0.d(i4);
    }

    @Override // p069s0.G
    public final int f0(int i4) {
        A0();
        O oT0 = this.f11181z.a().T0();
        l.b(oT0);
        return oT0.f0(i4);
    }

    @Override // p077u0.InterfaceC0802a
    public final void g0() {
        D.P(this.f11181z.f11206a, false, 7);
    }

    @Override // p069s0.G
    public final int i0(int i4) {
        A0();
        O oT0 = this.f11181z.a().T0();
        l.b(oT0);
        return oT0.i0(i4);
    }

    @Override // p069s0.Q, p069s0.G
    public final Object j() {
        return this.f11179x;
    }

    @Override // p069s0.G
    public final int j0(int i4) {
        A0();
        O oT0 = this.f11181z.a().T0();
        l.b(oT0);
        return oT0.j0(i4);
    }

    @Override // p077u0.InterfaceC0802a
    public final E l() {
        return this.f11174s;
    }

    @Override // p069s0.Q
    public final int m0() {
        O oT0 = this.f11181z.a().T0();
        l.b(oT0);
        return oT0.m0();
    }

    @Override // p069s0.Q
    public final int n0() {
        O oT0 = this.f11181z.a().T0();
        l.b(oT0);
        return oT0.n0();
    }

    @Override // p069s0.Q
    public final void q0(long j4, float f4, c cVar) {
        C0(j4, cVar);
    }

    @Override // p077u0.InterfaceC0802a
    public final void requestLayout() {
        this.f11181z.f11206a.O(false);
    }

    @Override // p077u0.InterfaceC0802a
    public final C0820t v() {
        return (C0820t) this.f11181z.f11206a.f11148y.f2107c;
    }

    public final void x0() {
        boolean z3 = this.f11173r;
        this.f11173r = true;
        K k4 = this.f11181z;
        if (!z3 && k4.f11212g) {
            D.P(k4.f11206a, true, 6);
        }
        d dVarV = k4.f11206a.v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                D d4 = (D) objArr[i5];
                I i6 = d4.f11149z.f11224s;
                if (i6 == null) {
                    throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                }
                if (i6.f11166k != Integer.MAX_VALUE) {
                    i6.x0();
                    D.S(d4);
                }
                i5++;
            } while (i5 < i4);
        }
    }

    public final void y0() {
        if (this.f11173r) {
            int i4 = 0;
            this.f11173r = false;
            d dVarV = this.f11181z.f11206a.v();
            int i5 = dVarV.f2478f;
            if (i5 > 0) {
                Object[] objArr = dVarV.f2476d;
                do {
                    I i6 = ((D) objArr[i4]).f11149z.f11224s;
                    l.b(i6);
                    i6.y0();
                    i4++;
                } while (i4 < i5);
            }
        }
    }

    @Override // p077u0.InterfaceC0802a
    public final void z(A a3) {
        d dVarV = this.f11181z.f11206a.v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                I i6 = ((D) objArr[i5]).f11149z.f11224s;
                l.b(i6);
                a3.invoke(i6);
                i5++;
            } while (i5 < i4);
        }
    }

    public final void z0() {
        d dVarV;
        int i4;
        K k4 = this.f11181z;
        if (k4.f11222q <= 0 || (i4 = (dVarV = k4.f11206a.v()).f2478f) <= 0) {
            return;
        }
        Object[] objArr = dVarV.f2476d;
        int i5 = 0;
        do {
            D d4 = (D) objArr[i5];
            K k5 = d4.f11149z;
            if ((k5.f11220o || k5.f11221p) && !k5.f11213h) {
                d4.O(false);
            }
            I i6 = k5.f11224s;
            if (i6 != null) {
                i6.z0();
            }
            i5++;
        } while (i5 < i4);
    }
}
