package androidx.media3.session;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G0 implements MediaSessionLegacyStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSessionLegacyStub f6712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6713f;

    public /* synthetic */ G0(MediaSessionLegacyStub mediaSessionLegacyStub, int i4, int i5) {
        this.f6711d = i5;
        this.f6712e = mediaSessionLegacyStub;
        this.f6713f = i4;
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public final void run(MediaSession.ControllerInfo controllerInfo) {
        switch (this.f6711d) {
            case 0:
                this.f6712e.lambda$onSetRepeatMode$17(this.f6713f, controllerInfo);
                break;
            default:
                this.f6712e.lambda$onSetShuffleMode$18(this.f6713f, controllerInfo);
                break;
        }
    }
}
