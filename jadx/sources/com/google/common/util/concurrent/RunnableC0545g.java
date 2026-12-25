package com.google.common.util.concurrent;

/* JADX INFO: renamed from: com.google.common.util.concurrent.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0545g implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f7364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A f7365e;

    public RunnableC0545g(q qVar, A a3) {
        this.f7364d = qVar;
        this.f7365e = a3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.f7364d;
        if (qVar.value != this) {
            return;
        }
        if (q.ATOMIC_HELPER.b(qVar, this, q.f(this.f7365e))) {
            q.c(qVar, false);
        }
    }
}
