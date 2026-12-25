package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class W implements V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static W f6228a;

    @Override // androidx.lifecycle.V
    public T a(Class cls) throws InvocationTargetException {
        E2.l.e("modelClass", cls);
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            E2.l.d("{\n            modelClass…).newInstance()\n        }", objNewInstance);
            return (T) objNewInstance;
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        } catch (InstantiationException e5) {
            throw new RuntimeException("Cannot create an instance of " + cls, e5);
        } catch (NoSuchMethodException e6) {
            throw new RuntimeException("Cannot create an instance of " + cls, e6);
        }
    }

    @Override // androidx.lifecycle.V
    public final T b(E2.f fVar, p066r1.d dVar) {
        return c(E1.b.K(fVar), dVar);
    }

    @Override // androidx.lifecycle.V
    public T c(Class cls, p066r1.c cVar) {
        E2.l.e("modelClass", cls);
        E2.l.e("extras", cVar);
        return a(cls);
    }
}
