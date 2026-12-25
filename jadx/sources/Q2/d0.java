package Q2;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends b0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f0 f2948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e0 f2949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0168l f2950j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f2951k;

    public d0(f0 f0Var, e0 e0Var, C0168l c0168l, Object obj) {
        this.f2948h = f0Var;
        this.f2949i = e0Var;
        this.f2950j = c0168l;
        this.f2951k = obj;
    }

    @Override // Q2.b0
    public final boolean j() {
        return false;
    }

    @Override // Q2.b0
    public final void k(Throwable th) {
        C0168l c0168l = this.f2950j;
        f0 f0Var = this.f2948h;
        f0Var.getClass();
        C0168l c0168lS = f0.S(c0168l);
        e0 e0Var = this.f2949i;
        Object obj = this.f2951k;
        if (c0168lS == null || !f0Var.b0(e0Var, c0168lS, obj)) {
            e0Var.f2957d.d(new V2.h(2), 2);
            C0168l c0168lS2 = f0.S(c0168l);
            if (c0168lS2 == null || !f0Var.b0(e0Var, c0168lS2, obj)) {
                f0Var.o(f0Var.E(e0Var, obj));
            }
        }
    }
}
