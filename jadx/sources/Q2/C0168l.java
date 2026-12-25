package Q2;

/* JADX INFO: renamed from: Q2.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0168l extends b0 implements InterfaceC0167k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f0 f2973h;

    public C0168l(f0 f0Var) {
        this.f2973h = f0Var;
    }

    @Override // Q2.InterfaceC0167k
    public final boolean b(Throwable th) {
        return i().x(th);
    }

    @Override // Q2.b0
    public final boolean j() {
        return true;
    }

    @Override // Q2.b0
    public final void k(Throwable th) {
        this.f2973h.r(i());
    }
}
