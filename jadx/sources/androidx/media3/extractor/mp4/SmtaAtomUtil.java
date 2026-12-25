package androidx.media3.extractor.mp4;

import androidx.media3.common.C;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry;
import androidx.media3.extractor.ts.PsExtractor;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class SmtaAtomUtil {
    private static final int CAMCORDER_FRC_SUPERSLOW_MOTION = 9;
    private static final int CAMCORDER_FRC_SUPERSLOW_MOTION_HEVC = 22;
    private static final int CAMCORDER_NORMAL = 0;
    private static final int CAMCORDER_QFRC_SUPERSLOW_MOTION = 23;
    private static final int CAMCORDER_SINGLE_SUPERSLOW_MOTION = 7;
    private static final int CAMCORDER_SLOW_MOTION_V2 = 12;
    private static final int CAMCORDER_SLOW_MOTION_V2_120 = 13;
    private static final int CAMCORDER_SLOW_MOTION_V2_HEVC = 21;
    private static final int NO_VALUE = -1;

    private SmtaAtomUtil() {
    }

    private static int getCaptureFrameRate(int i4, ParsableByteArray parsableByteArray, int i5) {
        if (i4 == 12) {
            return PsExtractor.VIDEO_STREAM_MASK;
        }
        if (i4 == 13) {
            return 120;
        }
        if (i4 == 21 && parsableByteArray.bytesLeft() >= 8 && parsableByteArray.getPosition() + 8 <= i5) {
            int i6 = parsableByteArray.readInt();
            int i7 = parsableByteArray.readInt();
            if (i6 >= 12 && i7 == 1936877170) {
                return parsableByteArray.readUnsignedFixedPoint1616();
            }
        }
        return C.RATE_UNSET_INT;
    }

    public static Metadata parseSmta(ParsableByteArray parsableByteArray, int i4) {
        parsableByteArray.skipBytes(12);
        while (parsableByteArray.getPosition() < i4) {
            int position = parsableByteArray.getPosition();
            int i5 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1935766900) {
                if (i5 < 16) {
                    return null;
                }
                parsableByteArray.skipBytes(4);
                int i6 = -1;
                int i7 = 0;
                for (int i8 = 0; i8 < 2; i8++) {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    int unsignedByte2 = parsableByteArray.readUnsignedByte();
                    if (unsignedByte == 0) {
                        i6 = unsignedByte2;
                    } else if (unsignedByte == 1) {
                        i7 = unsignedByte2;
                    }
                }
                int captureFrameRate = getCaptureFrameRate(i6, parsableByteArray, i4);
                if (captureFrameRate == -2147483647) {
                    return null;
                }
                return new Metadata(new SmtaMetadataEntry(captureFrameRate, i7));
            }
            parsableByteArray.setPosition(position + i5);
        }
        return null;
    }
}
