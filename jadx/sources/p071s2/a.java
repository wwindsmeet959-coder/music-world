package p071s2;

import E2.l;
import T.x;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p013d1.AbstractC0551d;
import p013d1.L;
import p067r2.f;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f10703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f10706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f10707h;

    public a(Object[] objArr, int i4, int i5, a aVar, b bVar) {
        l.e("backing", objArr);
        l.e("root", bVar);
        this.f10703d = objArr;
        this.f10704e = i4;
        this.f10705f = i5;
        this.f10706g = aVar;
        this.f10707h = bVar;
        ((AbstractList) this).modCount = ((AbstractList) bVar).modCount;
    }

    @Override // p067r2.f
    public final int a() {
        k();
        return this.f10705f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        l();
        k();
        j(this.f10704e + this.f10705f, obj);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        l.e("elements", collection);
        l();
        k();
        int size = collection.size();
        i(this.f10704e + this.f10705f, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        l();
        k();
        n(this.f10704e, this.f10705f);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        k();
        if (obj != this) {
            if (obj instanceof List) {
                if (AbstractC0551d.c(this.f10703d, this.f10704e, this.f10705f, (List) obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p067r2.f
    public final Object g(int i4) {
        l();
        k();
        int i5 = this.f10705f;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(p046m0.a.d(i4, i5, "index: ", ", size: "));
        }
        return m(this.f10704e + i4);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        k();
        int i5 = this.f10705f;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(p046m0.a.d(i4, i5, "index: ", ", size: "));
        }
        return this.f10703d[this.f10704e + i4];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        k();
        Object[] objArr = this.f10703d;
        int i4 = this.f10705f;
        int iHashCode = 1;
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = objArr[this.f10704e + i5];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i4, Collection collection, int i5) {
        ((AbstractList) this).modCount++;
        b bVar = this.f10707h;
        a aVar = this.f10706g;
        if (aVar != null) {
            aVar.i(i4, collection, i5);
        } else {
            b bVar2 = b.f10708g;
            bVar.i(i4, collection, i5);
        }
        this.f10703d = bVar.f10709d;
        this.f10705f += i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        k();
        for (int i4 = 0; i4 < this.f10705f; i4++) {
            if (l.a(this.f10703d[this.f10704e + i4], obj)) {
                return i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        k();
        return this.f10705f == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i4, Object obj) {
        ((AbstractList) this).modCount++;
        b bVar = this.f10707h;
        a aVar = this.f10706g;
        if (aVar != null) {
            aVar.j(i4, obj);
        } else {
            b bVar2 = b.f10708g;
            bVar.j(i4, obj);
        }
        this.f10703d = bVar.f10709d;
        this.f10705f++;
    }

    public final void k() {
        if (((AbstractList) this.f10707h).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void l() {
        if (this.f10707h.f10711f) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        k();
        for (int i4 = this.f10705f - 1; i4 >= 0; i4--) {
            if (l.a(this.f10703d[this.f10704e + i4], obj)) {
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
        Object objM;
        ((AbstractList) this).modCount++;
        a aVar = this.f10706g;
        if (aVar != null) {
            objM = aVar.m(i4);
        } else {
            b bVar = b.f10708g;
            objM = this.f10707h.m(i4);
        }
        this.f10705f--;
        return objM;
    }

    public final void n(int i4, int i5) {
        if (i5 > 0) {
            ((AbstractList) this).modCount++;
        }
        a aVar = this.f10706g;
        if (aVar != null) {
            aVar.n(i4, i5);
        } else {
            b bVar = b.f10708g;
            this.f10707h.n(i4, i5);
        }
        this.f10705f -= i5;
    }

    public final int o(int i4, int i5, Collection collection, boolean z3) {
        int iO;
        a aVar = this.f10706g;
        if (aVar != null) {
            iO = aVar.o(i4, i5, collection, z3);
        } else {
            b bVar = b.f10708g;
            iO = this.f10707h.o(i4, i5, collection, z3);
        }
        if (iO > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f10705f -= iO;
        return iO;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        l();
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
        l();
        k();
        return o(this.f10704e, this.f10705f, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        l.e("elements", collection);
        l();
        k();
        return o(this.f10704e, this.f10705f, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        l();
        k();
        int i5 = this.f10705f;
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException(p046m0.a.d(i4, i5, "index: ", ", size: "));
        }
        Object[] objArr = this.f10703d;
        int i6 = this.f10704e;
        Object obj2 = objArr[i6 + i4];
        objArr[i6 + i4] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i4, int i5) {
        L.g(i4, i5, this.f10705f);
        return new a(this.f10703d, this.f10704e + i4, i5 - i4, this, this.f10707h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        l.e("array", objArr);
        k();
        int length = objArr.length;
        int i4 = this.f10705f;
        int i5 = this.f10704e;
        if (length < i4) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f10703d, i5, i4 + i5, objArr.getClass());
            l.d("copyOfRange(...)", objArrCopyOfRange);
            return objArrCopyOfRange;
        }
        k.y(0, i5, i4 + i5, this.f10703d, objArr);
        p016e1.f.q(objArr, this.f10705f);
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        k();
        return AbstractC0551d.d(this.f10703d, this.f10704e, this.f10705f, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        k();
        int i5 = this.f10705f;
        if (i4 < 0 || i4 > i5) {
            throw new IndexOutOfBoundsException(p046m0.a.d(i4, i5, "index: ", ", size: "));
        }
        return new x(this, i4);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i4, Object obj) {
        l();
        k();
        int i5 = this.f10705f;
        if (i4 >= 0 && i4 <= i5) {
            j(this.f10704e + i4, obj);
            return;
        }
        throw new IndexOutOfBoundsException(p046m0.a.d(i4, i5, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i4, Collection collection) {
        l.e("elements", collection);
        l();
        k();
        int i5 = this.f10705f;
        if (i4 >= 0 && i4 <= i5) {
            int size = collection.size();
            i(this.f10704e + i4, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(p046m0.a.d(i4, i5, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        k();
        Object[] objArr = this.f10703d;
        int i4 = this.f10705f;
        int i5 = this.f10704e;
        return k.E(objArr, i5, i4 + i5);
    }
}
