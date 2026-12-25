package p077u0;

import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f11206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11207b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11215j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11216k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11217l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11218m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11219n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11220o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11221p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11222q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public I f11224s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11208c = 5;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final J f11223r = new J(this);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f11225t = l.e(0, 0, 15);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p057p.K f11226u = new p057p.K(6, this);

    public K(D d4) {
        this.f11206a = d4;
    }

    public final Z a() {
        return (Z) this.f11206a.f11148y.f2108d;
    }

    public final void b(int i4) {
        int i5 = this.f11219n;
        this.f11219n = i4;
        if ((i5 == 0) != (i4 == 0)) {
            D dS = this.f11206a.s();
            K k4 = dS != null ? dS.f11149z : null;
            if (k4 != null) {
                if (i4 == 0) {
                    k4.b(k4.f11219n - 1);
                } else {
                    k4.b(k4.f11219n + 1);
                }
            }
        }
    }

    public final void c(int i4) {
        int i5 = this.f11222q;
        this.f11222q = i4;
        if ((i5 == 0) != (i4 == 0)) {
            D dS = this.f11206a.s();
            K k4 = dS != null ? dS.f11149z : null;
            if (k4 != null) {
                if (i4 == 0) {
                    k4.c(k4.f11222q - 1);
                } else {
                    k4.c(k4.f11222q + 1);
                }
            }
        }
    }

    public final void d(boolean z3) {
        if (this.f11218m != z3) {
            this.f11218m = z3;
            if (z3 && !this.f11217l) {
                b(this.f11219n + 1);
            } else {
                if (z3 || this.f11217l) {
                    return;
                }
                b(this.f11219n - 1);
            }
        }
    }

    public final void e(boolean z3) {
        if (this.f11217l != z3) {
            this.f11217l = z3;
            if (z3 && !this.f11218m) {
                b(this.f11219n + 1);
            } else {
                if (z3 || this.f11218m) {
                    return;
                }
                b(this.f11219n - 1);
            }
        }
    }

    public final void f(boolean z3) {
        if (this.f11221p != z3) {
            this.f11221p = z3;
            if (z3 && !this.f11220o) {
                c(this.f11222q + 1);
            } else {
                if (z3 || this.f11220o) {
                    return;
                }
                c(this.f11222q - 1);
            }
        }
    }

    public final void g(boolean z3) {
        if (this.f11220o != z3) {
            this.f11220o = z3;
            if (z3 && !this.f11221p) {
                c(this.f11222q + 1);
            } else {
                if (z3 || this.f11221p) {
                    return;
                }
                c(this.f11222q - 1);
            }
        }
    }

    public final void h() {
        J j4 = this.f11223r;
        Object obj = j4.f11198s;
        D d4 = this.f11206a;
        K k4 = j4.f11187H;
        if ((obj != null || k4.a().j() != null) && j4.f11197r) {
            j4.f11197r = false;
            j4.f11198s = k4.a().j();
            D dS = d4.s();
            if (dS != null) {
                D.R(dS, false, 7);
            }
        }
        I i4 = this.f11224s;
        if (i4 != null) {
            Object obj2 = i4.f11179x;
            K k5 = i4.f11181z;
            if (obj2 == null) {
                O oT0 = k5.a().T0();
                E2.l.b(oT0);
                if (oT0.f11239o.j() == null) {
                    return;
                }
            }
            if (i4.f11178w) {
                i4.f11178w = false;
                O oT1 = k5.a().T0();
                E2.l.b(oT1);
                i4.f11179x = oT1.f11239o.j();
                if (AbstractC0807f.r(d4)) {
                    D dS2 = d4.s();
                    if (dS2 != null) {
                        D.R(dS2, false, 7);
                        return;
                    }
                    return;
                }
                D dS3 = d4.s();
                if (dS3 != null) {
                    D.P(dS3, false, 7);
                }
            }
        }
    }
}
