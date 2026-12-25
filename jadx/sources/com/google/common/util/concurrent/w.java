package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class w implements A {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f7380e = new w(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final z f7381f = new z(w.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f7382d;

    public w(Object obj) {
        this.f7382d = obj;
    }

    @Override // com.google.common.util.concurrent.A
    public final void addListener(Runnable runnable, Executor executor) {
        android.support.v4.media.session.b.y("Executor was null.", executor);
        try {
            executor.execute(runnable);
        } catch (Exception e4) {
            f7381f.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e4);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f7382d;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f7382d + "]]";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.concurrent.Future
    public final Object get(long j4, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f7382d;
    }
}
