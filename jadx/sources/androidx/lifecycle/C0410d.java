package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0410d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0410d f6239c = new C0410d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f6240a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f6241b = new HashMap();

    public static void b(HashMap map, C0409c c0409c, EnumC0420n enumC0420n, Class cls) {
        EnumC0420n enumC0420n2 = (EnumC0420n) map.get(c0409c);
        if (enumC0420n2 == null || enumC0420n == enumC0420n2) {
            if (enumC0420n2 == null) {
                map.put(c0409c, enumC0420n);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0409c.f6238b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0420n2 + ", new value " + enumC0420n);
    }

    public final C0408b a(Class cls, Method[] methodArr) {
        int i4;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f6240a;
        if (superclass != null) {
            C0408b c0408bA = (C0408b) map2.get(superclass);
            if (c0408bA == null) {
                c0408bA = a(superclass, null);
            }
            map.putAll(c0408bA.f6236b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0408b c0408bA2 = (C0408b) map2.get(cls2);
            if (c0408bA2 == null) {
                c0408bA2 = a(cls2, null);
            }
            for (Map.Entry entry : c0408bA2.f6236b.entrySet()) {
                b(map, (C0409c) entry.getKey(), (EnumC0420n) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e4) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e4);
            }
        }
        boolean z3 = false;
        for (Method method : methodArr) {
            InterfaceC0429x interfaceC0429x = (InterfaceC0429x) method.getAnnotation(InterfaceC0429x.class);
            if (interfaceC0429x != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i4 = 0;
                } else {
                    if (!InterfaceC0425t.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i4 = 1;
                }
                EnumC0420n enumC0420nValue = interfaceC0429x.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC0420n.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (enumC0420nValue != EnumC0420n.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i4 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(map, new C0409c(i4, method), enumC0420nValue, cls);
                z3 = true;
            }
        }
        C0408b c0408b = new C0408b(map);
        map2.put(cls, c0408b);
        this.f6241b.put(cls, Boolean.valueOf(z3));
        return c0408b;
    }
}
