package p069s0;

import D2.c;
import E1.b;
import P0.a;
import P0.j;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10626f = d.f(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10627g = T.f10632a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f10628h = 0;

    public Object j() {
        return null;
    }

    public int m0() {
        return (int) (this.f10626f & 4294967295L);
    }

    public int n0() {
        return (int) (this.f10626f >> 32);
    }

    public final void p0() {
        this.f10624d = b.C((int) (this.f10626f >> 32), a.j(this.f10627g), a.h(this.f10627g));
        int iC = b.C((int) (this.f10626f & 4294967295L), a.i(this.f10627g), a.g(this.f10627g));
        this.f10625e = iC;
        int i4 = this.f10624d;
        long j4 = this.f10626f;
        this.f10628h = android.support.v4.media.session.b.d((i4 - ((int) (j4 >> 32))) / 2, (iC - ((int) (j4 & 4294967295L))) / 2);
    }

    public abstract void q0(long j4, float f4, c cVar);

    public final void t0(long j4) {
        if (j.a(this.f10626f, j4)) {
            return;
        }
        this.f10626f = j4;
        p0();
    }

    public final void w0(long j4) {
        if (a.b(this.f10627g, j4)) {
            return;
        }
        this.f10627g = j4;
        p0();
    }
}
