package Z1;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public final class K0 extends J0 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f5427d).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f5427d.iterator();
        it.getClass();
        Y1.f fVar = this.f5428e;
        fVar.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (fVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new K0(((SortedSet) this.f5427d).headSet(obj), this.f5428e);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.f5427d;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.f5428e.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new K0(((SortedSet) this.f5427d).subSet(obj, obj2), this.f5428e);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new K0(((SortedSet) this.f5427d).tailSet(obj), this.f5428e);
    }
}
