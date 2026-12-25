package p067r2;

import E2.l;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import p018f.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class A extends b {
    public static LinkedHashSet o(Set set, Object obj) {
        l.e("<this>", set);
        LinkedHashSet linkedHashSet = new LinkedHashSet(x.n(set.size()));
        boolean z3 = false;
        for (Object obj2 : set) {
            boolean z4 = true;
            if (!z3 && l.a(obj2, obj)) {
                z3 = true;
                z4 = false;
            }
            if (z4) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static Set p(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return v.f10572d;
        }
        if (length == 1) {
            Set setSingleton = Collections.singleton(objArr[0]);
            l.d("singleton(...)", setSingleton);
            return setSingleton;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(x.n(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }
}
