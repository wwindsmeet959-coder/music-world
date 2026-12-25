package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0488w0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSessionImpl f6961e;

    public /* synthetic */ RunnableC0488w0(MediaSessionImpl mediaSessionImpl, int i4) {
        this.f6960d = i4;
        this.f6961e = mediaSessionImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6960d) {
            case 0:
                this.f6961e.lambda$release$2();
                break;
            case 1:
                this.f6961e.lambda$onNotificationRefreshRequired$19();
                break;
            case 2:
                this.f6961e.notifyPeriodicSessionPositionInfoChangesOnHandler();
                break;
            default:
                this.f6961e.schedulePeriodicSessionPositionInfoChanges();
                break;
        }
    }
}
