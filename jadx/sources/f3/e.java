package f3;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7910c;

    public e(N1.h hVar, boolean z3) {
        super(hVar);
        this.f7910c = z3;
    }

    @Override // f3.d
    public final void k(String str) {
        E2.l.e("value", str);
        if (this.f7910c) {
            super.k(str);
        } else {
            i(str);
        }
    }
}
