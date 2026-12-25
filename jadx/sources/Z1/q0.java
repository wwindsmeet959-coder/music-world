package Z1;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends AbstractSequentialList implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f5513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Y1.d f5514e;

    public q0(List list, Y1.d dVar) {
        list.getClass();
        this.f5513d = list;
        this.f5514e = dVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f5513d.isEmpty();
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i4) {
        return new C0365o0(this, this.f5513d.listIterator(i4), 1);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i4, int i5) {
        this.f5513d.subList(i4, i5).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5513d.size();
    }
}
