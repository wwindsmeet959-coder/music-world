package androidx.media3.extractor.wav;

import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;

/* JADX INFO: loaded from: classes.dex */
final class WavSeekMap implements SeekMap {
    private final long blockCount;
    private final long durationUs;
    private final long firstBlockPosition;
    private final int framesPerBlock;
    private final WavFormat wavFormat;

    public WavSeekMap(WavFormat wavFormat, int i4, long j4, long j5) {
        this.wavFormat = wavFormat;
        this.framesPerBlock = i4;
        this.firstBlockPosition = j4;
        long j6 = (j5 - j4) / ((long) wavFormat.blockSize);
        this.blockCount = j6;
        this.durationUs = blockIndexToTimeUs(j6);
    }

    private long blockIndexToTimeUs(long j4) {
        return Util.scaleLargeTimestamp(j4 * ((long) this.framesPerBlock), 1000000L, this.wavFormat.frameRateHz);
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.durationUs;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j4) {
        long jConstrainValue = Util.constrainValue((((long) this.wavFormat.frameRateHz) * j4) / (((long) this.framesPerBlock) * 1000000), 0L, this.blockCount - 1);
        long j5 = (((long) this.wavFormat.blockSize) * jConstrainValue) + this.firstBlockPosition;
        long jBlockIndexToTimeUs = blockIndexToTimeUs(jConstrainValue);
        SeekPoint seekPoint = new SeekPoint(jBlockIndexToTimeUs, j5);
        if (jBlockIndexToTimeUs >= j4 || jConstrainValue == this.blockCount - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        long j6 = jConstrainValue + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(blockIndexToTimeUs(j6), (((long) this.wavFormat.blockSize) * j6) + this.firstBlockPosition));
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
