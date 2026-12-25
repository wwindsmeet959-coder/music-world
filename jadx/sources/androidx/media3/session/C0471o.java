package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: renamed from: androidx.media3.session.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0471o implements ListenerSet.Event, Consumer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6903f;

    public /* synthetic */ C0471o(int i4, int i5, int i6) {
        this.f6901d = i6;
        this.f6902e = i4;
        this.f6903f = i5;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        PlayerWrapper playerWrapper = (PlayerWrapper) obj;
        switch (this.f6901d) {
            case 1:
                playerWrapper.setDeviceVolume(this.f6902e, this.f6903f);
                break;
            default:
                playerWrapper.moveMediaItem(this.f6902e, this.f6903f);
                break;
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((Player.Listener) obj).onSurfaceSizeChanged(this.f6902e, this.f6903f);
    }
}
