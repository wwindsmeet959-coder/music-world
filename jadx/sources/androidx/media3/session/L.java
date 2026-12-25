package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements ListenerSet.Event, MediaSessionImpl.RemoteControllerTask, Consumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f6743e;

    public /* synthetic */ L(boolean z3, int i4) {
        this.f6742d = i4;
        this.f6743e = z3;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f6742d) {
            case 4:
                ((PlayerWrapper) obj).setPlayWhenReady(this.f6743e);
                break;
            case 5:
                ((PlayerWrapper) obj).setDeviceMuted(this.f6743e);
                break;
            default:
                ((PlayerWrapper) obj).setShuffleModeEnabled(this.f6743e);
                break;
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onShuffleModeEnabledChanged(this.f6743e);
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        switch (this.f6742d) {
            case 1:
                controllerCb.onIsLoadingChanged(i4, this.f6743e);
                break;
            case 2:
                controllerCb.onShuffleModeEnabledChanged(i4, this.f6743e);
                break;
            default:
                controllerCb.onIsPlayingChanged(i4, this.f6743e);
                break;
        }
    }
}
