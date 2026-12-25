package androidx.media3.extractor.ts;

import androidx.media3.common.C;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class TsUtil {
    private TsUtil() {
    }

    public static int findSyncBytePosition(byte[] bArr, int i4, int i5) {
        while (i4 < i5 && bArr[i4] != 71) {
            i4++;
        }
        return i4;
    }

    public static boolean isStartOfTsPacket(byte[] bArr, int i4, int i5, int i6) {
        int i7 = 0;
        for (int i8 = -4; i8 <= 4; i8++) {
            int i9 = (i8 * TsExtractor.TS_PACKET_SIZE) + i6;
            if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                i7 = 0;
            } else {
                i7++;
                if (i7 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long readPcrFromPacket(ParsableByteArray parsableByteArray, int i4, int i5) {
        parsableByteArray.setPosition(i4);
        if (parsableByteArray.bytesLeft() < 5) {
            return C.TIME_UNSET;
        }
        int i6 = parsableByteArray.readInt();
        if ((8388608 & i6) != 0 || ((2096896 & i6) >> 8) != i5 || (i6 & 32) == 0 || parsableByteArray.readUnsignedByte() < 7 || parsableByteArray.bytesLeft() < 7 || (parsableByteArray.readUnsignedByte() & 16) != 16) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        parsableByteArray.readBytes(bArr, 0, 6);
        return readPcrValueFromPcrBytes(bArr);
    }

    private static long readPcrValueFromPcrBytes(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
    }
}
