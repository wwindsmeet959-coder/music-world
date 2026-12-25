package androidx.media3.session;

import android.content.Context;
import android.os.Bundle;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.session.legacy.MediaControllerCompat;
import androidx.media3.session.legacy.MediaSessionCompat;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: androidx.media3.session.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0443a implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f6817i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0443a(ConnectedControllersManager connectedControllersManager, ConnectedControllersManager.AsyncCommand asyncCommand, AtomicBoolean atomicBoolean, ConnectedControllersManager.ConnectedControllerRecord connectedControllerRecord, AtomicBoolean atomicBoolean2) {
        this.f6812d = 0;
        this.f6813e = connectedControllersManager;
        this.f6814f = asyncCommand;
        this.f6815g = atomicBoolean;
        this.f6817i = connectedControllerRecord;
        this.f6816h = atomicBoolean2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.session.SessionToken.a(android.content.Context, java.lang.String, androidx.media3.session.legacy.MediaSessionCompat$Token, androidx.media3.session.legacy.MediaControllerCompat, com.google.common.util.concurrent.G):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6812d) {
            case 0:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f6816h;
                ((ConnectedControllersManager) this.f6813e).lambda$flushCommandQueue$3((ConnectedControllersManager.AsyncCommand) this.f6814f, (AtomicBoolean) this.f6815g, (ConnectedControllersManager.ConnectedControllerRecord) this.f6817i, atomicBoolean);
                break;
            case 1:
                ArrayList arrayList = (ArrayList) this.f6816h;
                com.google.common.util.concurrent.G g4 = (com.google.common.util.concurrent.G) this.f6817i;
                ((MediaLibraryServiceLegacyStub) this.f6813e).lambda$createMediaItemsToBrowserItemsAsyncFunction$11((AtomicInteger) this.f6814f, (Z1.Y) this.f6815g, arrayList, g4);
                break;
            case 2:
                ConditionVariable conditionVariable = (ConditionVariable) this.f6817i;
                ((MediaLibraryServiceLegacyStub) this.f6813e).lambda$onGetRoot$0((AtomicReference) this.f6814f, (MediaSession.ControllerInfo) this.f6815g, (MediaLibraryService.LibraryParams) this.f6816h, conditionVariable);
                break;
            case 3:
                MediaController mediaController = (MediaController) this.f6817i;
                ((MediaNotificationManager) this.f6813e).lambda$onCustomAction$3((MediaSession) this.f6814f, (String) this.f6815g, (Bundle) this.f6816h, mediaController);
                break;
            default:
                MediaControllerCompat mediaControllerCompat = (MediaControllerCompat) this.f6816h;
                com.google.common.util.concurrent.G g5 = (com.google.common.util.concurrent.G) this.f6817i;
                SessionToken.lambda$createSessionToken$0((Context) this.f6813e, (String) this.f6814f, (MediaSessionCompat.Token) this.f6815g, mediaControllerCompat, g5);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0443a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i4) {
        this.f6812d = i4;
        this.f6813e = obj;
        this.f6814f = obj2;
        this.f6815g = obj3;
        this.f6816h = obj4;
        this.f6817i = obj5;
    }
}
