package androidx.media3.session;

import android.app.PendingIntent;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;

/* JADX INFO: renamed from: androidx.media3.session.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0458h0 implements MediaControllerStub.ControllerTask, MediaSessionImpl.RemoteControllerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6866f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0458h0(int i4, Object obj, int i5) {
        this.f6864d = i5;
        this.f6865e = i4;
        this.f6866f = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        switch (this.f6864d) {
            case 0:
                mediaControllerImplBase.onError(this.f6865e, (SessionError) this.f6866f);
                break;
            default:
                mediaControllerImplBase.onSetSessionActivity(this.f6865e, (PendingIntent) this.f6866f);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0458h0(Object obj, int i4, int i5) {
        this.f6864d = i5;
        this.f6866f = obj;
        this.f6865e = i4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        switch (this.f6864d) {
            case 2:
                MediaSessionImpl.PlayerListener.lambda$onPlaybackStateChanged$4(this.f6865e, (PlayerWrapper) this.f6866f, controllerCb, i4);
                break;
            case 3:
                controllerCb.onTimelineChanged(i4, (Timeline) this.f6866f, this.f6865e);
                break;
            default:
                controllerCb.onMediaItemTransition(i4, (MediaItem) this.f6866f, this.f6865e);
                break;
        }
    }
}
