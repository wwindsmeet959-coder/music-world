package androidx.media3.session;

import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements ListenerSet.Event, MediaSessionImpl.RemoteControllerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PlaybackException f6704e;

    public /* synthetic */ F(int i4, PlaybackException playbackException) {
        this.f6703d = i4;
        this.f6704e = playbackException;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f6703d) {
            case 0:
                ((Player.Listener) obj).onPlayerErrorChanged(this.f6704e);
                break;
            case 1:
                ((Player.Listener) obj).onPlayerError(this.f6704e);
                break;
            case 2:
                ((Player.Listener) obj).onPlayerErrorChanged(this.f6704e);
                break;
            default:
                ((Player.Listener) obj).onPlayerError(this.f6704e);
                break;
        }
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        controllerCb.onPlayerError(i4, this.f6704e);
    }
}
