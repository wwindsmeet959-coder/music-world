package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class I extends q implements RunnableFuture, InterfaceC0547i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile H f7348d;

    public I(Callable callable) {
        this.f7348d = new H(this, callable);
    }

    @Override // com.google.common.util.concurrent.q
    public final void afterDone() {
        H h4;
        super.afterDone();
        if (wasInterrupted() && (h4 = this.f7348d) != null) {
            y yVar = H.f7345g;
            y yVar2 = H.f7344f;
            Runnable runnable = (Runnable) h4.get();
            if (runnable instanceof Thread) {
                x xVar = new x(h4);
                x.a(xVar, Thread.currentThread());
                if (h4.compareAndSet(runnable, xVar)) {
                    try {
                        ((Thread) runnable).interrupt();
                        if (((Runnable) h4.getAndSet(yVar2)) == yVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) h4.getAndSet(yVar2)) == yVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.f7348d = null;
    }

    @Override // com.google.common.util.concurrent.q
    public final String pendingToString() {
        H h4 = this.f7348d;
        if (h4 == null) {
            return super.pendingToString();
        }
        return "task=[" + h4 + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        H h4 = this.f7348d;
        if (h4 != null) {
            h4.run();
        }
        this.f7348d = null;
    }
}
