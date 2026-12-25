package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import java.util.List;

/* JADX INFO: renamed from: androidx.media3.session.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0457h implements Consumer, MediaControllerImplBase.RemoteSessionTask, ListenerSet.Event, MediaSessionLegacyStub.SessionTask, com.google.common.util.concurrent.r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6863g;

    public /* synthetic */ C0457h(Object obj, Object obj2, Object obj3, int i4) {
        this.f6860d = i4;
        this.f6862f = obj;
        this.f6861e = obj2;
        this.f6863g = obj3;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f6860d) {
            case 0:
                ((MediaBrowserImplLegacy.AnonymousClass2) this.f6862f).lambda$onSearchResult$0((String) this.f6861e, (List) this.f6863g, (MediaBrowser.Listener) obj);
                break;
            case 1:
                ((MediaBrowserImplLegacy.SubscribeCallback) this.f6862f).lambda$onErrorInternal$0((String) this.f6861e, (Bundle) this.f6863g, (MediaBrowser.Listener) obj);
                break;
            default:
                ((MediaControllerImplLegacy.ControllerCompatCallback) this.f6862f).lambda$onSessionEvent$1((String) this.f6861e, (Bundle) this.f6863g, (MediaController.Listener) obj);
                break;
        }
    }

    @Override // com.google.common.util.concurrent.r
    public com.google.common.util.concurrent.A apply(Object obj) {
        switch (this.f6860d) {
            case 7:
                return MediaSessionStub.lambda$handleMediaItemsWithStartPositionWhenReady$8((MediaSessionImpl) this.f6862f, (MediaSession.ControllerInfo) this.f6861e, (MediaSessionStub.MediaItemsWithStartPositionPlayerTask) this.f6863g, (MediaSession.MediaItemsWithStartPosition) obj);
            default:
                return MediaSessionStub.lambda$handleMediaItemsWhenReady$5((MediaSessionImpl) this.f6862f, (MediaSession.ControllerInfo) this.f6861e, (MediaSessionStub.MediaItemPlayerTask) this.f6863g, (List) obj);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        MediaControllerImplLegacy.lambda$updateControllerInfo$8((MediaControllerImplLegacy.ControllerInfo) this.f6862f, (MediaControllerImplLegacy.ControllerInfo) this.f6861e, (Integer) this.f6863g, (Player.Listener) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i4) {
        switch (this.f6860d) {
            case 2:
                ((MediaControllerImplBase) this.f6862f).lambda$setRating$19((String) this.f6861e, (Rating) this.f6863g, iMediaSession, i4);
                break;
            default:
                ((MediaControllerImplBase) this.f6862f).lambda$sendCustomCommand$21((SessionCommand) this.f6861e, (Bundle) this.f6863g, iMediaSession, i4);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public void run(MediaSession.ControllerInfo controllerInfo) {
        ((MediaSessionLegacyStub) this.f6862f).lambda$onCustomAction$1((SessionCommand) this.f6861e, (Bundle) this.f6863g, controllerInfo);
    }
}
