package androidx.media3.extractor.mp3;

import androidx.media3.common.C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;

/* JADX INFO: loaded from: classes.dex */
final class XingSeeker implements Seeker {
    private static final String TAG = "XingSeeker";
    private final int bitrate;
    private final long dataEndPosition;
    private final long dataSize;
    private final long dataStartPosition;
    private final long durationUs;
    private final long[] tableOfContents;
    private final int xingFrameSize;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private XingSeeker(long j4, int i4, long j5, int i5) {
        this(j4, i4, j5, i5, -1L, null);
    }

    public static XingSeeker create(XingFrame xingFrame, long j4) {
        long[] jArr;
        long jComputeDurationUs = xingFrame.computeDurationUs();
        if (jComputeDurationUs == C.TIME_UNSET) {
            return null;
        }
        long j5 = xingFrame.dataSize;
        if (j5 == -1 || (jArr = xingFrame.tableOfContents) == null) {
            MpegAudioUtil.Header header = xingFrame.header;
            return new XingSeeker(j4, header.frameSize, jComputeDurationUs, header.bitrate);
        }
        MpegAudioUtil.Header header2 = xingFrame.header;
        return new XingSeeker(j4, header2.frameSize, jComputeDurationUs, header2.bitrate, j5, jArr);
    }

    private long getTimeUsForTableIndex(int i4) {
        return (this.durationUs * ((long) i4)) / 100;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public int getAverageBitrate() {
        return this.bitrate;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getDataEndPosition() {
        return this.dataEndPosition;
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.durationUs;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j4) {
        if (!isSeekable()) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.dataStartPosition + ((long) this.xingFrameSize)));
        }
        long jConstrainValue = Util.constrainValue(j4, 0L, this.durationUs);
        double d4 = (jConstrainValue * 100.0d) / this.durationUs;
        double d5 = 0.0d;
        if (d4 > 0.0d) {
            if (d4 >= 100.0d) {
                d5 = 256.0d;
            } else {
                int i4 = (int) d4;
                long[] jArr = (long[]) Assertions.checkStateNotNull(this.tableOfContents);
                double d6 = jArr[i4];
                d5 = d6 + (((i4 == 99 ? 256.0d : jArr[i4 + 1]) - d6) * (d4 - ((double) i4)));
            }
        }
        return new SeekMap.SeekPoints(new SeekPoint(jConstrainValue, this.dataStartPosition + Util.constrainValue(Math.round((d5 / 256.0d) * this.dataSize), this.xingFrameSize, this.dataSize - 1)));
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getTimeUs(long j4) {
        long j5 = j4 - this.dataStartPosition;
        if (!isSeekable() || j5 <= this.xingFrameSize) {
            return 0L;
        }
        long[] jArr = (long[]) Assertions.checkStateNotNull(this.tableOfContents);
        double d4 = (j5 * 256.0d) / this.dataSize;
        int iBinarySearchFloor = Util.binarySearchFloor(jArr, (long) d4, true, true);
        long timeUsForTableIndex = getTimeUsForTableIndex(iBinarySearchFloor);
        long j6 = jArr[iBinarySearchFloor];
        int i4 = iBinarySearchFloor + 1;
        long timeUsForTableIndex2 = getTimeUsForTableIndex(i4);
        long j7 = iBinarySearchFloor == 99 ? 256L : jArr[i4];
        return Math.round((j6 == j7 ? 0.0d : (d4 - j6) / (j7 - j6)) * (timeUsForTableIndex2 - timeUsForTableIndex)) + timeUsForTableIndex;
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return this.tableOfContents != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private XingSeeker(long j4, int i4, long j5, int i5, long j6, long[] jArr) {
        this.dataStartPosition = j4;
        this.xingFrameSize = i4;
        this.durationUs = j5;
        this.bitrate = i5;
        this.dataSize = j6;
        this.tableOfContents = jArr;
        this.dataEndPosition = j6 != -1 ? j4 + j6 : -1L;
    }
}
