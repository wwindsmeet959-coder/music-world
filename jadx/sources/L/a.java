package L;

import E2.k;
import E2.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class a implements List, F2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f2470d;

    public a(d dVar) {
        this.f2470d = dVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f2470d.c(obj);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        d dVar = this.f2470d;
        return dVar.f(dVar.f2478f, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f2470d.h();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f2470d.i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        d dVar = this.f2470d;
        dVar.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!dVar.i(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        G2.a.h(i4, this);
        return this.f2470d.f2476d[i4];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f2470d.k(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f2470d.l();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(this, 0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        d dVar = this.f2470d;
        int i4 = dVar.f2478f;
        if (i4 > 0) {
            int i5 = i4 - 1;
            Object[] objArr = dVar.f2476d;
            while (!l.a(obj, objArr[i5])) {
                i5--;
                if (i5 < 0) {
                }
            }
            return i5;
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List
    public final ListIterator listIterator() {
        return new c(this, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f2470d.n(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        d dVar = this.f2470d;
        dVar.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i4 = dVar.f2478f;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            dVar.n(it.next());
        }
        return i4 != dVar.f2478f;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        d dVar = this.f2470d;
        int i4 = dVar.f2478f;
        for (int i5 = i4 - 1; -1 < i5; i5--) {
            if (!collection.contains(dVar.f2476d[i5])) {
                dVar.o(i5);
            }
        }
        return i4 != dVar.f2478f;
    }

    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        G2.a.h(i4, this);
        Object[] objArr = this.f2470d.f2476d;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f2470d.f2478f;
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        G2.a.i(this, i4, i5);
        return new b(this, i4, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return k.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List
    public final void add(int i4, Object obj) {
        this.f2470d.a(i4, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new c(this, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List
    public final Object remove(int i4) {
        G2.a.h(i4, this);
        return this.f2470d.o(i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return k.b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        return this.f2470d.f(i4, collection);
    }
}
