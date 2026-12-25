package Q2;

/* JADX INFO: loaded from: classes.dex */
public final class I extends J {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0164h f2916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ L f2917g;

    public I(L l4, long j4, C0164h c0164h) {
        this.f2917g = l4;
        this.f2918d = j4;
        this.f2919e = -1;
        this.f2916f = c0164h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2916f.B(this.f2917g);
    }

    @Override // Q2.J
    public final String toString() {
        return super.toString() + this.f2916f;
    }
}
