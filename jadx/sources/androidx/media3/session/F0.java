package androidx.media3.session;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSessionLegacyStub f6706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PlayerWrapper f6707f;

    public /* synthetic */ F0(MediaSessionLegacyStub mediaSessionLegacyStub, PlayerWrapper playerWrapper, int i4) {
        this.f6705d = i4;
        this.f6706e = mediaSessionLegacyStub;
        this.f6707f = playerWrapper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6705d) {
            case 0:
                this.f6706e.lambda$updateLegacySessionPlaybackStateAndQueue$24(this.f6707f);
                break;
            default:
                this.f6706e.lambda$updateLegacySessionPlaybackState$23(this.f6707f);
                break;
        }
    }
}
