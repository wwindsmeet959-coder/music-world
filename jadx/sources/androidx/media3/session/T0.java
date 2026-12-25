package androidx.media3.session;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T0 implements MediaSessionStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSessionStub.SessionTask f6790e;

    public /* synthetic */ T0(MediaSessionStub.SessionTask sessionTask, int i4) {
        this.f6789d = i4;
        this.f6790e = sessionTask;
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        switch (this.f6789d) {
            case 0:
                return MediaSessionStub.lambda$sendLibraryResultWhenReady$11(this.f6790e, (MediaLibrarySessionImpl) mediaSessionImpl, controllerInfo, i4);
            default:
                return MediaSessionStub.lambda$sendSessionResultWhenReady$3(this.f6790e, mediaSessionImpl, controllerInfo, i4);
        }
    }
}
