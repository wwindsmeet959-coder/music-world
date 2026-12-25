package T;

import I0.C0091h;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f3275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3278d;

    public i(int i4, n nVar) {
        int iA;
        int iNumberOfTrailingZeros;
        this.f3275a = nVar;
        this.f3276b = i4;
        if (i4 != 0) {
            n nVarE = e();
            C0091h c0091h = p.f3299a;
            int[] iArr = nVarE.f3295g;
            if (iArr != null) {
                i4 = iArr[0];
            } else {
                long j4 = nVarE.f3293e;
                int i5 = nVarE.f3294f;
                if (j4 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                } else {
                    long j5 = nVarE.f3292d;
                    if (j5 != 0) {
                        i5 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j5);
                    }
                }
                i4 = iNumberOfTrailingZeros + i5;
            }
            synchronized (p.f3300b) {
                iA = p.f3303e.a(i4);
            }
        } else {
            iA = -1;
        }
        this.f3278d = iA;
    }

    public static void p(i iVar) {
        p.f3299a.u(iVar);
    }

    public final void a() {
        synchronized (p.f3300b) {
            b();
            o();
        }
    }

    public void b() {
        p.f3301c = p.f3301c.g(d());
    }

    public abstract void c();

    public int d() {
        return this.f3276b;
    }

    public n e() {
        return this.f3275a;
    }

    public abstract D2.c f();

    public abstract boolean g();

    public int h() {
        return 0;
    }

    public abstract D2.c i();

    public final i j() {
        C0091h c0091h = p.f3299a;
        i iVar = (i) c0091h.i();
        c0091h.u(this);
        return iVar;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(y yVar);

    public void o() {
        int i4 = this.f3278d;
        if (i4 >= 0) {
            p.u(i4);
            this.f3278d = -1;
        }
    }

    public void q(int i4) {
        this.f3276b = i4;
    }

    public void r(n nVar) {
        this.f3275a = nVar;
    }

    public void s(int i4) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract i t(D2.c cVar);
}
