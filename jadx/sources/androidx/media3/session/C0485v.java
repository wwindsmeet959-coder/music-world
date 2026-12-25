package androidx.media3.session;

import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: renamed from: androidx.media3.session.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0485v implements ListenerSet.Event, MediaSessionImpl.RemoteControllerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioAttributes f6951d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.session.MediaControllerImplBase.setAudioAttributes(androidx.media3.common.AudioAttributes, boolean):void, androidx.media3.session.MediaSessionImpl.PlayerListener.onAudioAttributesChanged(androidx.media3.common.AudioAttributes):void] */
    public /* synthetic */ C0485v(AudioAttributes audioAttributes) {
        this.f6951d = audioAttributes;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onAudioAttributesChanged(this.f6951d);
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        controllerCb.onAudioAttributesChanged(i4, this.f6951d);
    }
}
