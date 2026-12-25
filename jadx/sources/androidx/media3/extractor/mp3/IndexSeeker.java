package androidx.media3.extractor.mp3;

import androidx.media3.common.C;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.IndexSeekMap;
import androidx.media3.extractor.SeekMap;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes.dex */
final class IndexSeeker implements Seeker {
    static final long MIN_TIME_BETWEEN_POINTS_US = 100000;
    private final int averageBitrate;
    private final long dataEndPosition;
    private final IndexSeekMap indexSeekMap;

    public IndexSeeker(long j4, long j5, long j6) {
        this.indexSeekMap = new IndexSeekMap(new long[]{j5}, new long[]{0}, j4);
        this.dataEndPosition = j6;
        int i4 = C.RATE_UNSET_INT;
        if (j4 == C.TIME_UNSET) {
            this.averageBitrate = C.RATE_UNSET_INT;
            return;
        }
        long jScaleLargeValue = Util.scaleLargeValue(j5 - j6, 8L, j4, RoundingMode.HALF_UP);
        if (jScaleLargeValue > 0 && jScaleLargeValue <= 2147483647L) {
            i4 = (int) jScaleLargeValue;
        }
        this.averageBitrate = i4;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public int getAverageBitrate() {
        return this.averageBitrate;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getDataEndPosition() {
        return this.dataEndPosition;
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.indexSeekMap.getDurationUs();
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j4) {
        return this.indexSeekMap.getSeekPoints(j4);
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getTimeUs(long j4) {
        return this.indexSeekMap.getTimeUs(j4);
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return this.indexSeekMap.isSeekable();
    }

    public boolean isTimeUsInIndex(long j4) {
        return this.indexSeekMap.isTimeUsInIndex(j4, 100000L);
    }

    public void maybeAddSeekPoint(long j4, long j5) {
        if (isTimeUsInIndex(j4)) {
            return;
        }
        this.indexSeekMap.addSeekPoint(j4, j5);
    }

    public void setDurationUs(long j4) {
        this.indexSeekMap.setDurationUs(j4);
    }
}
