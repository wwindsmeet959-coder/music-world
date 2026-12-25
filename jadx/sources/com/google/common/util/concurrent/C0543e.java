package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.common.util.concurrent.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0543e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0543e f7355d = new C0543e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f7356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f7357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0543e f7358c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0543e(Runnable runnable, Executor executor) {
        this.f7356a = runnable;
        this.f7357b = executor;
    }

    public C0543e() {
        this.f7356a = null;
        this.f7357b = null;
    }
}
