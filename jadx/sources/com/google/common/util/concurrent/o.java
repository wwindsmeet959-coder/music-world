package com.google.common.util.concurrent;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class o extends AbstractC0539a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f7366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f7367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f7368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f7369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f7370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f7371f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e4) {
                throw new RuntimeException("Could not initialize intrinsics", e4.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new n());
        }
        try {
            f7368c = unsafe.objectFieldOffset(q.class.getDeclaredField("waiters"));
            f7367b = unsafe.objectFieldOffset(q.class.getDeclaredField("listeners"));
            f7369d = unsafe.objectFieldOffset(q.class.getDeclaredField("value"));
            f7370e = unsafe.objectFieldOffset(p.class.getDeclaredField(CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY));
            f7371f = unsafe.objectFieldOffset(p.class.getDeclaredField("b"));
            f7366a = unsafe;
        } catch (NoSuchFieldException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final boolean a(q qVar, C0543e c0543e, C0543e c0543e2) {
        return l.a(f7366a, qVar, f7367b, c0543e, c0543e2);
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final boolean b(q qVar, Object obj, Object obj2) {
        return m.a(f7366a, qVar, f7369d, obj, obj2);
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final boolean c(q qVar, p pVar, p pVar2) {
        return k.a(f7366a, qVar, f7368c, pVar, pVar2);
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final C0543e d(q qVar) {
        C0543e c0543e;
        C0543e c0543e2 = C0543e.f7355d;
        do {
            c0543e = qVar.listeners;
            if (c0543e2 == c0543e) {
                return c0543e;
            }
        } while (!a(qVar, c0543e, c0543e2));
        return c0543e;
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final p e(q qVar) {
        p pVar;
        p pVar2 = p.f7372c;
        do {
            pVar = qVar.waiters;
            if (pVar2 == pVar) {
                return pVar;
            }
        } while (!c(qVar, pVar, pVar2));
        return pVar;
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final void f(p pVar, p pVar2) {
        f7366a.putObject(pVar, f7371f, pVar2);
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final void g(p pVar, Thread thread) {
        f7366a.putObject(pVar, f7370e, thread);
    }
}
