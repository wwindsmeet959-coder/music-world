package androidx.media3.common;

import androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements SimpleBasePlayer.PositionSupplier, SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f6332d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.common.SimpleBasePlayer.PositionSupplier.getConstant(long):androidx.media3.common.SimpleBasePlayer$PositionSupplier, androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic.getMaxCountEvictionFunction(long):androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic$SampleEvictionFunction] */
    public /* synthetic */ t(long j4) {
        this.f6332d = j4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.common.SimpleBasePlayer.PositionSupplier.a(long):long */
    @Override // androidx.media3.common.SimpleBasePlayer.PositionSupplier
    public long get() {
        return SimpleBasePlayer.PositionSupplier.lambda$getConstant$0(this.f6332d);
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic.b(long, java.util.Deque):boolean */
    @Override // androidx.media3.exoplayer.upstream.experimental.SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction
    public boolean shouldEvictSample(Deque deque) {
        return SlidingWeightedAverageBandwidthStatistic.lambda$getMaxCountEvictionFunction$0(this.f6332d, deque);
    }
}
