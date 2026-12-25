package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O implements Consumer, MediaSessionImpl.RemoteControllerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6759g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ O(int i4, SessionCommand sessionCommand, Bundle bundle, MediaControllerImplBase mediaControllerImplBase) {
        this.f6757e = mediaControllerImplBase;
        this.f6758f = sessionCommand;
        this.f6759g = bundle;
        this.f6756d = i4;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        SessionCommand sessionCommand = (SessionCommand) this.f6758f;
        Bundle bundle = (Bundle) this.f6759g;
        ((MediaControllerImplBase) this.f6757e).lambda$onCustomCommand$107(sessionCommand, bundle, this.f6756d, (MediaController.Listener) obj);
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        ((MediaLibrarySessionImpl) this.f6757e).lambda$notifyChildrenChanged$4((String) this.f6758f, this.f6756d, (MediaLibraryService.LibraryParams) this.f6759g, controllerCb, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ O(MediaLibrarySessionImpl mediaLibrarySessionImpl, String str, int i4, MediaLibraryService.LibraryParams libraryParams) {
        this.f6757e = mediaLibrarySessionImpl;
        this.f6758f = str;
        this.f6756d = i4;
        this.f6759g = libraryParams;
    }
}
