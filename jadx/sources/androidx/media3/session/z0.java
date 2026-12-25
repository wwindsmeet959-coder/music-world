package androidx.media3.session;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z0 implements MediaSessionImpl.RemoteControllerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SessionError f6976e;

    public /* synthetic */ z0(int i4, SessionError sessionError) {
        this.f6975d = i4;
        this.f6976e = sessionError;
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public final void run(MediaSession.ControllerCb controllerCb, int i4) {
        switch (this.f6975d) {
            case 0:
                controllerCb.onError(i4, this.f6976e);
                break;
            case 1:
                controllerCb.onError(i4, this.f6976e);
                break;
            default:
                controllerCb.onError(i4, this.f6976e);
                break;
        }
    }
}
