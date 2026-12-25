package N;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends p067r2.d implements List, Collection, F2.a {
    @Override // p067r2.AbstractC0750a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p067r2.AbstractC0750a, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract c g(int i4, Object obj);

    public abstract c h(Object obj);

    public c i(Collection collection) {
        f fVarJ = j();
        fVarJ.addAll(collection);
        return fVarJ.h();
    }

    @Override // p067r2.d, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public abstract f j();

    public abstract c k(b bVar);

    public abstract c l(int i4);

    @Override // p067r2.d, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public abstract c m(int i4, Object obj);

    @Override // p067r2.d, java.util.List
    public final List subList(int i4, int i5) {
        return new M.a(this, i4, i5);
    }
}
