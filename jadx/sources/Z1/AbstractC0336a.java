package Z1;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Z1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0336a extends O0 implements ListIterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5447e;

    public AbstractC0336a(int i4, int i5) {
        android.support.v4.media.session.b.z(i5, i4);
        this.f5446d = i4;
        this.f5447e = i5;
    }

    public abstract Object a(int i4);

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f5447e < this.f5446d;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f5447e > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f5447e;
        this.f5447e = i4 + 1;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f5447e;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f5447e - 1;
        this.f5447e = i4;
        return a(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f5447e - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
