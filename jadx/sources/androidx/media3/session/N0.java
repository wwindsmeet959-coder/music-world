package androidx.media3.session;

import androidx.media3.common.MediaItem;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N0 implements MediaSessionStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaItem f6755e;

    public /* synthetic */ N0(MediaItem mediaItem, int i4) {
        this.f6754d = i4;
        this.f6755e = mediaItem;
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        switch (this.f6754d) {
            case 0:
                return MediaSessionStub.lambda$addMediaItemWithIndex$36(this.f6755e, mediaSessionImpl, controllerInfo, i4);
            case 1:
                return MediaSessionStub.lambda$replaceMediaItem$46(this.f6755e, mediaSessionImpl, controllerInfo, i4);
            default:
                return MediaSessionStub.lambda$addMediaItem$34(this.f6755e, mediaSessionImpl, controllerInfo, i4);
        }
    }
}
