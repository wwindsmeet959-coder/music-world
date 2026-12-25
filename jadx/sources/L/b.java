package L;

import E2.k;
import E2.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements List, F2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2473f;

    public b(List list, int i4, int i5) {
        this.f2471d = list;
        this.f2472e = i4;
        this.f2473f = i5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i4 = this.f2473f;
        this.f2473f = i4 + 1;
        this.f2471d.add(i4, obj);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        this.f2471d.addAll(i4 + this.f2472e, collection);
        this.f2473f = collection.size() + this.f2473f;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i4 = this.f2473f - 1;
        int i5 = this.f2472e;
        if (i5 <= i4) {
            while (true) {
                this.f2471d.remove(i4);
                if (i4 == i5) {
                    break;
                } else {
                    i4--;
                }
            }
        }
        this.f2473f = i5;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i4 = this.f2473f;
        for (int i5 = this.f2472e; i5 < i4; i5++) {
            if (l.a(this.f2471d.get(i5), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object get(int i4) {
        G2.a.h(i4, this);
        return this.f2471d.get(i4 + this.f2472e);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i4 = this.f2473f;
        int i5 = this.f2472e;
        for (int i6 = i5; i6 < i4; i6++) {
            if (l.a(this.f2471d.get(i6), obj)) {
                return i6 - i5;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f2473f == this.f2472e;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(this, 0);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i4 = this.f2473f - 1;
        int i5 = this.f2472e;
        if (i5 > i4) {
            return -1;
        }
        while (!l.a(this.f2471d.get(i4), obj)) {
            if (i4 == i5) {
                return -1;
            }
            i4--;
        }
        return i4 - i5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List
    public final ListIterator listIterator() {
        return new c(this, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i4 = this.f2473f;
        for (int i5 = this.f2472e; i5 < i4; i5++) {
            ?? r4 = this.f2471d;
            if (l.a(r4.get(i5), obj)) {
                r4.remove(i5);
                this.f2473f--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i4 = this.f2473f;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i4 != this.f2473f;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i4 = this.f2473f;
        int i5 = i4 - 1;
        int i6 = this.f2472e;
        if (i6 <= i5) {
            while (true) {
                ?? r4 = this.f2471d;
                if (!collection.contains(r4.get(i5))) {
                    r4.remove(i5);
                    this.f2473f--;
                }
                if (i5 == i6) {
                    break;
                }
                i5--;
            }
        }
        return i4 != this.f2473f;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object set(int i4, Object obj) {
        G2.a.h(i4, this);
        return this.f2471d.set(i4 + this.f2472e, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f2473f - this.f2472e;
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
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final void add(int i4, Object obj) {
        this.f2471d.add(i4 + this.f2472e, obj);
        this.f2473f++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new c(this, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return k.b(this, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.f2471d.addAll(this.f2473f, collection);
        this.f2473f = collection.size() + this.f2473f;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object remove(int i4) {
        G2.a.h(i4, this);
        Object objRemove = this.f2471d.remove(i4 + this.f2472e);
        this.f2473f--;
        return objRemove;
    }
}
