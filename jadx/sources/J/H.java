package J;

/* JADX INFO: loaded from: classes.dex */
public final class H implements A0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D2.c f1882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public I f1883e;

    public H(D2.c cVar) {
        this.f1882d = cVar;
    }

    @Override // J.A0
    public final void a() {
        this.f1883e = (I) this.f1882d.invoke(C0103d.f1997h);
    }

    @Override // J.A0
    public final void c() {
    }

    @Override // J.A0
    public final void d() {
        I i4 = this.f1883e;
        if (i4 != null) {
            i4.a();
        }
        this.f1883e = null;
    }
}
