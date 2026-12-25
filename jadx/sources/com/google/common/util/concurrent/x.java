package com.google.common.util.concurrent;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: loaded from: classes.dex */
public final class x extends AbstractOwnableSynchronizer implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H f7383d;

    public x(H h4) {
        this.f7383d = h4;
    }

    public static void a(x xVar, Thread thread) {
        xVar.setExclusiveOwnerThread(thread);
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    public final String toString() {
        return this.f7383d.toString();
    }
}
