package androidx.media3.session;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K0 implements MediaSessionStub.SessionTask, MediaControllerImplBase.RemoteSessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6741h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ K0(MediaControllerImplBase mediaControllerImplBase, List list, int i4, int i5) {
        this.f6737d = 2;
        this.f6738e = mediaControllerImplBase;
        this.f6741h = list;
        this.f6739f = i4;
        this.f6740g = i5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        switch (this.f6737d) {
            case 0:
                MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) mediaSessionImpl;
                return MediaSessionStub.lambda$getChildren$68((String) this.f6738e, this.f6739f, this.f6740g, (MediaLibraryService.LibraryParams) this.f6741h, mediaLibrarySessionImpl, controllerInfo, i4);
            default:
                MediaLibrarySessionImpl mediaLibrarySessionImpl2 = (MediaLibrarySessionImpl) mediaSessionImpl;
                return MediaSessionStub.lambda$getSearchResult$70((String) this.f6738e, this.f6739f, this.f6740g, (MediaLibraryService.LibraryParams) this.f6741h, mediaLibrarySessionImpl2, controllerInfo, i4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ K0(String str, int i4, int i5, MediaLibraryService.LibraryParams libraryParams, int i6) {
        this.f6737d = i6;
        this.f6738e = str;
        this.f6739f = i4;
        this.f6740g = i5;
        this.f6741h = libraryParams;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i4) {
        ((MediaControllerImplBase) this.f6738e).lambda$replaceMediaItems$40((List) this.f6741h, this.f6739f, this.f6740g, iMediaSession, i4);
    }
}
