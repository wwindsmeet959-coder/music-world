package com.google.common.util.concurrent;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7385a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile Logger f7387c;

    public z(Class cls) {
        this.f7386b = cls.getName();
    }

    public final Logger a() {
        Logger logger = this.f7387c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f7385a) {
            try {
                Logger logger2 = this.f7387c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f7386b);
                this.f7387c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
