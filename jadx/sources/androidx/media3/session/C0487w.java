package androidx.media3.session;

import androidx.media3.common.MediaItem;

/* JADX INFO: renamed from: androidx.media3.session.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0487w implements MediaControllerImplBase.RemoteSessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplBase f6957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MediaItem f6959g;

    public /* synthetic */ C0487w(MediaControllerImplBase mediaControllerImplBase, int i4, MediaItem mediaItem, int i5) {
        this.f6956d = i5;
        this.f6957e = mediaControllerImplBase;
        this.f6958f = i4;
        this.f6959g = mediaItem;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i4) {
        switch (this.f6956d) {
            case 0:
                this.f6957e.lambda$replaceMediaItem$39(this.f6958f, this.f6959g, iMediaSession, i4);
                break;
            default:
                this.f6957e.lambda$addMediaItem$31(this.f6958f, this.f6959g, iMediaSession, i4);
                break;
        }
    }
}
