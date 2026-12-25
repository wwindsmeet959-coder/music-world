package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f6422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f6423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f6424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f6425h;

    public /* synthetic */ n(AnalyticsListener.EventTime eventTime, String str, long j4, long j5, int i4) {
        this.f6421d = i4;
        this.f6422e = eventTime;
        this.f6423f = str;
        this.f6424g = j4;
        this.f6425h = j5;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        switch (this.f6421d) {
            case 0:
                String str = this.f6423f;
                long j4 = this.f6424g;
                DefaultAnalyticsCollector.lambda$onAudioDecoderInitialized$5(this.f6422e, str, j4, this.f6425h, (AnalyticsListener) obj);
                break;
            default:
                String str2 = this.f6423f;
                long j5 = this.f6424g;
                DefaultAnalyticsCollector.lambda$onVideoDecoderInitialized$17(this.f6422e, str2, j5, this.f6425h, (AnalyticsListener) obj);
                break;
        }
    }
}
