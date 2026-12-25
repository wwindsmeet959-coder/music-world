package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f6390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f6391f;

    public /* synthetic */ e(AnalyticsListener.EventTime eventTime, int i4, boolean z3) {
        this.f6389d = i4;
        this.f6390e = eventTime;
        this.f6391f = z3;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f6389d) {
            case 0:
                DefaultAnalyticsCollector.lambda$onIsLoadingChanged$35(this.f6390e, this.f6391f, analyticsListener);
                break;
            case 1:
                analyticsListener.onSkipSilenceEnabledChanged(this.f6390e, this.f6391f);
                break;
            case 2:
                analyticsListener.onIsPlayingChanged(this.f6390e, this.f6391f);
                break;
            default:
                analyticsListener.onShuffleModeChanged(this.f6390e, this.f6391f);
                break;
        }
    }
}
