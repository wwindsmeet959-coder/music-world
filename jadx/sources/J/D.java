package J;

import Q2.AbstractC0180y;
import Q2.C0164h;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class D implements X {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final D f1838d = new D();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Choreographer f1839e;

    static {
        X2.e eVar = Q2.F.f2914a;
        f1839e = (Choreographer) AbstractC0180y.u(V2.n.f5124a.f3039i, new B(2, null));
    }

    @Override // p079u2.i
    public final Object A(Object obj, D2.e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // J.X
    public final Object c(D2.c cVar, p079u2.d dVar) {
        C0164h c0164h = new C0164h(1, p013d1.S.m(dVar));
        c0164h.r();
        C c4 = new C(cVar, c0164h);
        f1839e.postFrameCallback(c4);
        c0164h.t(new A.J(5, c4));
        return c0164h.q();
    }

    @Override // p079u2.i
    public final p079u2.g f(p079u2.h hVar) {
        return p018f.b.i(this, hVar);
    }

    @Override // p079u2.i
    public final p079u2.i k(p079u2.h hVar) {
        return p018f.b.k(this, hVar);
    }

    @Override // p079u2.i
    public final p079u2.i z(p079u2.i iVar) {
        return p018f.b.n(this, iVar);
    }
}
