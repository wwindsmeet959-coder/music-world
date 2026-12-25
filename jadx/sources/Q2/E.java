package Q2;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class E extends X2.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2913f;

    public E(int i4) {
        super(0L, false);
        this.f2913f = i4;
    }

    public void b(CancellationException cancellationException) {
    }

    public abstract p079u2.d c();

    public Throwable f(Object obj) {
        C0172p c0172p = obj instanceof C0172p ? (C0172p) obj : null;
        if (c0172p != null) {
            return c0172p.f2981a;
        }
        return null;
    }

    public Object g(Object obj) {
        return obj;
    }

    public final void i(Throwable th) {
        AbstractC0180y.l(new C2.a("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), c().getContext());
    }

    public abstract Object j();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            p079u2.d dVarC = c();
            E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>", dVarC);
            V2.f fVar = (V2.f) dVarC;
            w2.c cVar = fVar.f5100h;
            Object obj = fVar.f5102j;
            p079u2.i context = cVar.getContext();
            Object objN = V2.a.n(context, obj);
            X x3 = null;
            s0 s0VarX = objN != V2.a.f5089d ? AbstractC0180y.x(cVar, context, objN) : null;
            try {
                p079u2.i context2 = cVar.getContext();
                Object objJ = j();
                Throwable thF = f(objJ);
                if (thF == null && AbstractC0180y.p(this.f2913f)) {
                    x3 = (X) context2.f(C0175t.f2992e);
                }
                if (x3 != null && !x3.isActive()) {
                    CancellationException cancellationExceptionC = x3.C();
                    b(cancellationExceptionC);
                    cVar.resumeWith(p064q2.a.b(cancellationExceptionC));
                } else if (thF != null) {
                    cVar.resumeWith(p064q2.a.b(thF));
                } else {
                    cVar.resumeWith(g(objJ));
                }
            } finally {
                if (s0VarX == null || s0VarX.f0()) {
                    V2.a.i(context, objN);
                }
            }
        } catch (Throwable th) {
            i(th);
        }
    }
}
