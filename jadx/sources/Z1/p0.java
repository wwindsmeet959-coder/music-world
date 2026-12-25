package Z1;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f5509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Y1.d f5510e;

    public p0(List list, Y1.d dVar) {
        list.getClass();
        this.f5509d = list;
        this.f5510e = dVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        return this.f5510e.apply(this.f5509d.get(i4));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f5509d.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        return new C0365o0(this, this.f5509d.listIterator(i4), 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i4) {
        return this.f5510e.apply(this.f5509d.remove(i4));
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i5) {
        this.f5509d.subList(i4, i5).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5509d.size();
    }
}
