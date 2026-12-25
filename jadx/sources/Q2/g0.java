package Q2;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends B {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p079u2.d f2962h;

    public g0(p079u2.i iVar, D2.e eVar) {
        super(iVar, false, 1);
        this.f2962h = p013d1.S.h(eVar, this, this);
    }

    @Override // Q2.f0
    public final void V() {
        try {
            V2.a.j(p064q2.y.f10150a, p013d1.S.m(this.f2962h));
        } catch (Throwable th) {
            resumeWith(p064q2.a.b(th));
            throw th;
        }
    }
}
