package p077u0;

import C.c0;
import D2.c;
import E2.l;
import J.C0134t;
import L.d;
import P0.a;
import P0.h;
import P0.j;
import androidx.media3.common.util.Log;
import java.util.List;
import p013d1.r;
import p053o.AbstractC0649j;
import p057p.K;
import p069s0.A;
import p069s0.G;
import p069s0.P;
import p069s0.Q;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final class J extends Q implements G, InterfaceC0802a, T {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f11182A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f11183B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public c f11184C;
    public float E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final c0 f11185F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f11186G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ K f11187H;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11188i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11192m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c f11195p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f11196q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object f11198s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f11199t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f11200u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f11204y;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11189j = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11190k = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11193n = 3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f11194o = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f11197r = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final E f11201v = new E(this, 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d f11202w = new d(new J[16]);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f11203x = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final K f11205z = new K(5, this);
    public long D = 0;

    public J(K k4) {
        this.f11187H = k4;
        this.f11185F = new c0(k4, this, 8);
    }

    public final void A0() {
        d dVarV;
        int i4;
        K k4 = this.f11187H;
        if (k4.f11219n <= 0 || (i4 = (dVarV = k4.f11206a.v()).f2478f) <= 0) {
            return;
        }
        Object[] objArr = dVarV.f2476d;
        int i5 = 0;
        do {
            D d4 = (D) objArr[i5];
            K k5 = d4.f11149z;
            if ((k5.f11217l || k5.f11218m) && !k5.f11210e) {
                d4.Q(false);
            }
            k5.f11223r.A0();
            i5++;
        } while (i5 < i4);
    }

    @Override // p077u0.InterfaceC0802a
    public final InterfaceC0802a B() {
        K k4;
        D dS = this.f11187H.f11206a.s();
        if (dS == null || (k4 = dS.f11149z) == null) {
            return null;
        }
        return k4.f11223r;
    }

    public final void B0() {
        int i4;
        K k4 = this.f11187H;
        D.R(k4.f11206a, false, 7);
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

    public final void C0() {
        this.f11183B = true;
        K k4 = this.f11187H;
        D dS = k4.f11206a.s();
        float f4 = v().f11285A;
        C0134t c0134t = k4.f11206a.f11148y;
        Z z3 = (Z) c0134t.f2108d;
        while (z3 != ((C0820t) c0134t.f2107c)) {
            l.c("null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator", z3);
            C0825y c0825y = (C0825y) z3;
            f4 += c0825y.f11285A;
            z3 = c0825y.f11291p;
        }
        if (f4 != this.f11182A) {
            this.f11182A = f4;
            if (dS != null) {
                dS.K();
            }
            if (dS != null) {
                dS.y();
            }
        }
        if (!this.f11199t) {
            if (dS != null) {
                dS.y();
            }
            y0();
            if (this.f11188i && dS != null) {
                dS.Q(false);
            }
        }
        if (dS == null) {
            this.f11190k = 0;
        } else if (!this.f11188i) {
            K k5 = dS.f11149z;
            if (k5.f11208c == 3) {
                if (this.f11190k != Integer.MAX_VALUE) {
                    r.r("Place was called on a node which was placed already");
                    throw null;
                }
                int i4 = k5.f11216k;
                this.f11190k = i4;
                k5.f11216k = i4 + 1;
            }
        }
        H();
    }

    public final void D0(long j4, float f4, c cVar) {
        K k4 = this.f11187H;
        D d4 = k4.f11206a;
        if (d4.f11124G) {
            r.q("place is called on a deactivated node");
            throw null;
        }
        k4.f11208c = 3;
        this.f11194o = j4;
        this.f11196q = f4;
        this.f11195p = cVar;
        this.f11192m = true;
        this.f11183B = false;
        f0 f0VarA = G.a(d4);
        if (k4.f11210e || !this.f11199t) {
            this.f11201v.f11154e = false;
            k4.d(false);
            this.f11184C = cVar;
            this.D = j4;
            this.E = f4;
            h0 snapshotObserver = ((C0897t) f0VarA).getSnapshotObserver();
            snapshotObserver.a(k4.f11206a, snapshotObserver.f11339f, this.f11185F);
        } else {
            Z zA = k4.a();
            zA.i1(h.c(j4, zA.f10628h), f4, cVar);
            C0();
        }
        k4.f11208c = 5;
    }

    public final boolean E0(long j4) {
        K k4 = this.f11187H;
        D d4 = k4.f11206a;
        if (d4.f11124G) {
            r.q("measure is called on a deactivated node");
            throw null;
        }
        f0 f0VarA = G.a(d4);
        D d5 = k4.f11206a;
        D dS = d5.s();
        boolean z3 = true;
        d5.f11147x = d5.f11147x || (dS != null && dS.f11147x);
        if (!d5.f11149z.f11209d && a.b(this.f10627g, j4)) {
            ((C0897t) f0VarA).l(d5, false);
            d5.T();
            return false;
        }
        this.f11201v.f11153d = false;
        d dVarV = d5.v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                ((D) objArr[i5]).f11149z.f11223r.f11201v.getClass();
                i5++;
            } while (i5 < i4);
        }
        this.f11191l = true;
        long j5 = k4.a().f10626f;
        w0(j4);
        if (k4.f11208c != 5) {
            r.r("layout state is not idle before measure starts");
            throw null;
        }
        k4.f11208c = 1;
        k4.f11209d = false;
        k4.f11225t = j4;
        h0 snapshotObserver = ((C0897t) G.a(d5)).getSnapshotObserver();
        snapshotObserver.a(d5, snapshotObserver.f11336c, k4.f11226u);
        if (k4.f11208c == 1) {
            k4.f11210e = true;
            k4.f11211f = true;
            k4.f11208c = 5;
        }
        if (j.a(k4.a().f10626f, j5) && k4.a().f10624d == this.f10624d && k4.a().f10625e == this.f10625e) {
            z3 = false;
        }
        t0(p3.d.f(k4.a().f10624d, k4.a().f10625e));
        return z3;
    }

    @Override // p077u0.InterfaceC0802a
    public final void H() {
        d dVarV;
        int i4;
        boolean zE0;
        this.f11204y = true;
        E e4 = this.f11201v;
        e4.h();
        K k4 = this.f11187H;
        boolean z3 = k4.f11210e;
        D d4 = k4.f11206a;
        if (z3 && (i4 = (dVarV = d4.v()).f2478f) > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                D d5 = (D) objArr[i5];
                K k5 = d5.f11149z;
                if (k5.f11209d) {
                    J j4 = k5.f11223r;
                    if (j4.f11193n == 1) {
                        a aVar = j4.f11191l ? new a(j4.f10627g) : null;
                        if (aVar != null) {
                            if (d5.f11125H == 3) {
                                d5.f();
                            }
                            zE0 = d5.f11149z.f11223r.E0(aVar.f2755a);
                        } else {
                            zE0 = false;
                        }
                        if (zE0) {
                            D.R(d4, false, 7);
                        }
                    }
                }
                i5++;
            } while (i5 < i4);
        }
        if (k4.f11211f || (!v().f11235k && k4.f11210e)) {
            k4.f11210e = false;
            int i6 = k4.f11208c;
            k4.f11208c = 3;
            k4.e(false);
            h0 snapshotObserver = ((C0897t) G.a(d4)).getSnapshotObserver();
            snapshotObserver.a(d4, snapshotObserver.f11338e, this.f11205z);
            k4.f11208c = i6;
            if (v().f11235k && k4.f11217l) {
                requestLayout();
            }
            k4.f11211f = false;
        }
        if (e4.f11151b && e4.e()) {
            e4.g();
        }
        this.f11204y = false;
    }

    @Override // p077u0.InterfaceC0802a
    public final boolean K() {
        return this.f11199t;
    }

    @Override // p077u0.T
    public final void X(boolean z3) {
        K k4 = this.f11187H;
        boolean z4 = k4.a().f11233i;
        if (z3 != z4) {
            k4.a().f11233i = z4;
            this.f11186G = true;
        }
    }

    @Override // p069s0.G
    public final Q c(long j4) {
        int i4;
        K k4 = this.f11187H;
        D d4 = k4.f11206a;
        if (d4.f11125H == 3) {
            d4.f();
        }
        D d5 = k4.f11206a;
        if (AbstractC0807f.r(d5)) {
            I i5 = k4.f11224s;
            l.b(i5);
            i5.f11167l = 3;
            i5.c(j4);
        }
        D dS = d5.s();
        if (dS == null) {
            this.f11193n = 3;
        } else {
            if (this.f11193n != 3 && !d5.f11147x) {
                r.r("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            K k5 = dS.f11149z;
            int iB = AbstractC0649j.b(k5.f11208c);
            if (iB != 0) {
                i4 = 2;
                if (iB != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(p046m0.a.m(k5.f11208c)));
                }
            } else {
                i4 = 1;
            }
            this.f11193n = i4;
        }
        E0(j4);
        return this;
    }

    @Override // p069s0.G
    public final int d(int i4) {
        B0();
        return this.f11187H.a().d(i4);
    }

    @Override // p069s0.G
    public final int f0(int i4) {
        B0();
        return this.f11187H.a().f0(i4);
    }

    @Override // p077u0.InterfaceC0802a
    public final void g0() {
        D.R(this.f11187H.f11206a, false, 7);
    }

    @Override // p069s0.G
    public final int i0(int i4) {
        B0();
        return this.f11187H.a().i0(i4);
    }

    @Override // p069s0.Q, p069s0.G
    public final Object j() {
        return this.f11198s;
    }

    @Override // p069s0.G
    public final int j0(int i4) {
        B0();
        return this.f11187H.a().j0(i4);
    }

    @Override // p077u0.InterfaceC0802a
    public final E l() {
        return this.f11201v;
    }

    @Override // p069s0.Q
    public final int m0() {
        return this.f11187H.a().m0();
    }

    @Override // p069s0.Q
    public final int n0() {
        return this.f11187H.a().n0();
    }

    @Override // p069s0.Q
    public final void q0(long j4, float f4, c cVar) {
        P placementScope;
        this.f11200u = true;
        boolean zA = h.a(j4, this.f11194o);
        K k4 = this.f11187H;
        if (!zA || this.f11186G) {
            if (k4.f11218m || k4.f11217l || this.f11186G) {
                k4.f11210e = true;
                this.f11186G = false;
            }
            A0();
        }
        if (AbstractC0807f.r(k4.f11206a)) {
            Z z3 = k4.a().f11292q;
            D d4 = k4.f11206a;
            if (z3 == null || (placementScope = z3.f11236l) == null) {
                placementScope = ((C0897t) G.a(d4)).getPlacementScope();
            }
            I i4 = k4.f11224s;
            l.b(i4);
            D dS = d4.s();
            if (dS != null) {
                dS.f11149z.f11215j = 0;
            }
            i4.f11166k = Log.LOG_LEVEL_OFF;
            P.d(placementScope, i4, (int) (j4 >> 32), (int) (4294967295L & j4));
        }
        I i5 = k4.f11224s;
        if (i5 == null || i5.f11168m) {
            D0(j4, f4, cVar);
        } else {
            r.r("Error: Placement happened before lookahead.");
            throw null;
        }
    }

    @Override // p077u0.InterfaceC0802a
    public final void requestLayout() {
        this.f11187H.f11206a.Q(false);
    }

    @Override // p077u0.InterfaceC0802a
    public final C0820t v() {
        return (C0820t) this.f11187H.f11206a.f11148y.f2107c;
    }

    public final List x0() {
        K k4 = this.f11187H;
        k4.f11206a.Y();
        boolean z3 = this.f11203x;
        d dVar = this.f11202w;
        if (!z3) {
            return dVar.g();
        }
        D d4 = k4.f11206a;
        d dVarV = d4.v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                D d5 = (D) objArr[i5];
                if (dVar.f2478f <= i5) {
                    dVar.c(d5.f11149z.f11223r);
                } else {
                    J j4 = d5.f11149z.f11223r;
                    Object[] objArr2 = dVar.f2476d;
                    Object obj = objArr2[i5];
                    objArr2[i5] = j4;
                }
                i5++;
            } while (i5 < i4);
        }
        dVar.p(((L.a) d4.n()).f2470d.f2478f, dVar.f2478f);
        this.f11203x = false;
        return dVar.g();
    }

    public final void y0() {
        boolean z3 = this.f11199t;
        this.f11199t = true;
        D d4 = this.f11187H.f11206a;
        if (!z3) {
            K k4 = d4.f11149z;
            if (k4.f11209d) {
                D.R(d4, true, 6);
            } else if (k4.f11212g) {
                D.P(d4, true, 6);
            }
        }
        C0134t c0134t = d4.f11148y;
        Z z4 = ((C0820t) c0134t.f2107c).f11291p;
        for (Z z5 = (Z) c0134t.f2108d; !l.a(z5, z4) && z5 != null; z5 = z5.f11291p) {
            if (z5.f11288F) {
                z5.b1();
            }
        }
        d dVarV = d4.v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                D d5 = (D) objArr[i5];
                if (d5.t() != Integer.MAX_VALUE) {
                    d5.f11149z.f11223r.y0();
                    D.S(d5);
                }
                i5++;
            } while (i5 < i4);
        }
    }

    @Override // p077u0.InterfaceC0802a
    public final void z(A a3) {
        d dVarV = this.f11187H.f11206a.v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                a3.invoke(((D) objArr[i5]).f11149z.f11223r);
                i5++;
            } while (i5 < i4);
        }
    }

    public final void z0() {
        if (this.f11199t) {
            int i4 = 0;
            this.f11199t = false;
            K k4 = this.f11187H;
            C0134t c0134t = k4.f11206a.f11148y;
            Z z3 = ((C0820t) c0134t.f2107c).f11291p;
            for (Z z4 = (Z) c0134t.f2108d; !l.a(z4, z3) && z4 != null; z4 = z4.f11291p) {
                if (z4.f11289G != null) {
                    z4.q1(null, false);
                    z4.f11290o.Q(false);
                }
            }
            d dVarV = k4.f11206a.v();
            int i5 = dVarV.f2478f;
            if (i5 > 0) {
                Object[] objArr = dVarV.f2476d;
                do {
                    ((D) objArr[i4]).f11149z.f11223r.z0();
                    i4++;
                } while (i4 < i5);
            }
        }
    }
}
