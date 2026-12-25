package Q2;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends V2.r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ThreadLocal f2990h;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public s0(p079u2.d dVar, p079u2.i iVar) {
        t0 t0Var = t0.f2993d;
        super(dVar, iVar.f(t0Var) == null ? iVar.z(t0Var) : iVar);
        this.f2990h = new ThreadLocal();
        if (dVar.getContext().f(p079u2.e.f11433d) instanceof AbstractC0174s) {
            return;
        }
        Object objN = V2.a.n(iVar, null);
        V2.a.i(iVar, objN);
        g0(iVar, objN);
    }

    public final boolean f0() {
        boolean z3 = this.threadLocalIsSet && this.f2990h.get() == null;
        this.f2990h.remove();
        return !z3;
    }

    public final void g0(p079u2.i iVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f2990h.set(new p064q2.i(iVar, obj));
    }

    @Override // V2.r, Q2.f0
    public final void p(Object obj) {
        if (this.threadLocalIsSet) {
            p064q2.i iVar = (p064q2.i) this.f2990h.get();
            if (iVar != null) {
                V2.a.i((p079u2.i) iVar.f10128d, iVar.f10129e);
            }
            this.f2990h.remove();
        }
        Object objS = AbstractC0180y.s(obj);
        p079u2.d dVar = this.f5129g;
        p079u2.i context = dVar.getContext();
        Object objN = V2.a.n(context, null);
        s0 s0VarX = objN != V2.a.f5089d ? AbstractC0180y.x(dVar, context, objN) : null;
        try {
            this.f5129g.resumeWith(objS);
        } finally {
            if (s0VarX == null || s0VarX.f0()) {
                V2.a.i(context, objN);
            }
        }
    }
}
