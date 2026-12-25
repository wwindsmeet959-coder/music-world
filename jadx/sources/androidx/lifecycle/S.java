package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f6222a = p067r2.m.u(Application.class, K.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f6223b = p016e1.f.l(K.class);

    public static final Constructor a(Class cls, List list) {
        E2.l.e("modelClass", cls);
        E2.l.e("signature", list);
        Constructor<?>[] constructors = cls.getConstructors();
        E2.l.d("modelClass.constructors", constructors);
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            E2.l.d("constructor.parameterTypes", parameterTypes);
            List listK = p067r2.k.K(parameterTypes);
            if (list.equals(listK)) {
                return constructor;
            }
            if (list.size() == listK.size() && listK.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final T b(Class cls, Constructor constructor, Object... objArr) {
        E2.l.e("modelClass", cls);
        try {
            return (T) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Failed to access " + cls, e4);
        } catch (InstantiationException e5) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e5);
        } catch (InvocationTargetException e6) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e6.getCause());
        }
    }
}
