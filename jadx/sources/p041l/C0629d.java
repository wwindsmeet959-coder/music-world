package p041l;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: l.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0629d implements Collection {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0630e f8737d;

    public C0629d(C0630e c0630e) {
        this.f8737d = c0630e;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f8737d.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f8737d.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f8737d.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0626a(this.f8737d, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C0630e c0630e = this.f8737d;
        int iA = c0630e.a(obj);
        if (iA < 0) {
            return false;
        }
        c0630e.i(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C0630e c0630e = this.f8737d;
        int i4 = c0630e.f8740f;
        int i5 = 0;
        boolean z3 = false;
        while (i5 < i4) {
            if (collection.contains(c0630e.k(i5))) {
                c0630e.i(i5);
                i5--;
                i4--;
                z3 = true;
            }
            i5++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C0630e c0630e = this.f8737d;
        int i4 = c0630e.f8740f;
        int i5 = 0;
        boolean z3 = false;
        while (i5 < i4) {
            if (!collection.contains(c0630e.k(i5))) {
                c0630e.i(i5);
                i5--;
                i4--;
                z3 = true;
            }
            i5++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f8737d.f8740f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection
    public final Object[] toArray() {
        C0630e c0630e = this.f8737d;
        int i4 = c0630e.f8740f;
        Object[] objArr = new Object[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = c0630e.k(i5);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C0630e c0630e = this.f8737d;
        int i4 = c0630e.f8740f;
        if (objArr.length < i4) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = c0630e.k(i5);
        }
        if (objArr.length > i4) {
            objArr[i4] = null;
        }
        return objArr;
    }
}
