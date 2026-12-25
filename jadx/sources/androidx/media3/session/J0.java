package androidx.media3.session;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J0 implements MediaSessionStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f6732e;

    public /* synthetic */ J0(String str, int i4) {
        this.f6731d = i4;
        this.f6732e = str;
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        switch (this.f6731d) {
            case 0:
                return MediaSessionStub.lambda$unsubscribe$72(this.f6732e, (MediaLibrarySessionImpl) mediaSessionImpl, controllerInfo, i4);
            default:
                return MediaSessionStub.lambda$getItem$67(this.f6732e, (MediaLibrarySessionImpl) mediaSessionImpl, controllerInfo, i4);
        }
    }
}
