package T;

import J.C0103d;

/* JADX INFO: loaded from: classes.dex */
public final class D extends C0185d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0185d f3242o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f3243p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f3244q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public D2.c f3245r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public D2.c f3246s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f3247t;

    public D(C0185d c0185d, D2.c cVar, D2.c cVar2, boolean z3, boolean z4) {
        D2.c cVarI;
        D2.c cVarX;
        super(0, n.f3291h, p.l(cVar, (c0185d == null || (cVarX = c0185d.f()) == null) ? ((C0184c) p.f3307i.get()).f3258e : cVarX, z3), p.b(cVar2, (c0185d == null || (cVarI = c0185d.i()) == null) ? ((C0184c) p.f3307i.get()).f3259f : cVarI));
        this.f3242o = c0185d;
        this.f3243p = z3;
        this.f3244q = z4;
        this.f3245r = this.f3258e;
        this.f3246s = this.f3259f;
        this.f3247t = C0103d.C();
    }

    @Override // T.C0185d
    public final void A(p041l.D d4) {
        u.g();
        throw null;
    }

    @Override // T.C0185d
    public final C0185d B(D2.c cVar, D2.c cVar2) {
        D2.c cVarL = p.l(cVar, this.f3245r, true);
        D2.c cVarB = p.b(cVar2, this.f3246s);
        return !this.f3243p ? new D(C().B(null, cVarB), cVarL, cVarB, false, true) : C().B(cVarL, cVarB);
    }

    public final C0185d C() {
        C0185d c0185d = this.f3242o;
        return c0185d == null ? (C0185d) p.f3307i.get() : c0185d;
    }

    @Override // T.C0185d, T.i
    public final void c() {
        C0185d c0185d;
        this.f3277c = true;
        if (!this.f3244q || (c0185d = this.f3242o) == null) {
            return;
        }
        c0185d.c();
    }

    @Override // T.i
    public final int d() {
        return C().d();
    }

    @Override // T.i
    public final n e() {
        return C().e();
    }

    @Override // T.C0185d, T.i
    public final D2.c f() {
        return this.f3245r;
    }

    @Override // T.C0185d, T.i
    public final boolean g() {
        return C().g();
    }

    @Override // T.C0185d, T.i
    public final int h() {
        return C().h();
    }

    @Override // T.C0185d, T.i
    public final D2.c i() {
        return this.f3246s;
    }

    @Override // T.C0185d, T.i
    public final void k() {
        u.g();
        throw null;
    }

    @Override // T.C0185d, T.i
    public final void l() {
        u.g();
        throw null;
    }

    @Override // T.C0185d, T.i
    public final void m() {
        C().m();
    }

    @Override // T.C0185d, T.i
    public final void n(y yVar) {
        C().n(yVar);
    }

    @Override // T.i
    public final void q(int i4) {
        u.g();
        throw null;
    }

    @Override // T.i
    public final void r(n nVar) {
        u.g();
        throw null;
    }

    @Override // T.C0185d, T.i
    public final void s(int i4) {
        C().s(i4);
    }

    @Override // T.C0185d, T.i
    public final i t(D2.c cVar) {
        D2.c cVarL = p.l(cVar, this.f3245r, true);
        return !this.f3243p ? p.h(C().t(null), cVarL, true) : C().t(cVarL);
    }

    @Override // T.C0185d
    public final u v() {
        return C().v();
    }

    @Override // T.C0185d
    public final p041l.D w() {
        return C().w();
    }

    @Override // T.C0185d
    /* JADX INFO: renamed from: x */
    public final D2.c f() {
        return this.f3245r;
    }
}
