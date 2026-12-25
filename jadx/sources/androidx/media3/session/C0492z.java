package androidx.media3.session;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: renamed from: androidx.media3.session.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0492z implements ListenerSet.Event, MediaSessionImpl.RemoteControllerTask, Consumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PlaybackParameters f6974e;

    public /* synthetic */ C0492z(int i4, PlaybackParameters playbackParameters) {
        this.f6973d = i4;
        this.f6974e = playbackParameters;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((PlayerWrapper) obj).setPlaybackParameters(this.f6974e);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f6973d) {
            case 0:
                ((Player.Listener) obj).onPlaybackParametersChanged(this.f6974e);
                break;
            default:
                ((Player.Listener) obj).onPlaybackParametersChanged(this.f6974e);
                break;
        }
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        controllerCb.onPlaybackParametersChanged(i4, this.f6974e);
    }
}
