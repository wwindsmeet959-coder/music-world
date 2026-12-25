package androidx.media3.common.util;

import androidx.media3.common.C;
import androidx.media3.common.audio.SpeedProvider;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class SpeedProviderUtil {
    private SpeedProviderUtil() {
    }

    public static long getDurationAfterSpeedProviderApplied(SpeedProvider speedProvider, long j4) {
        long j5 = 0;
        double dMin = 0.0d;
        while (j5 < j4) {
            long nextSpeedChangeTimeUs = speedProvider.getNextSpeedChangeTimeUs(j5);
            if (nextSpeedChangeTimeUs == C.TIME_UNSET) {
                nextSpeedChangeTimeUs = Long.MAX_VALUE;
            }
            dMin += (Math.min(nextSpeedChangeTimeUs, j4) - j5) / ((double) speedProvider.getSpeed(j5));
            j5 = nextSpeedChangeTimeUs;
        }
        return Math.round(dMin);
    }
}
