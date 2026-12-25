package androidx.media3.session;

import android.os.Bundle;

/* JADX INFO: renamed from: androidx.media3.session.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0490x0 implements MediaSessionImpl.RemoteControllerTask, MediaSessionStub.SessionTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SessionCommand f6966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f6967f;

    public /* synthetic */ C0490x0(int i4, SessionCommand sessionCommand, Bundle bundle) {
        this.f6965d = i4;
        this.f6966e = sessionCommand;
        this.f6967f = bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i4) {
        return MediaSessionStub.lambda$onCustomCommand$24(this.f6966e, this.f6967f, mediaSessionImpl, controllerInfo, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        switch (this.f6965d) {
            case 0:
                controllerCb.sendCustomCommand(i4, this.f6966e, this.f6967f);
                break;
            default:
                controllerCb.sendCustomCommand(i4, this.f6966e, this.f6967f);
                break;
        }
    }
}
