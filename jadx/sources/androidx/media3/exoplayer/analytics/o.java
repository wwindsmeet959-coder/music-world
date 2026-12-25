package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6426d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f6427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f6428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6429g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ o(AnalyticsListener.EventTime eventTime, int i4, long j4) {
        this.f6427e = eventTime;
        this.f6429g = i4;
        this.f6428f = j4;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f6426d) {
            case 0:
                analyticsListener.onDroppedVideoFrames(this.f6427e, this.f6429g, this.f6428f);
                break;
            default:
                analyticsListener.onVideoFrameProcessingOffset(this.f6427e, this.f6428f, this.f6429g);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ o(AnalyticsListener.EventTime eventTime, long j4, int i4) {
        this.f6427e = eventTime;
        this.f6428f = j4;
        this.f6429g = i4;
    }
}
