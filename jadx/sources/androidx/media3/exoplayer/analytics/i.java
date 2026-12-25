package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f6403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f6405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f6406h;

    public /* synthetic */ i(AnalyticsListener.EventTime eventTime, int i4, long j4, long j5, int i5) {
        this.f6402d = i5;
        this.f6403e = eventTime;
        this.f6404f = i4;
        this.f6405g = j4;
        this.f6406h = j5;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f6402d) {
            case 0:
                ((AnalyticsListener) obj).onBandwidthEstimate(this.f6403e, this.f6404f, this.f6405g, this.f6406h);
                break;
            default:
                ((AnalyticsListener) obj).onAudioUnderrun(this.f6403e, this.f6404f, this.f6405g, this.f6406h);
                break;
        }
    }
}
