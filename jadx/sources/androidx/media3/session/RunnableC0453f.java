package androidx.media3.session;

import android.content.Intent;
import android.os.ResultReceiver;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.legacy.MediaSessionCompat;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.media3.session.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0453f implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6849f;

    public /* synthetic */ RunnableC0453f(Object obj, Object obj2, int i4) {
        this.f6847d = i4;
        this.f6848e = obj;
        this.f6849f = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6847d) {
            case 0:
                ((MediaControllerHolder) this.f6848e).setController((MediaBrowser) this.f6849f);
                break;
            case 1:
                ((MediaControllerImplLegacy) this.f6848e).lambda$connectToSession$1((MediaSessionCompat.Token) this.f6849f);
                break;
            case 2:
                MediaControllerStub.lambda$dispatchControllerTaskOnHandler$16((MediaControllerImplBase) this.f6848e, (MediaControllerStub.ControllerTask) this.f6849f);
                break;
            case 3:
                MediaLibraryServiceLegacyStub.lambda$createMediaItemsToBrowserItemsAsyncFunction$10((com.google.common.util.concurrent.G) this.f6848e, (ArrayList) this.f6849f);
                break;
            case 4:
                MediaLibraryServiceLegacyStub.lambda$createMediaItemToBrowserItemAsyncFunction$13((com.google.common.util.concurrent.G) this.f6848e, (com.google.common.util.concurrent.A) this.f6849f);
                break;
            case 5:
                ((MediaLibraryServiceLegacyStub.BrowserLegacyCb) this.f6848e).lambda$onSearchResultChanged$0((ArrayList) this.f6849f);
                break;
            case 6:
                ((MediaSessionImpl) this.f6848e).lambda$onPlayRequested$20((com.google.common.util.concurrent.G) this.f6849f);
                break;
            case 7:
                ((MediaSessionImpl) this.f6848e).setPlayerInternal(null, (PlayerWrapper) this.f6849f);
                break;
            case 8:
                MediaSessionLegacyStub.lambda$dispatchSessionTaskWithPlayerCommand$20((MediaSessionLegacyStub.SessionTask) this.f6848e, (MediaSession.ControllerInfo) this.f6849f);
                break;
            case 9:
                MediaSessionLegacyStub.lambda$sendCustomCommandResultWhenReady$27((com.google.common.util.concurrent.A) this.f6848e, (ResultReceiver) this.f6849f);
                break;
            case 10:
                MediaSessionService.lambda$onStartCommand$2((MediaSessionImpl) this.f6848e, (Intent) this.f6849f);
                break;
            case 11:
                MediaSessionService.lambda$removeSession$1((MediaNotificationManager) this.f6848e, (MediaSession) this.f6849f);
                break;
            case 12:
                ((MediaSessionStub) this.f6848e).lambda$release$18((IMediaController) this.f6849f);
                break;
            case 13:
                ((MediaSessionStub) this.f6848e).lambda$flushCommandQueue$64((MediaSession.ControllerInfo) this.f6849f);
                break;
            default:
                ((Consumer) this.f6848e).accept((MediaBrowser.Listener) this.f6849f);
                break;
        }
    }
}
