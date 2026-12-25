package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0486v0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6952d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSessionImpl f6953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MediaSession.ControllerInfo f6954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Runnable f6955g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0486v0(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, Runnable runnable) {
        this.f6953e = mediaSessionImpl;
        this.f6954f = controllerInfo;
        this.f6955g = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6952d) {
            case 0:
                this.f6953e.lambda$applyMediaButtonKeyEvent$33(this.f6955g, this.f6954f);
                break;
            default:
                this.f6953e.lambda$callWithControllerForCurrentRequestSet$3(this.f6954f, this.f6955g);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0486v0(MediaSessionImpl mediaSessionImpl, Runnable runnable, MediaSession.ControllerInfo controllerInfo) {
        this.f6953e = mediaSessionImpl;
        this.f6955g = runnable;
        this.f6954f = controllerInfo;
    }
}
