package androidx.media3.extractor.mp4;

import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
final class FixedSampleSizeRechunker {
    private static final int MAX_SAMPLE_SIZE = 8192;

    public static final class Results {
        public final long duration;
        public final int[] flags;
        public final int maximumSize;
        public final long[] offsets;
        public final int[] sizes;
        public final long[] timestamps;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private Results(long[] jArr, int[] iArr, int i4, long[] jArr2, int[] iArr2, long j4) {
            this.offsets = jArr;
            this.sizes = iArr;
            this.maximumSize = i4;
            this.timestamps = jArr2;
            this.flags = iArr2;
            this.duration = j4;
        }
    }

    private FixedSampleSizeRechunker() {
    }

    public static Results rechunk(int i4, long[] jArr, int[] iArr, long j4) {
        int i5 = 8192 / i4;
        int iCeilDivide = 0;
        for (int i6 : iArr) {
            iCeilDivide += Util.ceilDivide(i6, i5);
        }
        long[] jArr2 = new long[iCeilDivide];
        int[] iArr2 = new int[iCeilDivide];
        long[] jArr3 = new long[iCeilDivide];
        int[] iArr3 = new int[iCeilDivide];
        int i7 = 0;
        int i8 = 0;
        int iMax = 0;
        for (int i9 = 0; i9 < iArr.length; i9++) {
            int i10 = iArr[i9];
            long j5 = jArr[i9];
            while (i10 > 0) {
                int iMin = Math.min(i5, i10);
                jArr2[i8] = j5;
                int i11 = i4 * iMin;
                iArr2[i8] = i11;
                iMax = Math.max(iMax, i11);
                jArr3[i8] = ((long) i7) * j4;
                iArr3[i8] = 1;
                j5 += (long) iArr2[i8];
                i7 += iMin;
                i10 -= iMin;
                i8++;
            }
        }
        return new Results(jArr2, iArr2, iMax, jArr3, iArr3, j4 * ((long) i7));
    }
}
