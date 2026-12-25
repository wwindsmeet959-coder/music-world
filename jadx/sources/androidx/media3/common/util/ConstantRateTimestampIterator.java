package androidx.media3.common.util;

import androidx.media3.common.C;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class ConstantRateTimestampIterator implements TimestampIterator {
    private final long endPositionUs;
    private final float frameRate;
    private int framesAdded;
    private final double framesDurationUs;
    private final long startPositionUs;
    private final int totalNumberOfFramesToAdd;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ConstantRateTimestampIterator(long j4, float f4) {
        this(0L, j4, f4);
    }

    private long getTimestampUsAfter(int i4) {
        long jRound = Math.round(this.framesDurationUs * ((double) i4)) + this.startPositionUs;
        Assertions.checkState(jRound >= 0);
        return jRound;
    }

    @Override // androidx.media3.common.util.TimestampIterator
    public long getLastTimestampUs() {
        int i4 = this.totalNumberOfFramesToAdd;
        return i4 == 0 ? C.TIME_UNSET : getTimestampUsAfter(i4 - 1);
    }

    @Override // androidx.media3.common.util.TimestampIterator
    public boolean hasNext() {
        return this.framesAdded < this.totalNumberOfFramesToAdd;
    }

    @Override // androidx.media3.common.util.TimestampIterator
    public long next() {
        Assertions.checkState(hasNext());
        int i4 = this.framesAdded;
        this.framesAdded = i4 + 1;
        return getTimestampUsAfter(i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ConstantRateTimestampIterator(long j4, long j5, float f4) {
        boolean z3 = false;
        Assertions.checkArgument(j5 > 0);
        Assertions.checkArgument(f4 > 0.0f);
        if (0 <= j4 && j4 < j5) {
            z3 = true;
        }
        Assertions.checkArgument(z3);
        this.startPositionUs = j4;
        this.endPositionUs = j5;
        this.frameRate = f4;
        this.totalNumberOfFramesToAdd = Math.round(((j5 - j4) / 1000000.0f) * f4);
        this.framesDurationUs = 1000000.0f / f4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: copyOf()Landroidx/media3/common/util/TimestampIterator; */
    @Override // androidx.media3.common.util.TimestampIterator
    public ConstantRateTimestampIterator copyOf() {
        return new ConstantRateTimestampIterator(this.startPositionUs, this.endPositionUs, this.frameRate);
    }
}
