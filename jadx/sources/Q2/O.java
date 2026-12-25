package Q2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class O extends N implements C {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f2928f;

    public O(Executor executor) {
        this.f2928f = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // Q2.AbstractC0174s
    public final void R(p079u2.i iVar, Runnable runnable) {
        try {
            this.f2928f.execute(runnable);
        } catch (RejectedExecutionException e4) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e4);
            X x3 = (X) iVar.f(C0175t.f2992e);
            if (x3 != null) {
                x3.b(cancellationException);
            }
            X2.e eVar = F.f2914a;
            X2.d.f5281f.R(iVar, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f2928f;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof O) && ((O) obj).f2928f == this.f2928f;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f2928f);
    }

    @Override // Q2.C
    public final void n(long j4, C0164h c0164h) {
        Executor executor = this.f2928f;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(new com.google.common.util.concurrent.u(this, c0164h, 1), j4, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e4) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e4);
                X x3 = (X) c0164h.f2967h.f(C0175t.f2992e);
                if (x3 != null) {
                    x3.b(cancellationException);
                }
            }
        }
        if (scheduledFutureSchedule != null) {
            c0164h.u(new C0161e(0, scheduledFutureSchedule));
        } else {
            RunnableC0181z.f3011m.n(j4, c0164h);
        }
    }

    @Override // Q2.AbstractC0174s
    public final String toString() {
        return this.f2928f.toString();
    }
}
