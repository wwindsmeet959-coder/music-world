package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0452e0 implements MediaControllerStub.ControllerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Z1.Y f6846f;

    public /* synthetic */ C0452e0(int i4, int i5, Z1.Y y3) {
        this.f6844d = i5;
        this.f6845e = i4;
        this.f6846f = y3;
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public final void run(MediaControllerImplBase mediaControllerImplBase) {
        switch (this.f6844d) {
            case 0:
                mediaControllerImplBase.onSetCustomLayout(this.f6845e, this.f6846f);
                break;
            default:
                mediaControllerImplBase.onSetMediaButtonPreferences(this.f6845e, this.f6846f);
                break;
        }
    }
}
