package com.google.common.util.concurrent;

import Z1.N;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class D extends N implements ScheduledFuture, A, Future {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f7340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScheduledFuture f7341e;

    public D(q qVar, ScheduledFuture scheduledFuture) {
        this.f7340d = qVar;
        this.f7341e = scheduledFuture;
    }

    public final boolean a(boolean z3) {
        return this.f7340d.cancel(z3);
    }

    @Override // com.google.common.util.concurrent.A
    public final void addListener(Runnable runnable, Executor executor) {
        this.f7340d.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        boolean zA = a(z3);
        if (zA) {
            this.f7341e.cancel(z3);
        }
        return zA;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f7341e.compareTo(delayed);
    }

    @Override // Z1.N
    public final Object delegate() {
        return this.f7340d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f7340d.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f7341e.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f7340d.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f7340d.isDone();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.concurrent.Future
    public final Object get(long j4, TimeUnit timeUnit) {
        return this.f7340d.get(j4, timeUnit);
    }
}
