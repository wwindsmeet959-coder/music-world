package androidx.media3.session;

import androidx.media3.common.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B0 implements MediaSessionImpl.RemoteControllerTask, Consumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f6686e;

    public /* synthetic */ B0(long j4, int i4) {
        this.f6685d = i4;
        this.f6686e = j4;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        ((PlayerWrapper) obj).seekTo(this.f6686e);
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public void run(MediaSession.ControllerCb controllerCb, int i4) {
        switch (this.f6685d) {
            case 0:
                controllerCb.onSeekForwardIncrementChanged(i4, this.f6686e);
                break;
            default:
                controllerCb.onSeekBackIncrementChanged(i4, this.f6686e);
                break;
        }
    }
}
