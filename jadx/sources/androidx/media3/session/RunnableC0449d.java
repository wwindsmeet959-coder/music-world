package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0449d implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSessionImpl f6838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MediaSession.ControllerInfo f6839f;

    public /* synthetic */ RunnableC0449d(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        this.f6837d = i4;
        this.f6838e = mediaSessionImpl;
        this.f6839f = controllerInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6837d) {
            case 0:
                ConnectedControllersManager.lambda$removeController$0(this.f6838e, this.f6839f);
                break;
            case 1:
                this.f6838e.lambda$applyMediaButtonKeyEvent$27(this.f6839f);
                break;
            case 2:
                this.f6838e.lambda$applyMediaButtonKeyEvent$28(this.f6839f);
                break;
            case 3:
                this.f6838e.lambda$applyMediaButtonKeyEvent$29(this.f6839f);
                break;
            case 4:
                this.f6838e.lambda$applyMediaButtonKeyEvent$30(this.f6839f);
                break;
            case 5:
                this.f6838e.lambda$applyMediaButtonKeyEvent$31(this.f6839f);
                break;
            case 6:
                this.f6838e.lambda$applyMediaButtonKeyEvent$32(this.f6839f);
                break;
            case 7:
                this.f6838e.lambda$applyMediaButtonKeyEvent$24(this.f6839f);
                break;
            case 8:
                this.f6838e.lambda$applyMediaButtonKeyEvent$25(this.f6839f);
                break;
            default:
                this.f6838e.lambda$applyMediaButtonKeyEvent$26(this.f6839f);
                break;
        }
    }
}
