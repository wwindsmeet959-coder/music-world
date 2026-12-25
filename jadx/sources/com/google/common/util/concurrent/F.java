package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class F extends C implements ScheduledExecutorService {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScheduledExecutorService f7343e;

    public F(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f7343e = scheduledExecutorService;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j4, TimeUnit timeUnit) {
        I i4 = new I(callable);
        return new D(i4, this.f7343e.schedule(i4, j4, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j4, long j5, TimeUnit timeUnit) {
        E e4 = new E(runnable);
        return new D(e4, this.f7343e.scheduleAtFixedRate(e4, j4, j5, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j4, long j5, TimeUnit timeUnit) {
        E e4 = new E(runnable);
        return new D(e4, this.f7343e.scheduleWithFixedDelay(e4, j4, j5, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j4, TimeUnit timeUnit) {
        I i4 = new I(Executors.callable(runnable, null));
        return new D(i4, this.f7343e.schedule(i4, j4, timeUnit));
    }
}
