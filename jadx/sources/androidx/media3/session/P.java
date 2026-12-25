package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.Player;
import androidx.media3.session.legacy.MediaDescriptionCompat;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements MediaControllerImplBase.RemoteSessionTask, MediaControllerStub.ControllerTask, MediaNotification.Provider.Callback, MediaSessionImpl.RemoteControllerTask, MediaSessionLegacyStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6762f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ P(int i4, SessionCommand sessionCommand, Bundle bundle) {
        this.f6760d = i4;
        this.f6761e = sessionCommand;
        this.f6762f = bundle;
    }

    @Override // androidx.media3.session.MediaNotification.Provider.Callback
    public void onNotificationChanged(MediaNotification mediaNotification) {
        ((MediaNotificationManager) this.f6761e).lambda$updateNotification$5(this.f6760d, (MediaSession) this.f6762f, mediaNotification);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i4) {
        ((MediaControllerImplBase) this.f6761e).lambda$addMediaItems$33(this.f6760d, (List) this.f6762f, iMediaSession, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ P(Object obj, int i4, Object obj2) {
        this.f6761e = obj;
        this.f6760d = i4;
        this.f6762f = obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        mediaControllerImplBase.onCustomCommand(this.f6760d, (SessionCommand) this.f6761e, (Bundle) this.f6762f);
    }

    public /* synthetic */ P(Object obj, Object obj2, int i4) {
        this.f6761e = obj;
        this.f6762f = obj2;
        this.f6760d = i4;
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        controllerCb.onPositionDiscontinuity(i4, (Player.PositionInfo) this.f6761e, (Player.PositionInfo) this.f6762f, this.f6760d);
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public void run(MediaSession.ControllerInfo controllerInfo) {
        ((MediaSessionLegacyStub) this.f6761e).lambda$handleOnAddQueueItem$26((MediaDescriptionCompat) this.f6762f, this.f6760d, controllerInfo);
    }
}
