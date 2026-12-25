package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f6418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f6420g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ m(AnalyticsListener.EventTime eventTime, int i4, int i5, boolean z3) {
        this.f6417d = i5;
        this.f6418e = eventTime;
        this.f6420g = z3;
        this.f6419f = i4;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f6417d) {
            case 0:
                analyticsListener.onPlayerStateChanged(this.f6418e, this.f6420g, this.f6419f);
                break;
            case 1:
                analyticsListener.onDeviceVolumeChanged(this.f6418e, this.f6419f, this.f6420g);
                break;
            default:
                analyticsListener.onPlayWhenReadyChanged(this.f6418e, this.f6420g, this.f6419f);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ m(AnalyticsListener.EventTime eventTime, int i4, boolean z3) {
        this.f6417d = 1;
        this.f6418e = eventTime;
        this.f6419f = i4;
        this.f6420g = z3;
    }
}
