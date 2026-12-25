package androidx.media3.session;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E0 implements MediaSessionLegacyStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSessionLegacyStub f6701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f6702f;

    public /* synthetic */ E0(MediaSessionLegacyStub mediaSessionLegacyStub, long j4, int i4) {
        this.f6700d = i4;
        this.f6701e = mediaSessionLegacyStub;
        this.f6702f = j4;
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public final void run(MediaSession.ControllerInfo controllerInfo) {
        switch (this.f6700d) {
            case 0:
                this.f6701e.lambda$onSkipToQueueItem$13(this.f6702f, controllerInfo);
                break;
            default:
                this.f6701e.lambda$onSeekTo$7(this.f6702f, controllerInfo);
                break;
        }
    }
}
