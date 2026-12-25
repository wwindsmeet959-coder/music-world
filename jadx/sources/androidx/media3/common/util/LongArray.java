package androidx.media3.common.util;

import B.j;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class LongArray {
    private static final int DEFAULT_INITIAL_CAPACITY = 32;
    private int size;
    private long[] values;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LongArray() {
        this(32);
    }

    public void add(long j4) {
        int i4 = this.size;
        long[] jArr = this.values;
        if (i4 == jArr.length) {
            this.values = Arrays.copyOf(jArr, i4 * 2);
        }
        long[] jArr2 = this.values;
        int i5 = this.size;
        this.size = i5 + 1;
        jArr2[i5] = j4;
    }

    public void addAll(long[] jArr) {
        int length = this.size + jArr.length;
        long[] jArr2 = this.values;
        if (length > jArr2.length) {
            this.values = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, this.values, this.size, jArr.length);
        this.size = length;
    }

    public long get(int i4) {
        if (i4 >= 0 && i4 < this.size) {
            return this.values[i4];
        }
        StringBuilder sbP = j.p("Invalid index ", ", size is ", i4);
        sbP.append(this.size);
        throw new IndexOutOfBoundsException(sbP.toString());
    }

    public int size() {
        return this.size;
    }

    public long[] toArray() {
        return Arrays.copyOf(this.values, this.size);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public LongArray(int i4) {
        this.values = new long[i4];
    }
}
