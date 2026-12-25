package p041l;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: l.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0627b implements Set {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0630e f8732d;

    public C0627b(C0630e c0630e) {
        this.f8732d = c0630e;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f8732d.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f8732d.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f8732d.b(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        C0630e c0630e = this.f8732d;
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (c0630e.f8740f == set.size() && c0630e.b(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C0630e c0630e = this.f8732d;
        int iHashCode = 0;
        for (int i4 = c0630e.f8740f - 1; i4 >= 0; i4--) {
            Object objG = c0630e.g(i4);
            iHashCode += objG == null ? 0 : objG.hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f8732d.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0626a(this.f8732d, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C0630e c0630e = this.f8732d;
        int iE = c0630e.e(obj);
        if (iE < 0) {
            return false;
        }
        c0630e.i(iE);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        C0630e c0630e = this.f8732d;
        int i4 = c0630e.f8740f;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c0630e.remove(it.next());
        }
        return i4 != c0630e.f8740f;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C0630e c0630e = this.f8732d;
        int i4 = c0630e.f8740f;
        for (int i5 = i4 - 1; i5 >= 0; i5--) {
            if (!collection.contains(c0630e.g(i5))) {
                c0630e.i(i5);
            }
        }
        return i4 != c0630e.f8740f;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f8732d.f8740f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C0630e c0630e = this.f8732d;
        int i4 = c0630e.f8740f;
        Object[] objArr = new Object[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = c0630e.g(i5);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C0630e c0630e = this.f8732d;
        int i4 = c0630e.f8740f;
        if (objArr.length < i4) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = c0630e.g(i5);
        }
        if (objArr.length > i4) {
            objArr[i4] = null;
        }
        return objArr;
    }
}
