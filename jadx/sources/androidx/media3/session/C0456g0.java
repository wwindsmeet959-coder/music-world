package androidx.media3.session;

import androidx.media3.common.Player;

/* JADX INFO: renamed from: androidx.media3.session.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0456g0 implements MediaControllerStub.ControllerTask, MediaSessionImpl.RemoteControllerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Player.Commands f6859d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.session.MediaControllerStub.onAvailableCommandsChangedFromPlayer(int, android.os.Bundle):void, androidx.media3.session.MediaSessionImpl.handleAvailablePlayerCommandsChanged(androidx.media3.common.Player$Commands):void] */
    public /* synthetic */ C0456g0(Player.Commands commands) {
        this.f6859d = commands;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        mediaControllerImplBase.onAvailableCommandsChangedFromPlayer(this.f6859d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        controllerCb.onAvailableCommandsChangedFromPlayer(i4, this.f6859d);
    }
}
