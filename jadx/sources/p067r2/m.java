package p067r2;

import E2.l;
import java.util.ArrayList;
import java.util.List;
import p013d1.L;
import p016e1.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends f {
    public static ArrayList r(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new i(objArr, true));
    }

    public static int s(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        l.e("<this>", arrayList);
        int size2 = arrayList.size();
        int i4 = 0;
        if (size < 0) {
            throw new IllegalArgumentException("fromIndex (0) is greater than toIndex (" + size + ").");
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
        }
        int i5 = size - 1;
        while (i4 <= i5) {
            int i6 = (i4 + i5) >>> 1;
            int iH = L.h((Comparable) arrayList.get(i6), comparable);
            if (iH < 0) {
                i4 = i6 + 1;
            } else {
                if (iH <= 0) {
                    return i6;
                }
                i5 = i6 - 1;
            }
        }
        return -(i4 + 1);
    }

    public static int t(List list) {
        l.e("<this>", list);
        return list.size() - 1;
    }

    public static List u(Object... objArr) {
        l.e("elements", objArr);
        return objArr.length > 0 ? k.u(objArr) : t.f10570d;
    }

    public static ArrayList v(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new i(objArr, true));
    }

    public static final List w(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : f.l(list.get(0));
        }
        return t.f10570d;
    }

    public static void x() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
