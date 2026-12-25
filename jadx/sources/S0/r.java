package S0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D2.a f3124e;

    public /* synthetic */ r(D2.a aVar, int i4) {
        this.f3123d = i4;
        this.f3124e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3123d) {
            case 0:
                this.f3124e.a();
                break;
            default:
                this.f3124e.a();
                break;
        }
    }
}
