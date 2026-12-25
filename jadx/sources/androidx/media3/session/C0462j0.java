package androidx.media3.session;

import android.os.Bundle;

/* JADX INFO: renamed from: androidx.media3.session.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0462j0 implements MediaControllerStub.ControllerTask, MediaSessionImpl.RemoteControllerTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f6877e;

    public /* synthetic */ C0462j0(int i4, Bundle bundle) {
        this.f6876d = i4;
        this.f6877e = bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        mediaControllerImplBase.onExtrasChanged(this.f6877e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        switch (this.f6876d) {
            case 1:
                controllerCb.onSessionExtrasChanged(i4, this.f6877e);
                break;
            case 2:
                controllerCb.onSessionExtrasChanged(i4, this.f6877e);
                break;
            default:
                controllerCb.onSessionExtrasChanged(i4, this.f6877e);
                break;
        }
    }
}
