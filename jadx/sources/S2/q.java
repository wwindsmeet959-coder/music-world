package S2;

import Q2.AbstractC0157a;
import Q2.AbstractC0180y;
import Q2.C0172p;
import Q2.Y;
import Q2.e0;
import Q2.f0;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class q extends AbstractC0157a implements r, i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f3232g;

    public q(p079u2.i iVar, e eVar) {
        super(iVar, true);
        this.f3232g = eVar;
    }

    @Override // S2.s
    public final Object a(w2.i iVar) {
        return this.f3232g.a(iVar);
    }

    @Override // Q2.f0, Q2.X
    public final void b(CancellationException cancellationException) {
        Object obj = f0.f2958d.get(this);
        if (obj instanceof C0172p) {
            return;
        }
        if ((obj instanceof e0) && ((e0) obj).d()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new Y(w(), null, this);
        }
        s(cancellationException);
    }

    @Override // Q2.AbstractC0157a
    public final void c0(Throwable th, boolean z3) {
        if (this.f3232g.i(th, false) || z3) {
            return;
        }
        AbstractC0180y.l(th, this.f2940f);
    }

    @Override // Q2.AbstractC0157a
    public final void d0(Object obj) {
        this.f3232g.i(null, false);
    }

    @Override // S2.s
    public final Object g() {
        return this.f3232g.g();
    }

    @Override // S2.s
    public final c iterator() {
        e eVar = this.f3232g;
        eVar.getClass();
        return new c(eVar);
    }

    @Override // S2.t
    public final Object l(Object obj) {
        return this.f3232g.l(obj);
    }

    @Override // S2.t
    public final Object m(Object obj, p079u2.d dVar) {
        return this.f3232g.m(obj, dVar);
    }

    @Override // Q2.f0
    public final void s(CancellationException cancellationException) {
        this.f3232g.i(cancellationException, true);
        r(cancellationException);
    }
}
