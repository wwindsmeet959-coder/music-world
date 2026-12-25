package androidx.media3.exoplayer.source;

import androidx.media3.common.util.UnstableApi;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface ShuffleOrder {

    public static class DefaultShuffleOrder implements ShuffleOrder {
        private final int[] indexInShuffled;
        private final Random random;
        private final int[] shuffled;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public DefaultShuffleOrder(int i4) {
            this(i4, new Random());
        }

        private static int[] createShuffledList(int i4, Random random) {
            int[] iArr = new int[i4];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 1;
                int iNextInt = random.nextInt(i6);
                iArr[i5] = iArr[iNextInt];
                iArr[iNextInt] = i5;
                i5 = i6;
            }
            return iArr;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new DefaultShuffleOrder(0, new Random(this.random.nextLong()));
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int i4, int i5) {
            int[] iArr = new int[i5];
            int[] iArr2 = new int[i5];
            int i6 = 0;
            int i7 = 0;
            while (i7 < i5) {
                iArr[i7] = this.random.nextInt(this.shuffled.length + 1);
                int i8 = i7 + 1;
                int iNextInt = this.random.nextInt(i8);
                iArr2[i7] = iArr2[iNextInt];
                iArr2[iNextInt] = i7 + i4;
                i7 = i8;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.shuffled.length + i5];
            int i9 = 0;
            int i10 = 0;
            while (true) {
                int[] iArr4 = this.shuffled;
                if (i6 >= iArr4.length + i5) {
                    return new DefaultShuffleOrder(iArr3, new Random(this.random.nextLong()));
                }
                if (i9 >= i5 || i10 != iArr[i9]) {
                    int i11 = i10 + 1;
                    int i12 = iArr4[i10];
                    iArr3[i6] = i12;
                    if (i12 >= i4) {
                        iArr3[i6] = i12 + i5;
                    }
                    i10 = i11;
                } else {
                    iArr3[i6] = iArr2[i9];
                    i9++;
                }
                i6++;
            }
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndRemove(int i4, int i5) {
            int i6 = i5 - i4;
            int[] iArr = new int[this.shuffled.length - i6];
            int i7 = 0;
            int i8 = 0;
            while (true) {
                int[] iArr2 = this.shuffled;
                if (i7 >= iArr2.length) {
                    return new DefaultShuffleOrder(iArr, new Random(this.random.nextLong()));
                }
                int i9 = iArr2[i7];
                if (i9 < i4 || i9 >= i5) {
                    int i10 = i7 - i8;
                    if (i9 >= i4) {
                        i9 -= i6;
                    }
                    iArr[i10] = i9;
                } else {
                    i8++;
                }
                i7++;
            }
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getFirstIndex() {
            int[] iArr = this.shuffled;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getLastIndex() {
            int[] iArr = this.shuffled;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getLength() {
            return this.shuffled.length;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getNextIndex(int i4) {
            int i5 = this.indexInShuffled[i4] + 1;
            int[] iArr = this.shuffled;
            if (i5 < iArr.length) {
                return iArr[i5];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getPreviousIndex(int i4) {
            int i5 = this.indexInShuffled[i4] - 1;
            if (i5 >= 0) {
                return this.shuffled[i5];
            }
            return -1;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public DefaultShuffleOrder(int i4, long j4) {
            this(i4, new Random(j4));
        }

        public DefaultShuffleOrder(int[] iArr, long j4) {
            this(Arrays.copyOf(iArr, iArr.length), new Random(j4));
        }

        private DefaultShuffleOrder(int i4, Random random) {
            this(createShuffledList(i4, random), random);
        }

        private DefaultShuffleOrder(int[] iArr, Random random) {
            this.shuffled = iArr;
            this.random = random;
            this.indexInShuffled = new int[iArr.length];
            for (int i4 = 0; i4 < iArr.length; i4++) {
                this.indexInShuffled[iArr[i4]] = i4;
            }
        }
    }

    public static final class UnshuffledShuffleOrder implements ShuffleOrder {
        private final int length;

        public UnshuffledShuffleOrder(int i4) {
            this.length = i4;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndClear() {
            return new UnshuffledShuffleOrder(0);
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndInsert(int i4, int i5) {
            return new UnshuffledShuffleOrder(this.length + i5);
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public ShuffleOrder cloneAndRemove(int i4, int i5) {
            return new UnshuffledShuffleOrder((this.length - i5) + i4);
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getFirstIndex() {
            return this.length > 0 ? 0 : -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getLastIndex() {
            int i4 = this.length;
            if (i4 > 0) {
                return i4 - 1;
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getLength() {
            return this.length;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getNextIndex(int i4) {
            int i5 = i4 + 1;
            if (i5 < this.length) {
                return i5;
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public int getPreviousIndex(int i4) {
            int i5 = i4 - 1;
            if (i5 >= 0) {
                return i5;
            }
            return -1;
        }
    }

    ShuffleOrder cloneAndClear();

    ShuffleOrder cloneAndInsert(int i4, int i5);

    ShuffleOrder cloneAndRemove(int i4, int i5);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int i4);

    int getPreviousIndex(int i4);
}
