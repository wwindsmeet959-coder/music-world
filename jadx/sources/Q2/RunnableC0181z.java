package Q2;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: Q2.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0181z extends L implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final RunnableC0181z f3011m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f3012n;

    static {
        Long l4;
        RunnableC0181z runnableC0181z = new RunnableC0181z();
        f3011m = runnableC0181z;
        runnableC0181z.Y(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l4 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l4 = 1000L;
        }
        f3012n = timeUnit.toNanos(l4.longValue());
    }

    @Override // Q2.M
    public final Thread X() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setContextClassLoader(f3011m.getClass().getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // Q2.M
    public final void c0(long j4, J j5) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // Q2.L
    public final void d0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.d0(runnable);
    }

    public final synchronized void i0() {
        int i4 = debugStatus;
        if (i4 == 2 || i4 == 3) {
            debugStatus = 3;
            L.f2921j.set(this, null);
            L.f2922k.set(this, null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        o0.f2979a.set(this);
        try {
            synchronized (this) {
                int i4 = debugStatus;
                if (i4 == 2 || i4 == 3) {
                    _thread = null;
                    i0();
                    if (g0()) {
                        return;
                    }
                    X();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j4 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jA0 = a0();
                    if (jA0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j4 == Long.MAX_VALUE) {
                            j4 = f3012n + jNanoTime;
                        }
                        long j5 = j4 - jNanoTime;
                        if (j5 <= 0) {
                            _thread = null;
                            i0();
                            if (g0()) {
                                return;
                            }
                            X();
                            return;
                        }
                        if (jA0 > j5) {
                            jA0 = j5;
                        }
                    } else {
                        j4 = Long.MAX_VALUE;
                    }
                    if (jA0 > 0) {
                        int i5 = debugStatus;
                        if (i5 == 2 || i5 == 3) {
                            _thread = null;
                            i0();
                            if (g0()) {
                                return;
                            }
                            X();
                            return;
                        }
                        LockSupport.parkNanos(this, jA0);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            i0();
            if (!g0()) {
                X();
            }
            throw th;
        }
    }

    @Override // Q2.L, Q2.M
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // Q2.AbstractC0174s
    public final String toString() {
        return "DefaultExecutor";
    }
}
