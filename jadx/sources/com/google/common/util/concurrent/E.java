package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes.dex */
public final class E extends j implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Runnable f7342d;

    public E(Runnable runnable) {
        runnable.getClass();
        this.f7342d = runnable;
    }

    @Override // com.google.common.util.concurrent.q
    public final String pendingToString() {
        return "task=[" + this.f7342d + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f7342d.run();
        } catch (Throwable th) {
            setException(th);
            throw th;
        }
    }
}
