package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f6556e;

    public /* synthetic */ p(boolean z3, int i4) {
        this.f6555d = i4;
        this.f6556e = z3;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f6555d) {
            case 0:
                ((Player.Listener) obj).onSkipSilenceEnabledChanged(this.f6556e);
                break;
            case 1:
                ((Player.Listener) obj).onShuffleModeEnabledChanged(this.f6556e);
                break;
            default:
                ((Player.Listener) obj).onSkipSilenceEnabledChanged(this.f6556e);
                break;
        }
    }
}
