package androidx.media3.session;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S implements MediaControllerImplBase.RemoteSessionTask, MediaSessionStub.ControllerPlayerTask, MediaSessionStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f6780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6781f;

    public /* synthetic */ S(int i4, long j4, Object obj) {
        this.f6781f = obj;
        this.f6779d = i4;
        this.f6780e = j4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return MediaSessionStub.lambda$setMediaItemsWithStartIndex$32((Z1.Y) this.f6781f, this.f6779d, this.f6780e, mediaSessionImpl, controllerInfo, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i4) {
        ((MediaControllerImplBase) this.f6781f).lambda$seekTo$11(this.f6779d, this.f6780e, iMediaSession, i4);
    }

    @Override // androidx.media3.session.MediaSessionStub.ControllerPlayerTask
    public void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        ((MediaSessionStub) this.f6781f).lambda$seekToWithMediaItemIndex$23(this.f6779d, this.f6780e, playerWrapper, controllerInfo);
    }
}
