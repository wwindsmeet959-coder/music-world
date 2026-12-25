package androidx.media3.session;

import androidx.media3.common.Player;

/* JADX INFO: renamed from: androidx.media3.session.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0460i0 implements MediaControllerStub.ControllerTask, MediaSessionImpl.RemoteControllerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SessionCommands f6870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Player.Commands f6871e;

    public /* synthetic */ C0460i0(SessionCommands sessionCommands, Player.Commands commands) {
        this.f6870d = sessionCommands;
        this.f6871e = commands;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        mediaControllerImplBase.onAvailableCommandsChangedFromSession(this.f6870d, this.f6871e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        controllerCb.onAvailableCommandsChangedFromSession(i4, this.f6870d, this.f6871e);
    }
}
