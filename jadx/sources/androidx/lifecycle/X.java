package androidx.lifecycle;

import I0.C0091h;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0091h f6229a;

    public X(P1.n nVar, V v4, p066r1.c cVar) {
        E2.l.e("defaultCreationExtras", cVar);
        this.f6229a = new C0091h(nVar, v4, cVar);
    }

    public final T a(E2.f fVar) {
        String str;
        Class cls = fVar.f870a;
        E2.l.e("jClass", cls);
        String canonicalName = null;
        if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            HashMap map = E2.f.f868c;
            if (zIsArray) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) map.get(componentType.getName())) != null) {
                    canonicalName = str.concat("Array");
                }
                if (canonicalName == null) {
                    canonicalName = "kotlin.Array";
                }
            } else {
                canonicalName = (String) map.get(cls.getName());
                if (canonicalName == null) {
                    canonicalName = cls.getCanonicalName();
                }
            }
        }
        if (canonicalName != null) {
            return this.f6229a.p(fVar, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
