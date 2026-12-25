package T;

import I0.C0091h;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D2.c f3271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3272f;

    public g(int i4, n nVar, D2.c cVar) {
        super(i4, nVar);
        this.f3271e = cVar;
        this.f3272f = 1;
    }

    @Override // T.i
    public final void c() {
        if (this.f3277c) {
            return;
        }
        l();
        this.f3277c = true;
        synchronized (p.f3300b) {
            int i4 = this.f3278d;
            if (i4 >= 0) {
                p.u(i4);
                this.f3278d = -1;
            }
        }
    }

    @Override // T.i
    public final D2.c f() {
        return this.f3271e;
    }

    @Override // T.i
    public final boolean g() {
        return true;
    }

    @Override // T.i
    public final D2.c i() {
        return null;
    }

    @Override // T.i
    public final void k() {
        this.f3272f++;
    }

    @Override // T.i
    public final void l() {
        int i4 = this.f3272f - 1;
        this.f3272f = i4;
        if (i4 == 0) {
            a();
        }
    }

    @Override // T.i
    public final void m() {
    }

    @Override // T.i
    public final void n(y yVar) {
        C0091h c0091h = p.f3299a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // T.i
    public final i t(D2.c cVar) {
        p.d(this);
        return new f(this.f3276b, this.f3275a, p.l(cVar, this.f3271e, true), this);
    }
}
