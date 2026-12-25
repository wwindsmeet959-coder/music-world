package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements ListenerSet.Event {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f6400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6401f;

    public /* synthetic */ h(AnalyticsListener.EventTime eventTime, int i4, int i5) {
        this.f6399d = i5;
        this.f6400e = eventTime;
        this.f6401f = i4;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f6399d) {
            case 0:
                analyticsListener.onTimelineChanged(this.f6400e, this.f6401f);
                break;
            case 1:
                analyticsListener.onPlaybackSuppressionReasonChanged(this.f6400e, this.f6401f);
                break;
            case 2:
                analyticsListener.onPlaybackStateChanged(this.f6400e, this.f6401f);
                break;
            case 3:
                DefaultAnalyticsCollector.lambda$onDrmSessionAcquired$64(this.f6400e, this.f6401f, analyticsListener);
                break;
            case 4:
                analyticsListener.onAudioSessionIdChanged(this.f6400e, this.f6401f);
                break;
            default:
                analyticsListener.onRepeatModeChanged(this.f6400e, this.f6401f);
                break;
        }
    }
}
