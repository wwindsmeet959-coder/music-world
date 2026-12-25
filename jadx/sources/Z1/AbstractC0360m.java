package Z1;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: renamed from: Z1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0360m extends AbstractCollection {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Collection f5498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC0360m f5499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Collection f5500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AbstractC0367q f5501h;

    public AbstractC0360m(AbstractC0367q abstractC0367q, Object obj, Collection collection, AbstractC0360m abstractC0360m) {
        this.f5501h = abstractC0367q;
        this.f5497d = obj;
        this.f5498e = collection;
        this.f5499f = abstractC0360m;
        this.f5500g = abstractC0360m == null ? null : abstractC0360m.f5498e;
    }

    public final void a() {
        AbstractC0360m abstractC0360m = this.f5499f;
        if (abstractC0360m != null) {
            abstractC0360m.a();
        } else {
            this.f5501h.f5511h.put(this.f5497d, this.f5498e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        g();
        boolean zIsEmpty = this.f5498e.isEmpty();
        boolean zAdd = this.f5498e.add(obj);
        if (zAdd) {
            this.f5501h.f5512i++;
            if (zIsEmpty) {
                a();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f5498e.addAll(collection);
        if (zAddAll) {
            this.f5501h.f5512i += this.f5498e.size() - size;
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f5498e.clear();
        this.f5501h.f5512i -= size;
        h();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        g();
        return this.f5498e.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        g();
        return this.f5498e.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        g();
        return this.f5498e.equals(obj);
    }

    public final void g() {
        Collection collection;
        AbstractC0360m abstractC0360m = this.f5499f;
        if (abstractC0360m != null) {
            abstractC0360m.g();
            if (abstractC0360m.f5498e != this.f5500g) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f5498e.isEmpty() || (collection = (Collection) this.f5501h.f5511h.get(this.f5497d)) == null) {
                return;
            }
            this.f5498e = collection;
        }
    }

    public final void h() {
        AbstractC0360m abstractC0360m = this.f5499f;
        if (abstractC0360m != null) {
            abstractC0360m.h();
        } else if (this.f5498e.isEmpty()) {
            this.f5501h.f5511h.remove(this.f5497d);
        }
    }

    @Override // java.util.Collection
    public final int hashCode() {
        g();
        return this.f5498e.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        g();
        return new C0344e(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        g();
        boolean zRemove = this.f5498e.remove(obj);
        if (zRemove) {
            this.f5501h.f5512i--;
            h();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f5498e.removeAll(collection);
        if (zRemoveAll) {
            this.f5501h.f5512i += this.f5498e.size() - size;
            h();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f5498e.retainAll(collection);
        if (zRetainAll) {
            this.f5501h.f5512i += this.f5498e.size() - size;
            h();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        g();
        return this.f5498e.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        g();
        return this.f5498e.toString();
    }
}
