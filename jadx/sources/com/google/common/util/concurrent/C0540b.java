package com.google.common.util.concurrent;

/* JADX INFO: renamed from: com.google.common.util.concurrent.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0540b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0540b f7349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0540b f7350d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RuntimeException f7352b;

    static {
        if (q.GENERATE_CANCELLATION_CAUSES) {
            f7350d = null;
            f7349c = null;
        } else {
            f7350d = new C0540b(false, null);
            f7349c = new C0540b(true, null);
        }
    }

    public C0540b(boolean z3, RuntimeException runtimeException) {
        this.f7351a = z3;
        this.f7352b = runtimeException;
    }
}
