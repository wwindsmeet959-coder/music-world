package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0475q implements MediaControllerImplBase.RemoteSessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplBase f6917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6919g;

    public /* synthetic */ C0475q(MediaControllerImplBase mediaControllerImplBase, int i4, int i5, int i6) {
        this.f6916d = i6;
        this.f6917e = mediaControllerImplBase;
        this.f6918f = i4;
        this.f6919g = i5;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i4) {
        switch (this.f6916d) {
            case 0:
                this.f6917e.lambda$moveMediaItem$37(this.f6918f, this.f6919g, iMediaSession, i4);
                break;
            case 1:
                this.f6917e.lambda$removeMediaItems$35(this.f6918f, this.f6919g, iMediaSession, i4);
                break;
            default:
                this.f6917e.lambda$setDeviceVolume$53(this.f6918f, this.f6919g, iMediaSession, i4);
                break;
        }
    }
}
