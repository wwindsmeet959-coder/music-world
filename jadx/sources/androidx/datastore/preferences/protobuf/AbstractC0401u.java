package androidx.datastore.preferences.protobuf;

import androidx.media3.common.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0401u extends AbstractC0381a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0401u> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected i0 unknownFields;

    public AbstractC0401u() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = i0.f6093f;
    }

    public static AbstractC0401u f(Class cls) {
        AbstractC0401u abstractC0401u = defaultInstanceMap.get(cls);
        if (abstractC0401u == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0401u = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException("Class initialization cannot fail.", e4);
            }
        }
        if (abstractC0401u == null) {
            abstractC0401u = (AbstractC0401u) ((AbstractC0401u) r0.b(cls)).e(6);
            if (abstractC0401u == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, abstractC0401u);
        }
        return abstractC0401u;
    }

    public static Object g(Method method, AbstractC0381a abstractC0381a, Object... objArr) {
        try {
            return method.invoke(abstractC0381a, objArr);
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e4);
        } catch (InvocationTargetException e5) {
            Throwable cause = e5.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static final boolean h(AbstractC0401u abstractC0401u, boolean z3) {
        byte bByteValue = ((Byte) abstractC0401u.e(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        V v4 = V.f6033c;
        v4.getClass();
        boolean zF = v4.a(abstractC0401u.getClass()).f(abstractC0401u);
        if (z3) {
            abstractC0401u.e(2);
        }
        return zF;
    }

    public static void l(Class cls, AbstractC0401u abstractC0401u) {
        abstractC0401u.j();
        defaultInstanceMap.put(cls, abstractC0401u);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0381a
    public final int a(Y y3) {
        int iH;
        int iH2;
        if (i()) {
            if (y3 == null) {
                V v4 = V.f6033c;
                v4.getClass();
                iH2 = v4.a(getClass()).h(this);
            } else {
                iH2 = y3.h(this);
            }
            if (iH2 >= 0) {
                return iH2;
            }
            throw new IllegalStateException(B.j.g(iH2, "serialized size must be non-negative, was "));
        }
        int i4 = this.memoizedSerializedSize;
        if ((i4 & Log.LOG_LEVEL_OFF) != Integer.MAX_VALUE) {
            return i4 & Log.LOG_LEVEL_OFF;
        }
        if (y3 == null) {
            V v5 = V.f6033c;
            v5.getClass();
            iH = v5.a(getClass()).h(this);
        } else {
            iH = y3.h(this);
        }
        m(iH);
        return iH;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0381a
    public final void b(C0392k c0392k) {
        V v4 = V.f6033c;
        v4.getClass();
        Y yA = v4.a(getClass());
        G g4 = c0392k.f6103c;
        if (g4 == null) {
            g4 = new G(c0392k);
        }
        yA.b(this, g4);
    }

    public final void c() {
        this.memoizedHashCode = 0;
    }

    public final void d() {
        m(Log.LOG_LEVEL_OFF);
    }

    public abstract Object e(int i4);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        V v4 = V.f6033c;
        v4.getClass();
        return v4.a(getClass()).e(this, (AbstractC0401u) obj);
    }

    public final int hashCode() {
        if (i()) {
            V v4 = V.f6033c;
            v4.getClass();
            return v4.a(getClass()).c(this);
        }
        if (this.memoizedHashCode == 0) {
            V v5 = V.f6033c;
            v5.getClass();
            this.memoizedHashCode = v5.a(getClass()).c(this);
        }
        return this.memoizedHashCode;
    }

    public final boolean i() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void j() {
        this.memoizedSerializedSize &= Log.LOG_LEVEL_OFF;
    }

    public final AbstractC0401u k() {
        return (AbstractC0401u) e(4);
    }

    public final void m(int i4) {
        if (i4 < 0) {
            throw new IllegalStateException(B.j.g(i4, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i4 & Log.LOG_LEVEL_OFF) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = N.f6011a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        N.c(this, sb, 0);
        return sb.toString();
    }
}
