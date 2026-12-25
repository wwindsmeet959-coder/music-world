package M2;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Iterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterator f2556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f2557e;

    public p(i iVar) {
        this.f2557e = iVar;
        this.f2556d = ((j) iVar.f2548c).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2556d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f2557e.f2547b.invoke(this.f2556d.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
