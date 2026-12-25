package R2;

import Q2.C0175t;
import Q2.InterfaceC0176u;
import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import p079u2.i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends p079u2.a implements InterfaceC0176u {
    private volatile Object _preHandler;

    public b() {
        super(C0175t.f2991d);
        this._preHandler = this;
    }

    @Override // Q2.InterfaceC0176u
    public void G(Throwable th, i iVar) {
        Method declaredMethod;
        if (Build.VERSION.SDK_INT < 28) {
            Object obj = this._preHandler;
            if (obj != this) {
                declaredMethod = (Method) obj;
            } else {
                try {
                    declaredMethod = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", null);
                    if (!Modifier.isPublic(declaredMethod.getModifiers()) || !Modifier.isStatic(declaredMethod.getModifiers())) {
                        declaredMethod = null;
                    }
                } catch (Throwable unused) {
                }
                this._preHandler = declaredMethod;
            }
            Object objInvoke = declaredMethod != null ? declaredMethod.invoke(null, null) : null;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = objInvoke instanceof Thread.UncaughtExceptionHandler ? (Thread.UncaughtExceptionHandler) objInvoke : null;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
            }
        }
    }
}
