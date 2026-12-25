package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f7372c = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Thread f7373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile p f7374b;

    public p() {
        q.ATOMIC_HELPER.g(this, Thread.currentThread());
    }
}
