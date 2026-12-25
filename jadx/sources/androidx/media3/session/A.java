package androidx.media3.session;

import androidx.media3.common.MediaItem;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements MediaControllerImplBase.RemoteSessionTask, MediaSessionStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f6677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6678e;

    public /* synthetic */ A(Object obj, long j4) {
        this.f6678e = obj;
        this.f6677d = j4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return MediaSessionStub.lambda$setMediaItemWithStartPosition$29((MediaItem) this.f6678e, this.f6677d, mediaSessionImpl, controllerInfo, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i4) {
        ((MediaControllerImplBase) this.f6678e).lambda$seekTo$10(this.f6677d, iMediaSession, i4);
    }
}
