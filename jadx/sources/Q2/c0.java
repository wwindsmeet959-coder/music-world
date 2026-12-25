package Q2;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends C0164h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f0 f2946l;

    public c0(p079u2.d dVar, f0 f0Var) {
        super(1, dVar);
        this.f2946l = f0Var;
    }

    @Override // Q2.C0164h
    public final Throwable p(f0 f0Var) {
        Throwable thB;
        f0 f0Var2 = this.f2946l;
        f0Var2.getClass();
        Object obj = f0.f2958d.get(f0Var2);
        if (!(obj instanceof e0) || (thB = ((e0) obj).b()) == null) {
            return obj instanceof C0172p ? ((C0172p) obj).f2981a : f0Var.C();
        }
        return thB;
    }

    @Override // Q2.C0164h
    public final String y() {
        return "AwaitContinuation";
    }
}
