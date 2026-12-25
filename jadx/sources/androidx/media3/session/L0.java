package androidx.media3.session;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L0 implements MediaSessionStub.ControllerPlayerTask, MediaSessionStub.MediaItemPlayerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSessionStub f6745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6746f;

    public /* synthetic */ L0(MediaSessionStub mediaSessionStub, int i4, int i5) {
        this.f6744d = i5;
        this.f6745e = mediaSessionStub;
        this.f6746f = i4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaSessionStub.ControllerPlayerTask
    public void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        switch (this.f6744d) {
            case 0:
                this.f6745e.lambda$seekToDefaultPositionWithMediaItemIndex$21(this.f6746f, playerWrapper, controllerInfo);
                break;
            default:
                this.f6745e.lambda$removeMediaItem$42(this.f6746f, playerWrapper, controllerInfo);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaSessionStub.MediaItemPlayerTask
    public void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo, List list) {
        switch (this.f6744d) {
            case 1:
                this.f6745e.lambda$addMediaItemWithIndex$37(this.f6746f, playerWrapper, controllerInfo, list);
                break;
            case 2:
                this.f6745e.lambda$replaceMediaItem$47(this.f6746f, playerWrapper, controllerInfo, list);
                break;
            default:
                this.f6745e.lambda$addMediaItemsWithIndex$41(this.f6746f, playerWrapper, controllerInfo, list);
                break;
        }
    }
}
