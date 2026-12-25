package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class U extends W {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static U f6225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I0.E f6226d = new I0.E(11);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f6227b;

    public U(Application application) {
        this.f6227b = application;
    }

    @Override // androidx.lifecycle.W, androidx.lifecycle.V
    public final T a(Class cls) {
        E2.l.e("modelClass", cls);
        Application application = this.f6227b;
        if (application != null) {
            return d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.W, androidx.lifecycle.V
    public final T c(Class cls, p066r1.c cVar) {
        E2.l.e("modelClass", cls);
        E2.l.e("extras", cVar);
        if (this.f6227b != null) {
            return a(cls);
        }
        Application application = (Application) cVar.a(f6226d);
        if (application != null) {
            return d(cls, application);
        }
        if (AbstractC0407a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return super.a(cls);
    }

    public final T d(Class cls, Application application) {
        if (!AbstractC0407a.class.isAssignableFrom(cls)) {
            return super.a(cls);
        }
        try {
            T t4 = (T) cls.getConstructor(Application.class).newInstance(application);
            E2.l.d("{\n                try {\n…          }\n            }", t4);
            return t4;
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Cannot create an instance of " + cls, e4);
        } catch (InstantiationException e5) {
            throw new RuntimeException("Cannot create an instance of " + cls, e5);
        } catch (NoSuchMethodException e6) {
            throw new RuntimeException("Cannot create an instance of " + cls, e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException("Cannot create an instance of " + cls, e7);
        }
    }
}
