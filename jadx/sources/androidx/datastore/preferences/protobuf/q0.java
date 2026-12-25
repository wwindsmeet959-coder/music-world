package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Unsafe f6125a;

    public q0(Unsafe unsafe) {
        this.f6125a = unsafe;
    }

    public final int a(Class cls) {
        return this.f6125a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f6125a.arrayIndexScale(cls);
    }

    public abstract boolean c(long j4, Object obj);

    public abstract byte d(long j4, Object obj);

    public abstract double e(long j4, Object obj);

    public abstract float f(long j4, Object obj);

    public final int g(long j4, Object obj) {
        return this.f6125a.getInt(obj, j4);
    }

    public final long h(long j4, Object obj) {
        return this.f6125a.getLong(obj, j4);
    }

    public final Object i(long j4, Object obj) {
        return this.f6125a.getObject(obj, j4);
    }

    public final long j(Field field) {
        return this.f6125a.objectFieldOffset(field);
    }

    public abstract void k(Object obj, long j4, boolean z3);

    public abstract void l(Object obj, long j4, byte b4);

    public abstract void m(Object obj, long j4, double d4);

    public abstract void n(Object obj, long j4, float f4);

    public final void o(int i4, long j4, Object obj) {
        this.f6125a.putInt(obj, j4, i4);
    }

    public final void p(Object obj, long j4, long j5) {
        this.f6125a.putLong(obj, j4, j5);
    }

    public final void q(long j4, Object obj, Object obj2) {
        this.f6125a.putObject(obj, j4, obj2);
    }

    public boolean r() {
        Unsafe unsafe = this.f6125a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            r0.a(th);
            return false;
        }
    }

    public abstract boolean s();
}
