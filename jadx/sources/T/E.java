package T;

import J.C0103d;

/* JADX INFO: loaded from: classes.dex */
public final class E extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f3248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public D2.c f3250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3251h;

    public E(i iVar, D2.c cVar, boolean z3) {
        D2.c cVarF;
        super(0, n.f3291h);
        this.f3248e = iVar;
        this.f3249f = z3;
        this.f3250g = p.l(cVar, (iVar == null || (cVarF = iVar.f()) == null) ? ((C0184c) p.f3307i.get()).f3258e : cVarF, false);
        this.f3251h = C0103d.C();
    }

    @Override // T.i
    public final void c() {
        i iVar;
        this.f3277c = true;
        if (!this.f3249f || (iVar = this.f3248e) == null) {
            return;
        }
        iVar.c();
    }

    @Override // T.i
    public final int d() {
        return u().d();
    }

    @Override // T.i
    public final n e() {
        return u().e();
    }

    @Override // T.i
    public final D2.c f() {
        return this.f3250g;
    }

    @Override // T.i
    public final boolean g() {
        return u().g();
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
        u().m();
    }

    @Override // T.i
    public final void n(y yVar) {
        u().n(yVar);
    }

    @Override // T.i
    public final i t(D2.c cVar) {
        return p.h(u().t(null), p.l(cVar, this.f3250g, true), true);
    }

    public final i u() {
        i iVar = this.f3248e;
        return iVar == null ? (i) p.f3307i.get() : iVar;
    }
}
