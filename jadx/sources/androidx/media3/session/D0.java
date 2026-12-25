package androidx.media3.session;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D0 implements MediaSessionLegacyStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSessionLegacyStub f6697e;

    public /* synthetic */ D0(MediaSessionLegacyStub mediaSessionLegacyStub, int i4) {
        this.f6696d = i4;
        this.f6697e = mediaSessionLegacyStub;
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public final void run(MediaSession.ControllerInfo controllerInfo) {
        switch (this.f6696d) {
            case 0:
                this.f6697e.lambda$onFastForward$14(controllerInfo);
                break;
            case 1:
                this.f6697e.lambda$handleMediaPlayPauseOnHandler$2(controllerInfo);
                break;
            case 2:
                this.f6697e.lambda$onSkipToPrevious$10(controllerInfo);
                break;
            case 3:
                this.f6697e.lambda$onSkipToPrevious$11(controllerInfo);
                break;
            case 4:
                this.f6697e.lambda$onRewind$15(controllerInfo);
                break;
            case 5:
                this.f6697e.lambda$onPrepare$3(controllerInfo);
                break;
            case 6:
                this.f6697e.lambda$onStop$6(controllerInfo);
                break;
            case 7:
                this.f6697e.lambda$onSkipToNext$8(controllerInfo);
                break;
            case 8:
                this.f6697e.lambda$onSkipToNext$9(controllerInfo);
                break;
            case 9:
                this.f6697e.lambda$onPlay$4(controllerInfo);
                break;
            default:
                this.f6697e.lambda$onPause$5(controllerInfo);
                break;
        }
    }
}
