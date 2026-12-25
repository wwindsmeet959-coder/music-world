package Z1;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: renamed from: Z1.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0374y {
    public static void a(Object[] objArr, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            if (objArr[i5] == null) {
                throw new NullPointerException(B.j.g(i5, "at index "));
            }
        }
    }

    public static void b(int i4, String str) {
        if (i4 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i4);
    }

    public static boolean c(N0 n4, Object obj) {
        Iterator it = n4.f5432d;
        if (obj == null) {
            while (it.hasNext()) {
                if (n4.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(n4.next())) {
                return true;
            }
        }
        return false;
    }

    public static Object d(int i4) {
        if (i4 < 2 || i4 > 1073741824 || Integer.highestOneBit(i4) != i4) {
            throw new IllegalArgumentException(B.j.g(i4, "must be power of 2 between 2^1 and 2^30: "));
        }
        if (i4 <= 256) {
            return new byte[i4];
        }
        return i4 <= 65536 ? new short[i4] : new int[i4];
    }

    public static boolean e(Object obj, Map map) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static boolean f(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static J0 g(Set set, Y1.f fVar) {
        if (!(set instanceof SortedSet)) {
            if (!(set instanceof J0)) {
                set.getClass();
                return new J0(set, fVar);
            }
            J0 j4 = (J0) set;
            Y1.f fVar2 = j4.f5428e;
            fVar2.getClass();
            return new J0(j4.f5427d, new Y1.g(Arrays.asList(fVar2, fVar)));
        }
        Set set2 = (SortedSet) set;
        if (!(set2 instanceof J0)) {
            set2.getClass();
            return new K0(set2, fVar);
        }
        J0 j5 = (J0) set2;
        Y1.f fVar3 = j5.f5428e;
        fVar3.getClass();
        return new K0((SortedSet) j5.f5427d, new Y1.g(Arrays.asList(fVar3, fVar)));
    }

    public static Object h(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static int i(Set set) {
        Iterator it = set.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i4 = ~(~(i4 + (next != null ? next.hashCode() : 0)));
        }
        return i4;
    }

    public static I0 j(AbstractC0353i0 abstractC0353i0, AbstractC0353i0 abstractC0353i1) {
        android.support.v4.media.session.b.y("set1", abstractC0353i0);
        android.support.v4.media.session.b.y("set2", abstractC0353i1);
        return new I0(abstractC0353i0, abstractC0353i1);
    }

    public static int k(int i4, int i5, int i6) {
        return (i4 & (~i6)) | (i5 & i6);
    }

    public static int l(int i4) {
        return (i4 + 1) * (i4 < 32 ? 4 : 2);
    }

    public static int m(Object obj, Object obj2, int i4, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iQ = q(obj);
        int i5 = iQ & i4;
        int iR = r(i5, obj3);
        if (iR == 0) {
            return -1;
        }
        int i6 = ~i4;
        int i7 = iQ & i6;
        int i8 = -1;
        while (true) {
            int i9 = iR - 1;
            int i10 = iArr[i9];
            if ((i10 & i6) == i7 && p000a.a.f0(obj, objArr[i9]) && (objArr2 == null || p000a.a.f0(obj2, objArr2[i9]))) {
                int i11 = i10 & i4;
                if (i8 == -1) {
                    s(i5, i11, obj3);
                } else {
                    iArr[i8] = k(iArr[i8], i11, i4);
                }
                return i9;
            }
            int i12 = i10 & i4;
            if (i12 == 0) {
                return -1;
            }
            i8 = i9;
            iR = i12;
        }
    }

    public static boolean n(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof v0) {
            collection = ((v0) collection).elementSet();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= set.remove(it.next());
            }
            return zRemove;
        }
        Iterator it2 = set.iterator();
        collection.getClass();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                zRemove = true;
            }
        }
        return zRemove;
    }

    public static void o(List list, Y1.f fVar, int i4, int i5) {
        for (int size = list.size() - 1; size > i5; size--) {
            if (fVar.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i6 = i5 - 1; i6 >= i4; i6--) {
            list.remove(i6);
        }
    }

    public static int p(int i4) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i4) * (-862048943)), 15)) * 461845907);
    }

    public static int q(Object obj) {
        return p(obj == null ? 0 : obj.hashCode());
    }

    public static int r(int i4, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i4] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i4] & 65535 : ((int[]) obj)[i4];
    }

    public static void s(int i4, int i5, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i4] = (byte) i5;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i4] = (short) i5;
        } else {
            ((int[]) obj)[i4] = i5;
        }
    }

    public static int t(int i4) {
        int iMax = Math.max(i4 + 1, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax > ((int) (1.0d * ((double) iHighestOneBit)))) {
            int i5 = iHighestOneBit << 1;
            if (i5 <= 0) {
                i5 = 1073741824;
            }
            iHighestOneBit = i5;
        }
        return Math.max(4, iHighestOneBit);
    }

    public static String u(Map map) {
        int size = map.size();
        b(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z3 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z3) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z3 = false;
        }
        sb.append('}');
        return sb.toString();
    }

    public static AbstractList v(List list, Y1.d dVar) {
        return list instanceof RandomAccess ? new p0(list, dVar) : new q0(list, dVar);
    }
}
