package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0444a0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplLegacy f6819e;

    public /* synthetic */ RunnableC0444a0(MediaControllerImplLegacy mediaControllerImplLegacy, int i4) {
        this.f6818d = i4;
        this.f6819e = mediaControllerImplLegacy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6818d) {
            case 0:
                this.f6819e.lambda$connectToSession$2();
                break;
            default:
                this.f6819e.lambda$connectToService$3();
                break;
        }
    }
}
