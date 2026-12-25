package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f6128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f6129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q0 f6130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f6131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f6132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f6133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f6134g;

    static {
        Unsafe unsafeM = m();
        f6128a = unsafeM;
        f6129b = AbstractC0384c.f6055a;
        boolean zF = f(Long.TYPE);
        boolean zF2 = f(Integer.TYPE);
        q0 p0Var = null;
        if (unsafeM != null) {
            if (!AbstractC0384c.a()) {
                p0Var = new p0(unsafeM);
            } else if (zF) {
                p0Var = new o0(unsafeM, 1);
            } else if (zF2) {
                p0Var = new o0(unsafeM, 0);
            }
        }
        f6130c = p0Var;
        f6131d = p0Var == null ? false : p0Var.s();
        f6132e = p0Var == null ? false : p0Var.r();
        f6133f = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        Field fieldE = e();
        if (fieldE != null && p0Var != null) {
            p0Var.j(fieldE);
        }
        f6134g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th) {
        Logger.getLogger(r0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    public static Object b(Class cls) {
        try {
            return f6128a.allocateInstance(cls);
        } catch (InstantiationException e4) {
            throw new IllegalStateException(e4);
        }
    }

    public static int c(Class cls) {
        if (f6132e) {
            return f6130c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f6132e) {
            f6130c.b(cls);
        }
    }

    public static Field e() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC0384c.a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    public static boolean f(Class cls) {
        if (!AbstractC0384c.a()) {
            return false;
        }
        try {
            Class cls2 = f6129b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static byte g(long j4, byte[] bArr) {
        return f6130c.d(f6133f + j4, bArr);
    }

    public static byte h(long j4, Object obj) {
        return (byte) ((f6130c.g((-4) & j4, obj) >>> ((int) (((~j4) & 3) << 3))) & 255);
    }

    public static byte i(long j4, Object obj) {
        return (byte) ((f6130c.g((-4) & j4, obj) >>> ((int) ((j4 & 3) << 3))) & 255);
    }

    public static int j(AbstractC0401u abstractC0401u, long j4) {
        return f6130c.g(j4, abstractC0401u);
    }

    public static long k(AbstractC0401u abstractC0401u, long j4) {
        return f6130c.h(j4, abstractC0401u);
    }

    public static Object l(AbstractC0401u abstractC0401u, long j4) {
        return f6130c.i(j4, abstractC0401u);
    }

    public static Unsafe m() {
        try {
            return (Unsafe) AccessController.doPrivileged(new n0());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void n(byte[] bArr, long j4, byte b4) {
        f6130c.l(bArr, f6133f + j4, b4);
    }

    public static void o(Object obj, long j4, byte b4) {
        long j5 = (-4) & j4;
        int iG = f6130c.g(j5, obj);
        int i4 = ((~((int) j4)) & 3) << 3;
        q(((255 & b4) << i4) | (iG & (~(255 << i4))), j5, obj);
    }

    public static void p(Object obj, long j4, byte b4) {
        long j5 = (-4) & j4;
        int i4 = (((int) j4) & 3) << 3;
        q(((255 & b4) << i4) | (f6130c.g(j5, obj) & (~(255 << i4))), j5, obj);
    }

    public static void q(int i4, long j4, Object obj) {
        f6130c.o(i4, j4, obj);
    }

    public static void r(Object obj, long j4, long j5) {
        f6130c.p(obj, j4, j5);
    }

    public static void s(long j4, Object obj, Object obj2) {
        f6130c.q(j4, obj, obj2);
    }
}
