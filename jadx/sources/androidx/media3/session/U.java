package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements ListenerSet.Event, MediaSessionImpl.RemoteControllerTask, Consumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f6792e;

    public /* synthetic */ U(float f4, int i4) {
        this.f6791d = i4;
        this.f6792e = f4;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f6791d) {
            case 2:
                ((PlayerWrapper) obj).setPlaybackSpeed(this.f6792e);
                break;
            default:
                ((PlayerWrapper) obj).setVolume(this.f6792e);
                break;
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onVolumeChanged(this.f6792e);
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        controllerCb.onVolumeChanged(i4, this.f6792e);
    }
}
