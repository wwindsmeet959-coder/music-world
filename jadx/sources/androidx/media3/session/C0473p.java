package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: renamed from: androidx.media3.session.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0473p implements MediaControllerImplBase.RemoteSessionTask, ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplBase f6910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f6911f;

    public /* synthetic */ C0473p(MediaControllerImplBase mediaControllerImplBase, boolean z3, int i4) {
        this.f6909d = i4;
        this.f6910e = mediaControllerImplBase;
        this.f6911f = z3;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        Player.Listener listener = (Player.Listener) obj;
        switch (this.f6909d) {
            case 1:
                this.f6910e.lambda$setDeviceMuted$66(this.f6911f, listener);
                break;
            default:
                this.f6910e.lambda$setDeviceMuted$64(this.f6911f, listener);
                break;
        }
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i4) {
        switch (this.f6909d) {
            case 0:
                this.f6910e.lambda$setPlayWhenReady$14(this.f6911f, iMediaSession, i4);
                break;
            case 1:
            default:
                this.f6910e.lambda$setDeviceMuted$63(this.f6911f, iMediaSession, i4);
                break;
            case 2:
                this.f6910e.lambda$setShuffleModeEnabled$47(this.f6911f, iMediaSession, i4);
                break;
        }
    }
}
