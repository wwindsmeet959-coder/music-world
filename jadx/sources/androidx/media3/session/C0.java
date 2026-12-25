package androidx.media3.session;

import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0 implements MediaSessionImpl.RemoteControllerTask, Consumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f6691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6692f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0(int i4, boolean z3) {
        this.f6690d = 0;
        this.f6692f = i4;
        this.f6691e = z3;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((PlayerWrapper) obj).setDeviceMuted(this.f6691e, this.f6692f);
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        switch (this.f6690d) {
            case 0:
                controllerCb.onDeviceVolumeChanged(i4, this.f6692f, this.f6691e);
                break;
            default:
                controllerCb.onPlayWhenReadyChanged(i4, this.f6691e, this.f6692f);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0(boolean z3, int i4, int i5) {
        this.f6690d = i5;
        this.f6691e = z3;
        this.f6692f = i4;
    }
}
