package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: renamed from: androidx.media3.session.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0469n implements MediaControllerImplBase.RemoteSessionTask, ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplBase f6897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6898f;

    public /* synthetic */ C0469n(MediaControllerImplBase mediaControllerImplBase, int i4, int i5) {
        this.f6896d = i5;
        this.f6897e = mediaControllerImplBase;
        this.f6898f = i4;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        Player.Listener listener = (Player.Listener) obj;
        switch (this.f6896d) {
            case 3:
                this.f6897e.lambda$setDeviceVolume$52(this.f6898f, listener);
                break;
            case 4:
                this.f6897e.lambda$decreaseDeviceVolume$60(this.f6898f, listener);
                break;
            case 5:
            case 8:
            default:
                this.f6897e.lambda$increaseDeviceVolume$58(this.f6898f, listener);
                break;
            case 6:
                this.f6897e.lambda$decreaseDeviceVolume$62(this.f6898f, listener);
                break;
            case 7:
                this.f6897e.lambda$setDeviceVolume$54(this.f6898f, listener);
                break;
            case 9:
                this.f6897e.lambda$increaseDeviceVolume$56(this.f6898f, listener);
                break;
        }
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i4) {
        switch (this.f6896d) {
            case 0:
                this.f6897e.lambda$seekToDefaultPosition$9(this.f6898f, iMediaSession, i4);
                break;
            case 1:
                this.f6897e.lambda$setRepeatMode$45(this.f6898f, iMediaSession, i4);
                break;
            case 2:
                this.f6897e.lambda$setDeviceVolume$51(this.f6898f, iMediaSession, i4);
                break;
            case 3:
            case 4:
            case 6:
            case 7:
            default:
                this.f6897e.lambda$increaseDeviceVolume$57(this.f6898f, iMediaSession, i4);
                break;
            case 5:
                this.f6897e.lambda$decreaseDeviceVolume$61(this.f6898f, iMediaSession, i4);
                break;
            case 8:
                this.f6897e.lambda$removeMediaItem$34(this.f6898f, iMediaSession, i4);
                break;
        }
    }
}
