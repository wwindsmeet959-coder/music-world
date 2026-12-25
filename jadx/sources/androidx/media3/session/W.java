package androidx.media3.session;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements MediaControllerImplBase.RemoteSessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplBase.SurfaceCallback f6803e;

    public /* synthetic */ W(MediaControllerImplBase.SurfaceCallback surfaceCallback, int i4) {
        this.f6802d = i4;
        this.f6803e = surfaceCallback;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i4) {
        switch (this.f6802d) {
            case 0:
                this.f6803e.lambda$surfaceCreated$0(iMediaSession, i4);
                break;
            case 1:
                this.f6803e.lambda$surfaceDestroyed$1(iMediaSession, i4);
                break;
            case 2:
                this.f6803e.lambda$onSurfaceTextureAvailable$2(iMediaSession, i4);
                break;
            default:
                this.f6803e.lambda$onSurfaceTextureDestroyed$3(iMediaSession, i4);
                break;
        }
    }
}
