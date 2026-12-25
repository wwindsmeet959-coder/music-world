package androidx.media3.common;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6282d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6285g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ e(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i4) {
        this.f6283e = i4;
        this.f6284f = positionInfo;
        this.f6285g = positionInfo2;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f6282d) {
            case 0:
                SimpleBasePlayer.lambda$updateStateAndInformListeners$33(this.f6283e, (Player.PositionInfo) this.f6284f, (Player.PositionInfo) this.f6285g, (Player.Listener) obj);
                break;
            default:
                ((AnalyticsListener) obj).onMediaItemTransition((AnalyticsListener.EventTime) this.f6284f, (MediaItem) this.f6285g, this.f6283e);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ e(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i4) {
        this.f6284f = eventTime;
        this.f6285g = mediaItem;
        this.f6283e = i4;
    }
}
