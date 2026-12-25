package p3;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10029c;

    public i(ArrayList arrayList) {
        this.f10027a = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        E2.l.e("proxy", obj);
        E2.l.e("method", method);
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (E2.l.a(name, "supports") && E2.l.a(Boolean.TYPE, returnType)) {
            return Boolean.TRUE;
        }
        if (E2.l.a(name, "unsupported") && E2.l.a(Void.TYPE, returnType)) {
            this.f10028b = true;
            return null;
        }
        boolean zA = E2.l.a(name, "protocols");
        ArrayList arrayList = this.f10027a;
        if (zA && objArr.length == 0) {
            return arrayList;
        }
        if ((E2.l.a(name, "selectProtocol") || E2.l.a(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<*>", obj2);
                List list = (List) obj2;
                int size = list.size();
                if (size >= 0) {
                    int i4 = 0;
                    while (true) {
                        Object obj3 = list.get(i4);
                        E2.l.c("null cannot be cast to non-null type kotlin.String", obj3);
                        String str = (String) obj3;
                        if (arrayList.contains(str)) {
                            this.f10029c = str;
                            return str;
                        }
                        if (i4 != size) {
                            i4++;
                        }
                    }
                }
                String str2 = (String) arrayList.get(0);
                this.f10029c = str2;
                return str2;
            }
        }
        if ((!E2.l.a(name, "protocolSelected") && !E2.l.a(name, "selected")) || objArr.length != 1) {
            return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
        }
        Object obj4 = objArr[0];
        E2.l.c("null cannot be cast to non-null type kotlin.String", obj4);
        this.f10029c = (String) obj4;
        return null;
    }
}
