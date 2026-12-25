package androidx.media3.session;

import android.view.Surface;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Rating;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Consumer;

/* JADX INFO: renamed from: androidx.media3.session.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0450d0 implements MediaControllerStub.ControllerTask, MediaSessionImpl.RemoteControllerTask, MediaSessionStub.SessionTask, Consumer, MediaSessionStub.ControllerPlayerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6841e;

    public /* synthetic */ C0450d0(int i4, Object obj) {
        this.f6840d = i4;
        this.f6841e = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f6840d) {
            case 7:
                ((PlayerWrapper) obj).setVideoSurface((Surface) this.f6841e);
                break;
            default:
                ((MediaController) this.f6841e).lambda$release$0((MediaController.Listener) obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        switch (this.f6840d) {
            case 6:
                return MediaSessionStub.lambda$setRating$26((Rating) this.f6841e, mediaSessionImpl, controllerInfo, i4);
            case 7:
            default:
                return MediaSessionStub.lambda$sendSessionResultSuccess$1((MediaSessionStub.ControllerPlayerTask) this.f6841e, mediaSessionImpl, controllerInfo, i4);
            case 8:
                return MediaSessionStub.lambda$getLibraryRoot$66((MediaLibraryService.LibraryParams) this.f6841e, (MediaLibrarySessionImpl) mediaSessionImpl, controllerInfo, i4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        switch (this.f6840d) {
            case 0:
                mediaControllerImplBase.onConnected((ConnectionState) this.f6841e);
                break;
            default:
                mediaControllerImplBase.notifyPeriodicSessionPositionInfoChanged((SessionPositionInfo) this.f6841e);
                break;
        }
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        switch (this.f6840d) {
            case 2:
                ((MediaSessionImpl) this.f6841e).lambda$handleAvailablePlayerCommandsChanged$23(controllerCb, i4);
                break;
            case 3:
                controllerCb.onDeviceInfoChanged(i4, (DeviceInfo) this.f6841e);
                break;
            case 4:
                controllerCb.onTracksChanged(i4, (Tracks) this.f6841e);
                break;
            default:
                controllerCb.onVideoSizeChanged(i4, (VideoSize) this.f6841e);
                break;
        }
    }

    @Override // androidx.media3.session.MediaSessionStub.ControllerPlayerTask
    public void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        ((Consumer) this.f6841e).accept(playerWrapper);
    }
}
