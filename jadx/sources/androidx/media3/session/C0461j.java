package androidx.media3.session;

import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.media3.common.util.Consumer;
import java.util.List;

/* JADX INFO: renamed from: androidx.media3.session.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0461j implements Consumer, MediaSessionLegacyStub.SessionTask, com.google.common.util.concurrent.r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6875g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0461j(MediaLibraryService.MediaLibrarySession mediaLibrarySession, MediaSession.ControllerInfo controllerInfo, String str, MediaLibraryService.LibraryParams libraryParams) {
        this.f6872d = controllerInfo;
        this.f6874f = mediaLibrarySession;
        this.f6873e = str;
        this.f6875g = libraryParams;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        String str = (String) this.f6873e;
        List list = (List) this.f6874f;
        ((MediaBrowserImplLegacy.SubscribeCallback) this.f6872d).lambda$onChildrenLoadedInternal$1(str, list, (MediaLibraryService.LibraryParams) this.f6875g, (MediaBrowser.Listener) obj);
    }

    @Override // com.google.common.util.concurrent.r
    public com.google.common.util.concurrent.A apply(Object obj) {
        MediaLibraryService.MediaLibrarySession mediaLibrarySession = (MediaLibraryService.MediaLibrarySession) this.f6874f;
        String str = (String) this.f6873e;
        return MediaLibraryService.MediaLibrarySession.Callback.lambda$onSubscribe$0((MediaSession.ControllerInfo) this.f6872d, mediaLibrarySession, str, (MediaLibraryService.LibraryParams) this.f6875g, (LibraryResult) obj);
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public void run(MediaSession.ControllerInfo controllerInfo) {
        ((MediaSessionLegacyStub) this.f6872d).lambda$onCommand$0((SessionCommand) this.f6873e, (Bundle) this.f6874f, (ResultReceiver) this.f6875g, controllerInfo);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0461j(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f6872d = obj;
        this.f6873e = obj2;
        this.f6874f = obj3;
        this.f6875g = obj4;
    }
}
