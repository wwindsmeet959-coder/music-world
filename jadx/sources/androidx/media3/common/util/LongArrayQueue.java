package androidx.media3.common.util;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class LongArrayQueue {
    public static final int DEFAULT_INITIAL_CAPACITY = 16;
    private long[] data;
    private int headIndex;
    private int size;
    private int tailIndex;
    private int wrapAroundMask;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LongArrayQueue() {
        this(16);
    }

    private void doubleArraySize() {
        long[] jArr = this.data;
        int length = jArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        long[] jArr2 = new long[length];
        int length2 = jArr.length;
        int i4 = this.headIndex;
        int i5 = length2 - i4;
        System.arraycopy(jArr, i4, jArr2, 0, i5);
        System.arraycopy(this.data, 0, jArr2, i5, i4);
        this.headIndex = 0;
        this.tailIndex = this.size - 1;
        this.data = jArr2;
        this.wrapAroundMask = jArr2.length - 1;
    }

    public void add(long j4) {
        if (this.size == this.data.length) {
            doubleArraySize();
        }
        int i4 = (this.tailIndex + 1) & this.wrapAroundMask;
        this.tailIndex = i4;
        this.data[i4] = j4;
        this.size++;
    }

    public int capacity() {
        return this.data.length;
    }

    public void clear() {
        this.headIndex = 0;
        this.tailIndex = -1;
        this.size = 0;
    }

    public long element() {
        if (this.size != 0) {
            return this.data[this.headIndex];
        }
        throw new NoSuchElementException();
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public long remove() {
        int i4 = this.size;
        if (i4 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.data;
        int i5 = this.headIndex;
        long j4 = jArr[i5];
        this.headIndex = this.wrapAroundMask & (i5 + 1);
        this.size = i4 - 1;
        return j4;
    }

    public int size() {
        return this.size;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public LongArrayQueue(int i4) {
        Assertions.checkArgument(i4 >= 0 && i4 <= 1073741824);
        i4 = i4 == 0 ? 1 : i4;
        i4 = Integer.bitCount(i4) != 1 ? Integer.highestOneBit(i4 - 1) << 1 : i4;
        this.headIndex = 0;
        this.tailIndex = -1;
        this.size = 0;
        long[] jArr = new long[i4];
        this.data = jArr;
        this.wrapAroundMask = jArr.length - 1;
    }
}
