package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: androidx.media3.session.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0447c implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6833h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0447c(ConnectedControllersManager connectedControllersManager, AtomicBoolean atomicBoolean, ConnectedControllersManager.ConnectedControllerRecord connectedControllerRecord, AtomicBoolean atomicBoolean2) {
        this.f6829d = 0;
        this.f6830e = connectedControllersManager;
        this.f6831f = atomicBoolean;
        this.f6833h = connectedControllerRecord;
        this.f6832g = atomicBoolean2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.MediaSessionServiceLegacyStub.a(androidx.media3.session.MediaSessionServiceLegacyStub, java.util.concurrent.atomic.AtomicReference, androidx.media3.session.MediaSession$ControllerInfo, androidx.media3.common.util.ConditionVariable):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6829d) {
            case 0:
                ((ConnectedControllersManager) this.f6830e).lambda$flushCommandQueue$2((AtomicBoolean) this.f6831f, (ConnectedControllersManager.ConnectedControllerRecord) this.f6833h, (AtomicBoolean) this.f6832g);
                break;
            case 1:
                ((MediaLibraryServiceLegacyStub) this.f6830e).lambda$onSubscribe$1((MediaSession.ControllerInfo) this.f6831f, (Bundle) this.f6832g, (String) this.f6833h);
                break;
            case 2:
                ((MediaLibraryServiceLegacyStub) this.f6830e).lambda$onLoadItem$4((MediaSession.ControllerInfo) this.f6831f, (MediaBrowserServiceCompat.Result) this.f6832g, (String) this.f6833h);
                break;
            case 3:
                ((MediaLibrarySessionImpl) this.f6830e).lambda$onSubscribeOnHandler$2((com.google.common.util.concurrent.A) this.f6831f, (MediaSession.ControllerInfo) this.f6832g, (String) this.f6833h);
                break;
            case 4:
                ((MediaNotificationManager) this.f6830e).lambda$onCustomAction$2((MediaController) this.f6831f, (String) this.f6832g, (Bundle) this.f6833h);
                break;
            case 5:
                ((MediaNotificationManager) this.f6830e).lambda$addSession$1((com.google.common.util.concurrent.A) this.f6831f, (MediaNotificationManager.MediaControllerListener) this.f6832g, (MediaSession) this.f6833h);
                break;
            case 6:
                ArrayList arrayList = (ArrayList) this.f6833h;
                ((MediaSessionLegacyStub.ControllerLegacyCbForBroadcast) this.f6830e).lambda$updateQueue$0((AtomicInteger) this.f6831f, (List) this.f6832g, arrayList);
                break;
            case 7:
                ConditionVariable conditionVariable = (ConditionVariable) this.f6833h;
                ((MediaSessionServiceLegacyStub) this.f6830e).lambda$onGetRoot$0((AtomicReference) this.f6831f, (MediaSession.ControllerInfo) this.f6832g, conditionVariable);
                break;
            case 8:
                MediaSessionStub.lambda$handleSessionTaskWhenReady$16((MediaSessionImpl) this.f6830e, (com.google.common.util.concurrent.G) this.f6831f, (Consumer) this.f6832g, (com.google.common.util.concurrent.A) this.f6833h);
                break;
            case 9:
                ((MediaSessionStub) this.f6830e).lambda$connect$17((MediaSession.ControllerInfo) this.f6831f, (MediaSessionImpl) this.f6832g, (IMediaController) this.f6833h);
                break;
            default:
                MediaSessionStub.lambda$handleMediaItemsWhenReady$4((MediaSessionImpl) this.f6830e, (MediaSessionStub.MediaItemPlayerTask) this.f6831f, (MediaSession.ControllerInfo) this.f6832g, (List) this.f6833h);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0447c(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f6829d = i4;
        this.f6830e = obj;
        this.f6831f = obj2;
        this.f6832g = obj3;
        this.f6833h = obj4;
    }
}
