package I0;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1768b;

    public x(u... uVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (u uVar : uVarArr) {
            String strB = uVar.b();
            Object arrayList = linkedHashMap.get(strB);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strB, arrayList);
            }
            ((List) arrayList).add(uVar);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() != 1) {
                StringBuilder sb = new StringBuilder("'");
                sb.append(str);
                sb.append("' must be unique. Actual [ [");
                throw new IllegalArgumentException(B.j.m(sb, p067r2.l.M(list, null, null, null, null, 63), ']').toString());
            }
            p067r2.r.B(list, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(arrayList2);
        this.f1767a = arrayList3;
        int size = arrayList3.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((u) arrayList3.get(i4)).getClass();
        }
        this.f1768b = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && E2.l.a(this.f1767a, ((x) obj).f1767a);
    }

    public final int hashCode() {
        return this.f1767a.hashCode();
    }
}
