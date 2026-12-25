package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0408b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f6235a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f6236b;

    public C0408b(HashMap map) {
        this.f6236b = map;
        for (Map.Entry entry : map.entrySet()) {
            EnumC0420n enumC0420n = (EnumC0420n) entry.getValue();
            List arrayList = (List) this.f6235a.get(enumC0420n);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f6235a.put(enumC0420n, arrayList);
            }
            arrayList.add((C0409c) entry.getKey());
        }
    }

    public static void a(List list, InterfaceC0425t interfaceC0425t, EnumC0420n enumC0420n, InterfaceC0424s interfaceC0424s) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0409c c0409c = (C0409c) list.get(size);
                c0409c.getClass();
                try {
                    int i4 = c0409c.f6237a;
                    Method method = c0409c.f6238b;
                    if (i4 == 0) {
                        method.invoke(interfaceC0424s, null);
                    } else if (i4 == 1) {
                        method.invoke(interfaceC0424s, interfaceC0425t);
                    } else if (i4 == 2) {
                        method.invoke(interfaceC0424s, interfaceC0425t, enumC0420n);
                    }
                } catch (IllegalAccessException e4) {
                    throw new RuntimeException(e4);
                } catch (InvocationTargetException e5) {
                    throw new RuntimeException("Failed to call observer method", e5.getCause());
                }
            }
        }
    }
}
