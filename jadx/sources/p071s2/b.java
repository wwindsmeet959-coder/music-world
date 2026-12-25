package p071s2;

import E2.l;
import T.x;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p013d1.AbstractC0551d;
import p013d1.L;
import p046m0.a;
import p067r2.f;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f10708g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f10709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10711f;

    static {
        b bVar = new b(0);
        bVar.f10711f = true;
        f10708g = bVar;
    }

    public b(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f10709d = new Object[i4];
    }

    @Override // p067r2.f
    public final int a() {
        return this.f10710e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        k();
        int i4 = this.f10710e;
        ((AbstractList) this).modCount++;
        l(i4, 1);
        this.f10709d[i4] = obj;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        l.e("elements", collection);
        k();
        int size = collection.size();
        i(this.f10710e, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        k();
        n(0, this.f10710e);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            if (!AbstractC0551d.c(this.f10709d, 0, this.f10710e, (List) obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // p067r2.f
    public final Object g(int i4) {
        k();
        int i5 = this.f10710e;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(a.d(i4, i5, "index: ", ", size: "));
        }
        return m(i4);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        int i5 = this.f10710e;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(a.d(i4, i5, "index: ", ", size: "));
        }
        return this.f10709d[i4];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f10709d;
        int i4 = this.f10710e;
        int iHashCode = 1;
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = objArr[i5];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i4, Collection collection, int i5) {
        ((AbstractList) this).modCount++;
        l(i4, i5);
        Iterator it = collection.iterator();
        for (int i6 = 0; i6 < i5; i6++) {
            this.f10709d[i4 + i6] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i4 = 0; i4 < this.f10710e; i4++) {
            if (l.a(this.f10709d[i4], obj)) {
                return i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f10710e == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i4, Object obj) {
        ((AbstractList) this).modCount++;
        l(i4, 1);
        this.f10709d[i4] = obj;
    }

    public final void k() {
        if (this.f10711f) {
            throw new UnsupportedOperationException();
        }
    }

    public final void l(int i4, int i5) {
        int i6 = this.f10710e + i5;
        if (i6 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f10709d;
        if (i6 > objArr.length) {
            int length = objArr.length;
            int i7 = length + (length >> 1);
            if (i7 - i6 < 0) {
                i7 = i6;
            }
            if (i7 - 2147483639 > 0) {
                i7 = i6 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i7);
            l.d("copyOf(...)", objArrCopyOf);
            this.f10709d = objArrCopyOf;
        }
        Object[] objArr2 = this.f10709d;
        k.y(i4 + i5, i4, this.f10710e, objArr2, objArr2);
        this.f10710e += i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i4 = this.f10710e - 1; i4 >= 0; i4--) {
            if (l.a(this.f10709d[i4], obj)) {
                return i4;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final Object m(int i4) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f10709d;
        Object obj = objArr[i4];
        k.y(i4, i4 + 1, this.f10710e, objArr, objArr);
        Object[] objArr2 = this.f10709d;
        int i5 = this.f10710e - 1;
        l.e("<this>", objArr2);
        objArr2[i5] = null;
        this.f10710e--;
        return obj;
    }

    public final void n(int i4, int i5) {
        if (i5 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f10709d;
        k.y(i4, i4 + i5, this.f10710e, objArr, objArr);
        Object[] objArr2 = this.f10709d;
        int i6 = this.f10710e;
        AbstractC0551d.p(objArr2, i6 - i5, i6);
        this.f10710e -= i5;
    }

    public final int o(int i4, int i5, Collection collection, boolean z3) {
        int i6 = 0;
        int i7 = 0;
        while (i6 < i5) {
            int i8 = i4 + i6;
            if (collection.contains(this.f10709d[i8]) == z3) {
                Object[] objArr = this.f10709d;
                i6++;
                objArr[i7 + i4] = objArr[i8];
                i7++;
            } else {
                i6++;
            }
        }
        int i9 = i5 - i7;
        Object[] objArr2 = this.f10709d;
        k.y(i4 + i7, i5 + i4, this.f10710e, objArr2, objArr2);
        Object[] objArr3 = this.f10709d;
        int i10 = this.f10710e;
        AbstractC0551d.p(objArr3, i10 - i9, i10);
        if (i9 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f10710e -= i9;
        return i9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        k();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            g(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        l.e("elements", collection);
        k();
        return o(0, this.f10710e, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        l.e("elements", collection);
        k();
        return o(0, this.f10710e, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        k();
        int i5 = this.f10710e;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(a.d(i4, i5, "index: ", ", size: "));
        }
        Object[] objArr = this.f10709d;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i4, int i5) {
        L.g(i4, i5, this.f10710e);
        return new a(this.f10709d, i4, i5 - i4, null, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        l.e("array", objArr);
        int length = objArr.length;
        int i4 = this.f10710e;
        if (length < i4) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f10709d, 0, i4, objArr.getClass());
            l.d("copyOfRange(...)", objArrCopyOfRange);
            return objArrCopyOfRange;
        }
        k.y(0, 0, i4, this.f10709d, objArr);
        p016e1.f.q(objArr, this.f10710e);
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC0551d.d(this.f10709d, 0, this.f10710e, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        int i5 = this.f10710e;
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(a.d(i4, i5, "index: ", ", size: "));
        }
        return new x(this, i4);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        l.e("elements", collection);
        k();
        int i5 = this.f10710e;
        if (i4 >= 0 && i4 <= i5) {
            int size = collection.size();
            i(i4, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(a.d(i4, i5, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return k.E(this.f10709d, 0, this.f10710e);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        k();
        int i5 = this.f10710e;
        if (i4 >= 0 && i4 <= i5) {
            ((AbstractList) this).modCount++;
            l(i4, 1);
            this.f10709d[i4] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(a.d(i4, i5, "index: ", ", size: "));
    }
}
