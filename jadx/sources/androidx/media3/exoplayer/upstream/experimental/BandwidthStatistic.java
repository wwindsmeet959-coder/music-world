package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface BandwidthStatistic {
    void addSample(long j4, long j5);

    long getBandwidthEstimate();

    void reset();
}
