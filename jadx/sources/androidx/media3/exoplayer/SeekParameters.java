package androidx.media3.exoplayer;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class SeekParameters {
    public static final SeekParameters CLOSEST_SYNC;
    public static final SeekParameters DEFAULT;
    public static final SeekParameters EXACT;
    public static final SeekParameters NEXT_SYNC;
    public static final SeekParameters PREVIOUS_SYNC;
    public final long toleranceAfterUs;
    public final long toleranceBeforeUs;

    static {
        SeekParameters seekParameters = new SeekParameters(0L, 0L);
        EXACT = seekParameters;
        CLOSEST_SYNC = new SeekParameters(Long.MAX_VALUE, Long.MAX_VALUE);
        PREVIOUS_SYNC = new SeekParameters(Long.MAX_VALUE, 0L);
        NEXT_SYNC = new SeekParameters(0L, Long.MAX_VALUE);
        DEFAULT = seekParameters;
    }

    public SeekParameters(long j4, long j5) {
        Assertions.checkArgument(j4 >= 0);
        Assertions.checkArgument(j5 >= 0);
        this.toleranceBeforeUs = j4;
        this.toleranceAfterUs = j5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SeekParameters.class != obj.getClass()) {
            return false;
        }
        SeekParameters seekParameters = (SeekParameters) obj;
        return this.toleranceBeforeUs == seekParameters.toleranceBeforeUs && this.toleranceAfterUs == seekParameters.toleranceAfterUs;
    }

    public int hashCode() {
        return (((int) this.toleranceBeforeUs) * 31) + ((int) this.toleranceAfterUs);
    }

    public long resolveSeekPositionUs(long j4, long j5, long j6) {
        long j7 = this.toleranceBeforeUs;
        if (j7 == 0 && this.toleranceAfterUs == 0) {
            return j4;
        }
        long jSubtractWithOverflowDefault = Util.subtractWithOverflowDefault(j4, j7, Long.MIN_VALUE);
        long jAddWithOverflowDefault = Util.addWithOverflowDefault(j4, this.toleranceAfterUs, Long.MAX_VALUE);
        boolean z3 = false;
        boolean z4 = jSubtractWithOverflowDefault <= j5 && j5 <= jAddWithOverflowDefault;
        if (jSubtractWithOverflowDefault <= j6 && j6 <= jAddWithOverflowDefault) {
            z3 = true;
        }
        if (z4 && z3) {
            return Math.abs(j5 - j4) <= Math.abs(j6 - j4) ? j5 : j6;
        }
        if (z4) {
            return j5;
        }
        return z3 ? j6 : jSubtractWithOverflowDefault;
    }
}
