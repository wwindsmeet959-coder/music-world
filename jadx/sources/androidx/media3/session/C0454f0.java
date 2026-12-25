package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0454f0 implements MediaControllerStub.ControllerTask, MediaSessionImpl.RemoteControllerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f6851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MediaLibraryService.LibraryParams f6853g;

    public /* synthetic */ C0454f0(int i4, String str, int i5, MediaLibraryService.LibraryParams libraryParams) {
        this.f6850d = i5;
        this.f6851e = str;
        this.f6852f = i4;
        this.f6853g = libraryParams;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        MediaBrowserImplBase mediaBrowserImplBase = (MediaBrowserImplBase) mediaControllerImplBase;
        switch (this.f6850d) {
            case 0:
                mediaBrowserImplBase.notifySearchResultChanged(this.f6851e, this.f6852f, this.f6853g);
                break;
            default:
                mediaBrowserImplBase.notifyChildrenChanged(this.f6851e, this.f6852f, this.f6853g);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        controllerCb.onSearchResultChanged(i4, this.f6851e, this.f6852f, this.f6853g);
    }
}
