package Z1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class Y extends T implements List, RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final W f5444e = new W(0, z0.f5540h);

    public static z0 m(Object[] objArr, int i4) {
        return i4 == 0 ? z0.f5540h : new z0(objArr, i4);
    }

    public static V n() {
        return new V(4);
    }

    public static Y o(Collection collection) {
        if (!(collection instanceof T)) {
            Object[] array = collection.toArray();
            AbstractC0374y.a(array, array.length);
            return m(array, array.length);
        }
        Y yA = ((T) collection).a();
        if (!yA.k()) {
            return yA;
        }
        Object[] array2 = yA.toArray(T.f5437d);
        return m(array2, array2.length);
    }

    public static z0 p(Object[] objArr) {
        if (objArr.length == 0) {
            return z0.f5540h;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        AbstractC0374y.a(objArr2, objArr2.length);
        return m(objArr2, objArr2.length);
    }

    public static z0 r() {
        return z0.f5540h;
    }

    public static z0 s(Long l4, Long l5, Long l6, Long l7, Long l8) {
        Object[] objArr = {l4, l5, l6, l7, l8};
        AbstractC0374y.a(objArr, 5);
        return m(objArr, 5);
    }

    public static z0 t(Object obj) {
        Object[] objArr = {obj};
        AbstractC0374y.a(objArr, 1);
        return m(objArr, 1);
    }

    public static z0 u(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        AbstractC0374y.a(objArr, 2);
        return m(objArr, 2);
    }

    public static z0 v(x0 x0Var, List list) {
        x0Var.getClass();
        if (list == null) {
            Iterator it = list.iterator();
            ArrayList arrayList = new ArrayList();
            it.getClass();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            list = arrayList;
        }
        Object[] array = list.toArray();
        AbstractC0374y.a(array, array.length);
        Arrays.sort(array, x0Var);
        return m(array, array.length);
    }

    @Override // Z1.T
    public final Y a() {
        return this;
    }

    @Override // java.util.List
    public final void add(int i4, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // Z1.T, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i4 = 0; i4 < size; i4++) {
                        if (p000a.a.f0(get(i4), list.get(i4))) {
                        }
                    }
                    return true;
                }
                Iterator it = iterator();
                Iterator it2 = list.iterator();
                while (it.hasNext()) {
                    if (it2.hasNext() && p000a.a.f0(it.next(), it2.next())) {
                    }
                }
                return !it2.hasNext();
            }
        }
        return false;
    }

    @Override // Z1.T
    public int g(Object[] objArr, int i4) {
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            objArr[i4 + i5] = get(i5);
        }
        return i4 + size;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i4 = 1;
        for (int i5 = 0; i5 < size; i5++) {
            i4 = ~(~(get(i5).hashCode() + (i4 * 31)));
        }
        return i4;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i4 = 0; i4 < size; i4++) {
            if (obj.equals(get(i4))) {
                return i4;
            }
        }
        return -1;
    }

    @Override // Z1.T, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // Z1.T
    /* JADX INFO: renamed from: l */
    public final O0 iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Method merged with bridge method: listIterator(I)Ljava/util/ListIterator; */
    @Override // java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final W listIterator(int i4) {
        android.support.v4.media.session.b.z(i4, size());
        return isEmpty() ? f5444e : new W(i4, this);
    }

    @Override // java.util.List
    public final Object remove(int i4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Method merged with bridge method: subList(II)Ljava/util/List; */
    @Override // java.util.List
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Y subList(int i4, int i5) {
        android.support.v4.media.session.b.A(i4, i5, size());
        int i6 = i5 - i4;
        if (i6 == size()) {
            return this;
        }
        return i6 == 0 ? z0.f5540h : new X(i4, i6, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ListIterator listIterator() {
        return listIterator(0);
    }
}
