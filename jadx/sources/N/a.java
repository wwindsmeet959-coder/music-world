package N;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements ListIterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2559e;

    public a(int i4, int i5) {
        this.f2558d = i4;
        this.f2559e = i5;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f2558d < this.f2559e;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2558d > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2558d;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2558d - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
