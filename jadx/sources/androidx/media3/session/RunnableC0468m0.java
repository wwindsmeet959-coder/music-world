package androidx.media3.session;

import android.view.KeyEvent;
import androidx.media3.common.MediaItem;

/* JADX INFO: renamed from: androidx.media3.session.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0468m0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6895g;

    public /* synthetic */ RunnableC0468m0(Object obj, Object obj2, Object obj3, int i4) {
        this.f6892d = i4;
        this.f6893e = obj;
        this.f6894f = obj2;
        this.f6895g = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6892d) {
            case 0:
                ((MediaLibraryServiceLegacyStub) this.f6893e).lambda$onUnsubscribe$2((MediaSession.ControllerInfo) this.f6894f, (String) this.f6895g);
                break;
            case 1:
                MediaLibraryServiceLegacyStub.lambda$createMediaItemToBrowserItemAsyncFunction$14((com.google.common.util.concurrent.A) this.f6893e, (com.google.common.util.concurrent.G) this.f6894f, (MediaItem) this.f6895g);
                break;
            case 2:
                ((MediaLibrarySessionImpl) this.f6893e).lambda$onUnsubscribeOnHandler$3((MediaSession.ControllerInfo) this.f6894f, (String) this.f6895g);
                break;
            case 3:
                ((MediaSessionImpl.MediaPlayPauseKeyHandler) this.f6893e).lambda$setPendingPlayPauseTask$0((MediaSession.ControllerInfo) this.f6894f, (KeyEvent) this.f6895g);
                break;
            case 4:
                ((MediaSessionService) this.f6893e).lambda$addSession$0((MediaNotificationManager) this.f6894f, (MediaSession) this.f6895g);
                break;
            default:
                MediaSessionStub.lambda$handleMediaItemsWithStartPositionWhenReady$7((MediaSessionImpl) this.f6893e, (MediaSessionStub.MediaItemsWithStartPositionPlayerTask) this.f6894f, (MediaSession.MediaItemsWithStartPosition) this.f6895g);
                break;
        }
    }
}
