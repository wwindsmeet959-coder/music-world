package androidx.media3.session;

import androidx.media3.common.MediaItem;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements MediaControllerImplBase.RemoteSessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplBase f6688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MediaItem f6689f;

    public /* synthetic */ C(MediaControllerImplBase mediaControllerImplBase, MediaItem mediaItem, int i4) {
        this.f6687d = i4;
        this.f6688e = mediaControllerImplBase;
        this.f6689f = mediaItem;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i4) {
        switch (this.f6687d) {
            case 0:
                this.f6688e.lambda$setMediaItem$22(this.f6689f, iMediaSession, i4);
                break;
            default:
                this.f6688e.lambda$addMediaItem$30(this.f6689f, iMediaSession, i4);
                break;
        }
    }
}
