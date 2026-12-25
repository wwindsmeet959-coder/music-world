package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class PriorityTaskManager {
    private final Object lock = new Object();
    private final PriorityQueue<Integer> queue = new PriorityQueue<>(10, Collections.reverseOrder());
    private int highestPriority = Integer.MIN_VALUE;

    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i4, int i5) {
            super("Priority too low [priority=" + i4 + ", highest=" + i5 + "]");
        }
    }

    public void add(int i4) {
        synchronized (this.lock) {
            this.queue.add(Integer.valueOf(i4));
            this.highestPriority = Math.max(this.highestPriority, i4);
        }
    }

    public void proceed(int i4) {
        synchronized (this.lock) {
            while (this.highestPriority != i4) {
                try {
                    this.lock.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean proceedNonBlocking(int i4) {
        boolean z3;
        synchronized (this.lock) {
            z3 = this.highestPriority == i4;
        }
        return z3;
    }

    public void proceedOrThrow(int i4) {
        synchronized (this.lock) {
            try {
                if (this.highestPriority != i4) {
                    throw new PriorityTooLowException(i4, this.highestPriority);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void remove(int i4) {
        synchronized (this.lock) {
            this.queue.remove(Integer.valueOf(i4));
            this.highestPriority = this.queue.isEmpty() ? Integer.MIN_VALUE : ((Integer) Util.castNonNull(this.queue.peek())).intValue();
            this.lock.notifyAll();
        }
    }
}
