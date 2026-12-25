package androidx.media3.exoplayer.analytics;

import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements ListenerSet.Event, SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f6388f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ d(long j4, Clock clock) {
        this.f6386d = 4;
        this.f6388f = j4;
        this.f6387e = clock;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f6386d) {
            case 0:
                analyticsListener.onSeekForwardIncrementChanged((AnalyticsListener.EventTime) this.f6387e, this.f6388f);
                break;
            case 1:
                analyticsListener.onAudioPositionAdvancing((AnalyticsListener.EventTime) this.f6387e, this.f6388f);
                break;
            case 2:
                analyticsListener.onSeekBackIncrementChanged((AnalyticsListener.EventTime) this.f6387e, this.f6388f);
                break;
            default:
                analyticsListener.onMaxSeekToPreviousPositionChanged((AnalyticsListener.EventTime) this.f6387e, this.f6388f);
                break;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction
    public boolean shouldEvictSample(Deque deque) {
        return SlidingWeightedAverageBandwidthStatistic.lambda$getAgeBasedEvictionFunction$1(this.f6388f, (Clock) this.f6387e, deque);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ d(AnalyticsListener.EventTime eventTime, long j4, int i4) {
        this.f6386d = i4;
        this.f6387e = eventTime;
        this.f6388f = j4;
    }
}
