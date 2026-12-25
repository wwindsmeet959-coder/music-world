package Q2;

/* JADX INFO: loaded from: classes.dex */
public final class W extends b0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f2937i;

    public /* synthetic */ W(int i4, Object obj) {
        this.f2936h = i4;
        this.f2937i = obj;
    }

    @Override // Q2.b0
    public final boolean j() {
        switch (this.f2936h) {
        }
        return false;
    }

    @Override // Q2.b0
    public final void k(Throwable th) {
        switch (this.f2936h) {
            case 0:
                ((D2.c) this.f2937i).invoke(th);
                break;
            default:
                Object obj = f0.f2958d.get(i());
                boolean z3 = obj instanceof C0172p;
                c0 c0Var = (c0) this.f2937i;
                if (!z3) {
                    c0Var.resumeWith(AbstractC0180y.w(obj));
                } else {
                    c0Var.resumeWith(p064q2.a.b(((C0172p) obj).f2981a));
                }
                break;
        }
    }
}
