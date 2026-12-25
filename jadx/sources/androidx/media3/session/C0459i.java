package androidx.media3.session;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.legacy.MediaDescriptionCompat;

/* JADX INFO: renamed from: androidx.media3.session.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0459i implements Consumer, MediaControllerImplBase.RemoteSessionTask, ListenerSet.Event, MediaControllerStub.ControllerTask, MediaSessionImpl.RemoteControllerTask, MediaSessionLegacyStub.SessionTask, MediaSessionStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6869f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0459i(Object obj, Object obj2, int i4) {
        this.f6867d = i4;
        this.f6868e = obj;
        this.f6869f = obj2;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f6867d) {
            case 0:
                ((MediaBrowserImplLegacy.AnonymousClass2) this.f6868e).lambda$onError$1((String) this.f6869f, (MediaBrowser.Listener) obj);
                break;
            case 6:
                ((MediaControllerImplBase) this.f6868e).lambda$onExtrasChanged$115((Bundle) this.f6869f, (MediaController.Listener) obj);
                break;
            case 7:
                ((MediaControllerImplBase) this.f6868e).lambda$onSetSessionActivity$116((PendingIntent) this.f6869f, (MediaController.Listener) obj);
                break;
            case 8:
                ((MediaControllerImplBase) this.f6868e).lambda$onError$117((SessionError) this.f6869f, (MediaController.Listener) obj);
                break;
            case 9:
                ((MediaControllerImplBase) this.f6868e).lambda$onAvailableCommandsChangedFromSession$109((SessionCommands) this.f6869f, (MediaController.Listener) obj);
                break;
            case 11:
                ((MediaControllerImplLegacy.ControllerCompatCallback) this.f6868e).lambda$onExtrasChanged$2((Bundle) this.f6869f, (MediaController.Listener) obj);
                break;
            case 16:
                ((MediaSessionStub) this.f6868e).lambda$setTrackSelectionParameters$65((TrackSelectionParameters) this.f6869f, (PlayerWrapper) obj);
                break;
            default:
                ((MediaSessionStub) this.f6868e).lambda$playForControllerInfo$19((MediaSession.ControllerInfo) this.f6869f, (PlayerWrapper) obj);
                break;
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        Player.Listener listener = (Player.Listener) obj;
        switch (this.f6867d) {
            case 5:
                MediaControllerImplBase.lambda$notifyPlayerInfoListenersWithReasons$79((MediaItem) this.f6868e, (Integer) this.f6869f, listener);
                break;
            default:
                MediaControllerImplLegacy.lambda$updateControllerInfo$9((MediaControllerImplLegacy.ControllerInfo) this.f6868e, (Integer) this.f6869f, listener);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        switch (this.f6867d) {
            case 18:
                return MediaSessionStub.lambda$setRatingWithMediaId$25((String) this.f6869f, (Rating) this.f6868e, mediaSessionImpl, controllerInfo, i4);
            case 19:
                return MediaSessionStub.lambda$handleMediaItemsWithStartPositionWhenReady$9((MediaSessionStub.SessionTask) this.f6868e, (MediaSessionStub.MediaItemsWithStartPositionPlayerTask) this.f6869f, mediaSessionImpl, controllerInfo, i4);
            default:
                return MediaSessionStub.lambda$handleMediaItemsWhenReady$6((MediaSessionStub.SessionTask) this.f6868e, (MediaSessionStub.MediaItemPlayerTask) this.f6869f, mediaSessionImpl, controllerInfo, i4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0459i(String str, Rating rating) {
        this.f6867d = 18;
        this.f6869f = str;
        this.f6868e = rating;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i4) {
        switch (this.f6867d) {
            case 1:
                ((MediaControllerImplBase) this.f6868e).lambda$setTrackSelectionParameters$75((TrackSelectionParameters) this.f6869f, iMediaSession, i4);
                break;
            case 2:
                ((MediaControllerImplBase) this.f6868e).lambda$setRating$20((Rating) this.f6869f, iMediaSession, i4);
                break;
            case 3:
                ((MediaControllerImplBase) this.f6868e).lambda$setPlaybackParameters$15((PlaybackParameters) this.f6869f, iMediaSession, i4);
                break;
            default:
                ((MediaControllerImplBase) this.f6868e).lambda$setPlaylistMetadata$28((MediaMetadata) this.f6869f, iMediaSession, i4);
                break;
        }
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        mediaControllerImplBase.onPlayerInfoChanged((PlayerInfo) this.f6868e, (PlayerInfo.BundlingExclusions) this.f6869f);
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        controllerCb.onPlayerChanged(i4, (PlayerWrapper) this.f6868e, (PlayerWrapper) this.f6869f);
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public void run(MediaSession.ControllerInfo controllerInfo) {
        switch (this.f6867d) {
            case 14:
                ((MediaSessionLegacyStub) this.f6868e).lambda$onSetRating$16((Rating) this.f6869f, controllerInfo);
                break;
            default:
                ((MediaSessionLegacyStub) this.f6868e).lambda$onRemoveQueueItem$19((MediaDescriptionCompat) this.f6869f, controllerInfo);
                break;
        }
    }
}
