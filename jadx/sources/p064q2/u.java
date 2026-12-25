package p064q2;

import E2.b;
import E2.l;
import F2.a;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Collection, a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f10146d;

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        return k.v(this.f10146d, ((t) obj).f10145d);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        l.e("elements", collection);
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (obj instanceof t) {
                if (k.v(this.f10146d, ((t) obj).f10145d)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            return l.a(this.f10146d, ((u) obj).f10146d);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.f10146d);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f10146d.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new b(3, this.f10146d);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f10146d.length;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Collection
    public final Object[] toArray() {
        return E2.k.a(this);
    }

    public final String toString() {
        return "ULongArray(storage=" + Arrays.toString(this.f10146d) + ')';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        l.e("array", objArr);
        return E2.k.b(this, objArr);
    }
}
