package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0484u0 implements MediaSessionImpl.RemoteControllerTask, MediaSessionStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Z1.Y f6950e;

    public /* synthetic */ C0484u0(int i4, Z1.Y y3) {
        this.f6949d = i4;
        this.f6950e = y3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        switch (this.f6949d) {
            case 4:
                return MediaSessionStub.lambda$replaceMediaItems$48(this.f6950e, mediaSessionImpl, controllerInfo, i4);
            case 5:
                return MediaSessionStub.lambda$addMediaItemsWithIndex$40(this.f6950e, mediaSessionImpl, controllerInfo, i4);
            default:
                return MediaSessionStub.lambda$addMediaItems$38(this.f6950e, mediaSessionImpl, controllerInfo, i4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        switch (this.f6949d) {
            case 0:
                controllerCb.setMediaButtonPreferences(i4, this.f6950e);
                break;
            case 1:
                controllerCb.setMediaButtonPreferences(i4, this.f6950e);
                break;
            case 2:
                controllerCb.setCustomLayout(i4, this.f6950e);
                break;
            default:
                controllerCb.setCustomLayout(i4, this.f6950e);
                break;
        }
    }
}
