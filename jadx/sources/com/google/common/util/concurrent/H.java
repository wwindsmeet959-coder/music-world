package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class H extends AtomicReference implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y f7344f = new y(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y f7345g = new y(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Callable f7346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I f7347e;

    public H(I i4, Callable callable) {
        this.f7347e = i4;
        callable.getClass();
        this.f7346d = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        x xVar = null;
        boolean z3 = false;
        int i4 = 0;
        while (true) {
            boolean z4 = runnable instanceof x;
            y yVar = f7345g;
            if (!z4 && runnable != yVar) {
                break;
            }
            if (z4) {
                xVar = (x) runnable;
            }
            i4++;
            if (i4 <= 1000) {
                Thread.yield();
            } else if (runnable == yVar || compareAndSet(runnable, yVar)) {
                z3 = Thread.interrupted() || z3;
                LockSupport.park(xVar);
            }
            runnable = (Runnable) get();
        }
        if (z3) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objCall = null;
        if (compareAndSet(null, threadCurrentThread)) {
            I i4 = this.f7347e;
            boolean zIsDone = i4.isDone();
            y yVar = f7344f;
            if (!zIsDone) {
                try {
                    objCall = this.f7346d.call();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, yVar)) {
                            a(threadCurrentThread);
                        }
                        if (zIsDone) {
                            return;
                        }
                        i4.setException(th);
                        return;
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, yVar)) {
                            a(threadCurrentThread);
                        }
                        if (!zIsDone) {
                            i4.set(null);
                        }
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, yVar)) {
                a(threadCurrentThread);
            }
            if (zIsDone) {
                return;
            }
            i4.set(objCall);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f7344f) {
            str = "running=[DONE]";
        } else if (runnable instanceof x) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return str + ", " + this.f7346d.toString();
    }
}
