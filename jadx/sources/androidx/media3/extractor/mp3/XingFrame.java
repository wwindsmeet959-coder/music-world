package androidx.media3.extractor.mp3;

import androidx.media3.common.C;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.MpegAudioUtil;

/* JADX INFO: loaded from: classes.dex */
final class XingFrame {
    public final long dataSize;
    public final int encoderDelay;
    public final int encoderPadding;
    public final long frameCount;
    public final MpegAudioUtil.Header header;
    public final long[] tableOfContents;

    private XingFrame(MpegAudioUtil.Header header, long j4, long j5, long[] jArr, int i4, int i5) {
        this.header = new MpegAudioUtil.Header(header);
        this.frameCount = j4;
        this.dataSize = j5;
        this.tableOfContents = jArr;
        this.encoderDelay = i4;
        this.encoderPadding = i5;
    }

    public static XingFrame parse(MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        long[] jArr;
        int i4;
        int i5;
        int i6 = parsableByteArray.readInt();
        int unsignedIntToInt = (i6 & 1) != 0 ? parsableByteArray.readUnsignedIntToInt() : -1;
        long unsignedInt = (i6 & 2) != 0 ? parsableByteArray.readUnsignedInt() : -1L;
        if ((i6 & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i7 = 0; i7 < 100; i7++) {
                jArr2[i7] = parsableByteArray.readUnsignedByte();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((i6 & 8) != 0) {
            parsableByteArray.skipBytes(4);
        }
        if (parsableByteArray.bytesLeft() >= 24) {
            parsableByteArray.skipBytes(21);
            int unsignedInt24 = parsableByteArray.readUnsignedInt24();
            i5 = unsignedInt24 & 4095;
            i4 = (16773120 & unsignedInt24) >> 12;
        } else {
            i4 = -1;
            i5 = -1;
        }
        return new XingFrame(header, unsignedIntToInt, unsignedInt, jArr, i4, i5);
    }

    public long computeDurationUs() {
        long j4 = this.frameCount;
        if (j4 == -1 || j4 == 0) {
            return C.TIME_UNSET;
        }
        MpegAudioUtil.Header header = this.header;
        return Util.sampleCountToDurationUs((j4 * ((long) header.samplesPerFrame)) - 1, header.sampleRate);
    }
}
