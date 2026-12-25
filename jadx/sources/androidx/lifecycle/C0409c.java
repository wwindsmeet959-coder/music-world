package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0409c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f6238b;

    public C0409c(int i4, Method method) {
        this.f6237a = i4;
        this.f6238b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0409c)) {
            return false;
        }
        C0409c c0409c = (C0409c) obj;
        return this.f6237a == c0409c.f6237a && this.f6238b.getName().equals(c0409c.f6238b.getName());
    }

    public final int hashCode() {
        return this.f6238b.getName().hashCode() + (this.f6237a * 31);
    }
}
