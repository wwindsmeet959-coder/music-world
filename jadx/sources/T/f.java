package T;

import I0.C0091h;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D2.c f3269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f3270f;

    public f(int i4, n nVar, D2.c cVar, i iVar) {
        super(i4, nVar);
        this.f3269e = cVar;
        this.f3270f = iVar;
        iVar.k();
    }

    @Override // T.i
    public final void c() {
        if (this.f3277c) {
            return;
        }
        int i4 = this.f3276b;
        i iVar = this.f3270f;
        if (i4 != iVar.d()) {
            a();
        }
        iVar.l();
        this.f3277c = true;
        synchronized (p.f3300b) {
            int i5 = this.f3278d;
            if (i5 >= 0) {
                p.u(i5);
                this.f3278d = -1;
            }
        }
    }

    @Override // T.i
    public final D2.c f() {
        return this.f3269e;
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
        u.g();
        throw null;
    }

    @Override // T.i
    public final void l() {
        u.g();
        throw null;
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
        return new f(this.f3276b, this.f3275a, p.l(cVar, this.f3269e, true), this.f3270f);
    }
}
