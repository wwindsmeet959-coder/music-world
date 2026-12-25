package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: renamed from: androidx.media3.session.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0483u implements ListenerSet.Event, MediaSessionImpl.RemoteControllerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TrackSelectionParameters f6948d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.session.MediaControllerImplBase.setTrackSelectionParameters(androidx.media3.common.TrackSelectionParameters):void, androidx.media3.session.MediaSessionImpl.PlayerListener.onTrackSelectionParametersChanged(androidx.media3.common.TrackSelectionParameters):void] */
    public /* synthetic */ C0483u(TrackSelectionParameters trackSelectionParameters) {
        this.f6948d = trackSelectionParameters;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onTrackSelectionParametersChanged(this.f6948d);
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        controllerCb.onTrackSelectionParametersChanged(i4, this.f6948d);
    }
}
