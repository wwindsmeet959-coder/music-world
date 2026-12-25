package androidx.media3.extractor;

import androidx.media3.common.C;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class ConstantBitrateSeekMap implements SeekMap {
    private final boolean allowSeeksIfLengthUnknown;
    private final int bitrate;
    private final long dataSize;
    private final long durationUs;
    private final long firstFrameBytePosition;
    private final int frameSize;
    private final long inputLength;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ConstantBitrateSeekMap(long j4, long j5, int i4, int i5) {
        this(j4, j5, i4, i5, false);
    }

    private long getFramePositionForTimeUs(long j4) {
        long j5 = (j4 * ((long) this.bitrate)) / 8000000;
        int i4 = this.frameSize;
        long jMin = (j5 / ((long) i4)) * ((long) i4);
        long j6 = this.dataSize;
        if (j6 != -1) {
            jMin = Math.min(jMin, j6 - ((long) i4));
        }
        return this.firstFrameBytePosition + Math.max(jMin, 0L);
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.durationUs;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j4) {
        if (this.dataSize == -1 && !this.allowSeeksIfLengthUnknown) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.firstFrameBytePosition));
        }
        long framePositionForTimeUs = getFramePositionForTimeUs(j4);
        long timeUsAtPosition = getTimeUsAtPosition(framePositionForTimeUs);
        SeekPoint seekPoint = new SeekPoint(timeUsAtPosition, framePositionForTimeUs);
        if (this.dataSize != -1 && timeUsAtPosition < j4) {
            int i4 = this.frameSize;
            if (((long) i4) + framePositionForTimeUs < this.inputLength) {
                long j5 = framePositionForTimeUs + ((long) i4);
                return new SeekMap.SeekPoints(seekPoint, new SeekPoint(getTimeUsAtPosition(j5), j5));
            }
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public long getTimeUsAtPosition(long j4) {
        return getTimeUsAtPosition(j4, this.firstFrameBytePosition, this.bitrate);
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return this.dataSize != -1 || this.allowSeeksIfLengthUnknown;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ConstantBitrateSeekMap(long j4, long j5, int i4, int i5, boolean z3) {
        this.inputLength = j4;
        this.firstFrameBytePosition = j5;
        this.frameSize = i5 == -1 ? 1 : i5;
        this.bitrate = i4;
        this.allowSeeksIfLengthUnknown = z3;
        if (j4 == -1) {
            this.dataSize = -1L;
            this.durationUs = C.TIME_UNSET;
        } else {
            this.dataSize = j4 - j5;
            this.durationUs = getTimeUsAtPosition(j4, j5, i4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private static long getTimeUsAtPosition(long j4, long j5, int i4) {
        return (Math.max(0L, j4 - j5) * 8000000) / ((long) i4);
    }
}
