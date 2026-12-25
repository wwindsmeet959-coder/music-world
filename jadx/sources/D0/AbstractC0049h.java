package D0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: D0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0049h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0048g f659a = new C0048g("", null, 6);

    public static final ArrayList a(List list, int i4, int i5) {
        if (i4 > i5) {
            throw new IllegalArgumentException(("start (" + i4 + ") should be less than or equal to end (" + i5 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            Object obj = list.get(i6);
            C0046e c0046e = (C0046e) obj;
            if (c(i4, i5, c0046e.f652b, c0046e.f653c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i7 = 0; i7 < size2; i7++) {
            C0046e c0046e2 = (C0046e) arrayList.get(i7);
            arrayList2.add(new C0046e(c0046e2.f651a, Math.max(i4, c0046e2.f652b) - i4, Math.min(i5, c0046e2.f653c) - i4, c0046e2.f654d));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    public static final List b(C0048g c0048g, int i4, int i5) {
        List list;
        if (i4 == i5 || (list = c0048g.f656b) == null) {
            return null;
        }
        if (i4 == 0 && i5 >= c0048g.f655a.length()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            Object obj = list.get(i6);
            C0046e c0046e = (C0046e) obj;
            if (c(i4, i5, c0046e.f652b, c0046e.f653c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i7 = 0; i7 < size2; i7++) {
            C0046e c0046e2 = (C0046e) arrayList.get(i7);
            arrayList2.add(new C0046e(c0046e2.f651a, E1.b.C(c0046e2.f652b, i4, i5) - i4, E1.b.C(c0046e2.f653c, i4, i5) - i4));
        }
        return arrayList2;
    }

    public static final boolean c(int i4, int i5, int i6, int i7) {
        if (Math.max(i4, i6) < Math.min(i5, i7)) {
            return true;
        }
        if (i4 <= i6 && i7 <= i5) {
            if (i5 != i7) {
                return true;
            }
            if ((i6 == i7) == (i4 == i5)) {
                return true;
            }
        }
        if (i6 <= i4 && i5 <= i7) {
            if (i7 != i5) {
                return true;
            }
            if ((i4 == i5) == (i6 == i7)) {
                return true;
            }
        }
        return false;
    }
}
