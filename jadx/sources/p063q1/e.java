package p063q1;

import E2.l;
import J.AbstractC0128p0;
import J.Y0;
import androidx.lifecycle.InterfaceC0425t;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import p064q2.a;
import p064q2.c;
import p064q2.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC0128p0 f10118a;

    static {
        Object objB;
        try {
            ClassLoader classLoader = InterfaceC0425t.class.getClassLoader();
            l.b(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof AbstractC0128p0) {
                        objB = (AbstractC0128p0) objInvoke;
                        break;
                    }
                } else if (!(annotations[i4] instanceof c)) {
                    i4++;
                }
                objB = null;
                break;
            }
        } catch (Throwable th) {
            objB = a.b(th);
        }
        AbstractC0128p0 y3 = (AbstractC0128p0) (objB instanceof k ? null : objB);
        if (y3 == null) {
            y3 = new Y0(d.f10117e);
        }
        f10118a = y3;
    }
}
