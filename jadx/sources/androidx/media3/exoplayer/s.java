package androidx.media3.exoplayer;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6561e;

    public /* synthetic */ s(int i4, int i5) {
        this.f6560d = i5;
        this.f6561e = i4;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f6560d) {
            case 0:
                ((Player.Listener) obj).onAudioSessionIdChanged(this.f6561e);
                break;
            default:
                ((Player.Listener) obj).onRepeatModeChanged(this.f6561e);
                break;
        }
    }
}
