package androidx.media3.session;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U0 implements MediaSessionStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f6794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MediaLibraryService.LibraryParams f6795f;

    public /* synthetic */ U0(String str, int i4, MediaLibraryService.LibraryParams libraryParams) {
        this.f6793d = i4;
        this.f6794e = str;
        this.f6795f = libraryParams;
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) mediaSessionImpl;
        switch (this.f6793d) {
            case 0:
                return MediaSessionStub.lambda$subscribe$71(this.f6794e, this.f6795f, mediaLibrarySessionImpl, controllerInfo, i4);
            default:
                return MediaSessionStub.lambda$search$69(this.f6794e, this.f6795f, mediaLibrarySessionImpl, controllerInfo, i4);
        }
    }
}
