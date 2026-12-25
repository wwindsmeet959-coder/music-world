package androidx.media3.extractor.mp3;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;

/* JADX INFO: loaded from: classes.dex */
final class VbriSeeker implements Seeker {
    private static final String TAG = "VbriSeeker";
    private final int bitrate;
    private final long dataEndPosition;
    private final long durationUs;
    private final long[] positions;
    private final long[] timesUs;

    private VbriSeeker(long[] jArr, long[] jArr2, long j4, long j5, int i4) {
        this.timesUs = jArr;
        this.positions = jArr2;
        this.durationUs = j4;
        this.dataEndPosition = j5;
        this.bitrate = i4;
    }

    public static VbriSeeker create(long j4, long j5, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int unsignedByte;
        parsableByteArray.skipBytes(6);
        long jMax = j5 + ((long) header.frameSize) + ((long) parsableByteArray.readInt());
        int i4 = parsableByteArray.readInt();
        if (i4 <= 0) {
            return null;
        }
        int i5 = header.sampleRate;
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(i4, ((long) (i5 >= 32000 ? 1152 : 576)) * 1000000, i5);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        int unsignedShort3 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(2);
        long j6 = j5 + ((long) header.frameSize);
        long[] jArr = new long[unsignedShort];
        long[] jArr2 = new long[unsignedShort];
        int i6 = 0;
        while (i6 < unsignedShort) {
            int i7 = unsignedShort2;
            long j7 = j6;
            jArr[i6] = (((long) i6) * jScaleLargeTimestamp) / ((long) unsignedShort);
            jArr2[i6] = j7;
            if (unsignedShort3 == 1) {
                unsignedByte = parsableByteArray.readUnsignedByte();
            } else if (unsignedShort3 == 2) {
                unsignedByte = parsableByteArray.readUnsignedShort();
            } else if (unsignedShort3 == 3) {
                unsignedByte = parsableByteArray.readUnsignedInt24();
            } else {
                if (unsignedShort3 != 4) {
                    return null;
                }
                unsignedByte = parsableByteArray.readUnsignedIntToInt();
            }
            j6 = j7 + (((long) unsignedByte) * ((long) i7));
            i6++;
            unsignedShort2 = i7;
            unsignedShort = unsignedShort;
        }
        if (j4 != -1 && j4 != jMax) {
            Log.w(TAG, "VBRI data size mismatch: " + j4 + ", " + jMax);
        }
        if (jMax != j6) {
            Log.w(TAG, "VBRI bytes and ToC mismatch (using max): " + jMax + ", " + j6 + "\nSeeking will be inaccurate.");
            jMax = Math.max(jMax, j6);
        }
        return new VbriSeeker(jArr, jArr2, jScaleLargeTimestamp, jMax, header.bitrate);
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
        int iBinarySearchFloor = Util.binarySearchFloor(this.timesUs, j4, true, true);
        SeekPoint seekPoint = new SeekPoint(this.timesUs[iBinarySearchFloor], this.positions[iBinarySearchFloor]);
        if (seekPoint.timeUs >= j4 || iBinarySearchFloor == this.timesUs.length - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i4 = iBinarySearchFloor + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.timesUs[i4], this.positions[i4]));
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getTimeUs(long j4) {
        return this.timesUs[Util.binarySearchFloor(this.positions, j4, true, true)];
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
