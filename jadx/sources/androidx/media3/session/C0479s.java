package androidx.media3.session;

import androidx.media3.common.FlagSet;
import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: renamed from: androidx.media3.session.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0479s implements MediaControllerImplBase.RemoteSessionTask, ListenerSet.IterationFinishedEvent, ListenerSet.Event, Consumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplBase f6935e;

    public /* synthetic */ C0479s(MediaControllerImplBase mediaControllerImplBase, int i4) {
        this.f6934d = i4;
        this.f6935e = mediaControllerImplBase;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f6934d) {
            case 20:
                this.f6935e.lambda$onAvailableCommandsChangedFromSession$110((MediaController.Listener) obj);
                break;
            default:
                this.f6935e.lambda$onAvailableCommandsChangedFromPlayer$112((MediaController.Listener) obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f6934d) {
            case 19:
                this.f6935e.lambda$onAvailableCommandsChangedFromSession$108((Player.Listener) obj);
                break;
            default:
                this.f6935e.lambda$onAvailableCommandsChangedFromPlayer$111((Player.Listener) obj);
                break;
        }
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i4) {
        switch (this.f6934d) {
            case 0:
                this.f6935e.lambda$seekToNextMediaItem$42(iMediaSession, i4);
                break;
            case 1:
                this.f6935e.lambda$decreaseDeviceVolume$59(iMediaSession, i4);
                break;
            case 2:
                this.f6935e.lambda$setVideoTextureView$73(iMediaSession, i4);
                break;
            case 3:
                this.f6935e.lambda$setVideoTextureView$74(iMediaSession, i4);
                break;
            case 4:
                this.f6935e.lambda$clearVideoSurface$69(iMediaSession, i4);
                break;
            case 5:
                this.f6935e.lambda$seekForward$13(iMediaSession, i4);
                break;
            case 6:
                this.f6935e.lambda$setVideoSurfaceHolder$72(iMediaSession, i4);
                break;
            case 7:
                this.f6935e.lambda$seekToDefaultPosition$8(iMediaSession, i4);
                break;
            case 8:
                this.f6935e.lambda$seekToPreviousMediaItem$41(iMediaSession, i4);
                break;
            case 9:
                this.f6935e.lambda$seekToPrevious$43(iMediaSession, i4);
                break;
            case 10:
                this.f6935e.lambda$seekToNext$44(iMediaSession, i4);
                break;
            case 11:
                this.f6935e.lambda$clearMediaItems$36(iMediaSession, i4);
                break;
            case 12:
            default:
                this.f6935e.lambda$prepare$7(iMediaSession, i4);
                break;
            case 13:
                this.f6935e.lambda$seekBack$12(iMediaSession, i4);
                break;
            case 14:
                this.f6935e.lambda$pause$6(iMediaSession, i4);
                break;
            case 15:
                this.f6935e.lambda$increaseDeviceVolume$55(iMediaSession, i4);
                break;
            case 16:
                this.f6935e.lambda$play$5(iMediaSession, i4);
                break;
            case 17:
                this.f6935e.lambda$stop$2(iMediaSession, i4);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        this.f6935e.lambda$new$0((Player.Listener) obj, flagSet);
    }
}
