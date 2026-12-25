package p009c0;

import E2.l;
import P0.b;
import P0.k;

/* JADX INFO: loaded from: classes.dex */
public final class M implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f7214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f7218k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f7219l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7220m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f7221n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f7222o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f7223p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f7224q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public P f7225r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7226s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7227t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f7228u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public b f7229v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public k f7230w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public K f7231x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public H f7232y;

    public final void B(float f4) {
        if (this.f7215h == f4) {
            return;
        }
        this.f7211d |= 8;
        this.f7215h = f4;
    }

    public final void F(float f4) {
        if (this.f7216i == f4) {
            return;
        }
        this.f7211d |= 16;
        this.f7216i = f4;
    }

    @Override // P0.b
    public final float a() {
        return this.f7229v.a();
    }

    public final void c(float f4) {
        if (this.f7214g == f4) {
            return;
        }
        this.f7211d |= 4;
        this.f7214g = f4;
    }

    public final void d(long j4) {
        if (C0518u.d(this.f7218k, j4)) {
            return;
        }
        this.f7211d |= 64;
        this.f7218k = j4;
    }

    public final void e(boolean z3) {
        if (this.f7226s != z3) {
            this.f7211d |= 16384;
            this.f7226s = z3;
        }
    }

    public final void h(K k4) {
        if (l.a(this.f7231x, k4)) {
            return;
        }
        this.f7211d |= 131072;
        this.f7231x = k4;
    }

    public final void i(float f4) {
        if (this.f7222o == f4) {
            return;
        }
        this.f7211d |= 1024;
        this.f7222o = f4;
    }

    public final void j(float f4) {
        if (this.f7212e == f4) {
            return;
        }
        this.f7211d |= 1;
        this.f7212e = f4;
    }

    public final void k(float f4) {
        if (this.f7213f == f4) {
            return;
        }
        this.f7211d |= 2;
        this.f7213f = f4;
    }

    public final void l(float f4) {
        if (this.f7217j == f4) {
            return;
        }
        this.f7211d |= 32;
        this.f7217j = f4;
    }

    @Override // P0.b
    public final float p() {
        return this.f7229v.p();
    }

    public final void u(P p4) {
        if (l.a(this.f7225r, p4)) {
            return;
        }
        this.f7211d |= 8192;
        this.f7225r = p4;
    }

    public final void v(long j4) {
        if (C0518u.d(this.f7219l, j4)) {
            return;
        }
        this.f7211d |= 128;
        this.f7219l = j4;
    }

    public final void z(long j4) {
        long j5 = this.f7224q;
        int i4 = U.f7258c;
        if (j5 == j4) {
            return;
        }
        this.f7211d |= 4096;
        this.f7224q = j4;
    }
}
