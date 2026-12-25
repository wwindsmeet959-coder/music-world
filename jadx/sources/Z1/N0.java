package Z1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class N0 implements Iterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterator f5432d;

    public N0(Iterator it) {
        it.getClass();
        this.f5432d = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5432d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f5432d.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f5432d.remove();
    }
}
