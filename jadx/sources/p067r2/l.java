package p067r2;

import A.w;
import B.j;
import D2.c;
import android.support.v4.media.session.b;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import p016e1.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends r {
    public static ArrayList C(int i4, List list) {
        ArrayList arrayList;
        if (i4 <= 0 || i4 <= 0) {
            throw new IllegalArgumentException(j.j("size ", " must be greater than zero.", i4).toString());
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            arrayList = new ArrayList((size / i4) + (size % i4 == 0 ? 0 : 1));
            int i5 = 0;
            while (i5 >= 0 && i5 < size) {
                int i6 = size - i5;
                if (i4 <= i6) {
                    i6 = i4;
                }
                ArrayList arrayList2 = new ArrayList(i6);
                for (int i7 = 0; i7 < i6; i7++) {
                    arrayList2.add(list.get(i7 + i5));
                }
                arrayList.add(arrayList2);
                i5 += i4;
            }
        } else {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            E2.l.e("iterator", it);
            Iterator itU = !it.hasNext() ? s.f10569d : b.U(new B(i4, i4, it, null));
            while (itU.hasNext()) {
                arrayList.add((List) itU.next());
            }
        }
        return arrayList;
    }

    public static boolean D(Iterable iterable, Object obj) {
        int iIndexOf;
        E2.l.e("<this>", iterable);
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(obj);
        } else {
            int i4 = 0;
            for (Object obj2 : iterable) {
                if (i4 < 0) {
                    m.x();
                    throw null;
                }
                if (E2.l.a(obj, obj2)) {
                    iIndexOf = i4;
                } else {
                    i4++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    public static List E(List list) {
        E2.l.e("<this>", list);
        return Y(new LinkedHashSet(list));
    }

    public static List F(List list) {
        E2.l.e("<this>", list);
        int size = list.size() - 1;
        if (size <= 0) {
            return t.f10570d;
        }
        if (size == 1) {
            return f.l(N(list));
        }
        ArrayList arrayList = new ArrayList(size);
        if (list instanceof RandomAccess) {
            int size2 = list.size();
            for (int i4 = 1; i4 < size2; i4++) {
                arrayList.add(list.get(i4));
            }
        } else {
            ListIterator listIterator = list.listIterator(1);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static Object G(Iterable iterable) {
        E2.l.e("<this>", iterable);
        if (iterable instanceof List) {
            return H((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object H(List list) {
        E2.l.e("<this>", list);
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object I(List list) {
        E2.l.e("<this>", list);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object J(int i4, List list) {
        E2.l.e("<this>", list);
        if (i4 < 0 || i4 >= list.size()) {
            return null;
        }
        return list.get(i4);
    }

    public static final void K(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i4, CharSequence charSequence4, c cVar) {
        E2.l.e("<this>", iterable);
        E2.l.e("separator", charSequence);
        E2.l.e("prefix", charSequence2);
        E2.l.e("postfix", charSequence3);
        E2.l.e("truncated", charSequence4);
        sb.append(charSequence2);
        int i5 = 0;
        for (Object obj : iterable) {
            i5++;
            if (i5 > 1) {
                sb.append(charSequence);
            }
            if (i4 >= 0 && i5 > i4) {
                break;
            } else {
                E1.b.s(sb, obj, cVar);
            }
        }
        if (i4 >= 0 && i5 > i4) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static /* synthetic */ void L(List list, StringBuilder sb, w wVar, int i4) {
        if ((i4 & 64) != 0) {
            wVar = null;
        }
        K(list, sb, "\n", "", "", -1, "...", wVar);
    }

    public static String M(Iterable iterable, String str, String str2, String str3, c cVar, int i4) {
        if ((i4 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i4 & 2) != 0 ? "" : str2;
        String str6 = (i4 & 4) != 0 ? "" : str3;
        if ((i4 & 32) != 0) {
            cVar = null;
        }
        E2.l.e("<this>", iterable);
        E2.l.e("separator", str4);
        E2.l.e("prefix", str5);
        E2.l.e("postfix", str6);
        StringBuilder sb = new StringBuilder();
        K(iterable, sb, str4, str5, str6, -1, "...", cVar);
        String string = sb.toString();
        E2.l.d("toString(...)", string);
        return string;
    }

    public static Object N(List list) {
        E2.l.e("<this>", list);
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(m.t(list));
    }

    public static Object O(List list) {
        E2.l.e("<this>", list);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static ArrayList P(List list, Object obj) {
        E2.l.e("<this>", list);
        ArrayList arrayList = new ArrayList(n.y(list, 10));
        boolean z3 = false;
        for (Object obj2 : list) {
            boolean z4 = true;
            if (!z3 && E2.l.a(obj2, obj)) {
                z3 = true;
                z4 = false;
            }
            if (z4) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static ArrayList Q(Collection collection, List list) {
        E2.l.e("<this>", collection);
        E2.l.e("elements", list);
        ArrayList arrayList = new ArrayList(list.size() + collection.size());
        arrayList.addAll(collection);
        arrayList.addAll(list);
        return arrayList;
    }

    public static ArrayList R(List list, Object obj) {
        E2.l.e("<this>", list);
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(obj);
        return arrayList;
    }

    public static List S(Iterable iterable) {
        E2.l.e("<this>", iterable);
        if (!(iterable instanceof Collection)) {
            List listA0 = a0(iterable);
            q.z(listA0);
            return listA0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return Y(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        E2.l.e("<this>", comparableArr);
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return k.u(array);
    }

    public static List T(Iterable iterable, Comparator comparator) {
        E2.l.e("<this>", iterable);
        if (!(iterable instanceof Collection)) {
            List listA0 = a0(iterable);
            q.A(listA0, comparator);
            return listA0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return Y(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        E2.l.e("<this>", array);
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return k.u(array);
    }

    public static List U(Iterable iterable, int i4) {
        E2.l.e("<this>", iterable);
        if (i4 < 0) {
            throw new IllegalArgumentException(j.j("Requested element count ", " is less than zero.", i4).toString());
        }
        if (i4 == 0) {
            return t.f10570d;
        }
        if (iterable instanceof Collection) {
            if (i4 >= ((Collection) iterable).size()) {
                return Y(iterable);
            }
            if (i4 == 1) {
                return f.l(G(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i4);
        Iterator it = iterable.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i5++;
            if (i5 == i4) {
                break;
            }
        }
        return m.w(arrayList);
    }

    public static List V(int i4, ArrayList arrayList) {
        if (i4 < 0) {
            throw new IllegalArgumentException(j.j("Requested element count ", " is less than zero.", i4).toString());
        }
        if (i4 == 0) {
            return t.f10570d;
        }
        int size = arrayList.size();
        if (i4 >= size) {
            return Y(arrayList);
        }
        if (i4 == 1) {
            return f.l(N(arrayList));
        }
        ArrayList arrayList2 = new ArrayList(i4);
        for (int i5 = size - i4; i5 < size; i5++) {
            arrayList2.add(arrayList.get(i5));
        }
        return arrayList2;
    }

    public static final void W(Iterable iterable, AbstractCollection abstractCollection) {
        E2.l.e("<this>", iterable);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static int[] X(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            iArr[i4] = ((Number) it.next()).intValue();
            i4++;
        }
        return iArr;
    }

    public static List Y(Iterable iterable) {
        E2.l.e("<this>", iterable);
        if (!(iterable instanceof Collection)) {
            return m.w(a0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return t.f10570d;
        }
        if (size != 1) {
            return Z(collection);
        }
        return f.l(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static ArrayList Z(Collection collection) {
        E2.l.e("<this>", collection);
        return new ArrayList(collection);
    }

    public static final List a0(Iterable iterable) {
        E2.l.e("<this>", iterable);
        if (iterable instanceof Collection) {
            return Z((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        W(iterable, arrayList);
        return arrayList;
    }

    public static Set b0(Iterable iterable) {
        E2.l.e("<this>", iterable);
        boolean z3 = iterable instanceof Collection;
        v vVar = v.f10572d;
        if (!z3) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            W(iterable, linkedHashSet);
            int size = linkedHashSet.size();
            if (size == 0) {
                return vVar;
            }
            if (size != 1) {
                return linkedHashSet;
            }
            Set setSingleton = Collections.singleton(linkedHashSet.iterator().next());
            E2.l.d("singleton(...)", setSingleton);
            return setSingleton;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return vVar;
        }
        if (size2 != 1) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(x.n(collection.size()));
            W(iterable, linkedHashSet2);
            return linkedHashSet2;
        }
        Set setSingleton2 = Collections.singleton(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        E2.l.d("singleton(...)", setSingleton2);
        return setSingleton2;
    }
}
