package androidx.media3.common.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class TimedValueQueue<V> {
    private static final int INITIAL_BUFFER_SIZE = 10;
    private int first;
    private int size;
    private long[] timestamps;
    private V[] values;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TimedValueQueue() {
        this(10);
    }

    private void addUnchecked(long j4, V v4) {
        int i4 = this.first;
        int i5 = this.size;
        V[] vArr = this.values;
        int length = (i4 + i5) % vArr.length;
        this.timestamps[length] = j4;
        vArr[length] = v4;
        this.size = i5 + 1;
    }

    private void clearBufferOnTimeDiscontinuity(long j4) {
        int i4 = this.size;
        if (i4 > 0) {
            if (j4 <= this.timestamps[((this.first + i4) - 1) % this.values.length]) {
                clear();
            }
        }
    }

    private void doubleCapacityIfFull() {
        int length = this.values.length;
        if (this.size < length) {
            return;
        }
        int i4 = length * 2;
        long[] jArr = new long[i4];
        V[] vArr = (V[]) newArray(i4);
        int i5 = this.first;
        int i6 = length - i5;
        System.arraycopy(this.timestamps, i5, jArr, 0, i6);
        System.arraycopy(this.values, this.first, vArr, 0, i6);
        int i7 = this.first;
        if (i7 > 0) {
            System.arraycopy(this.timestamps, 0, jArr, i6, i7);
            System.arraycopy(this.values, 0, vArr, i6, this.first);
        }
        this.timestamps = jArr;
        this.values = vArr;
        this.first = 0;
    }

    private static <V> V[] newArray(int i4) {
        return (V[]) new Object[i4];
    }

    private V popFirst() {
        Assertions.checkState(this.size > 0);
        V[] vArr = this.values;
        int i4 = this.first;
        V v4 = vArr[i4];
        vArr[i4] = null;
        this.first = (i4 + 1) % vArr.length;
        this.size--;
        return v4;
    }

    public synchronized void add(long j4, V v4) {
        clearBufferOnTimeDiscontinuity(j4);
        doubleCapacityIfFull();
        addUnchecked(j4, v4);
    }

    public synchronized void clear() {
        this.first = 0;
        this.size = 0;
        Arrays.fill(this.values, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public synchronized V poll(long j4) {
        return poll(j4, false);
    }

    public synchronized V pollFirst() {
        return this.size == 0 ? null : popFirst();
    }

    public synchronized V pollFloor(long j4) {
        return poll(j4, true);
    }

    public synchronized int size() {
        return this.size;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TimedValueQueue(int i4) {
        this.timestamps = new long[i4];
        this.values = (V[]) newArray(i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private V poll(long j4, boolean z3) {
        V vPopFirst = null;
        long j5 = Long.MAX_VALUE;
        while (this.size > 0) {
            long j6 = j4 - this.timestamps[this.first];
            if (j6 < 0 && (z3 || (-j6) >= j5)) {
                break;
            }
            vPopFirst = popFirst();
            j5 = j6;
        }
        return vPopFirst;
    }
}
