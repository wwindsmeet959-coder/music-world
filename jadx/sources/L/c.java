package L;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ListIterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2475e;

    public c(List list, int i4) {
        this.f2474d = list;
        this.f2475e = i4;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f2474d.add(this.f2475e, obj);
        this.f2475e++;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f2475e < this.f2474d.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2475e > 0;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i4 = this.f2475e;
        this.f2475e = i4 + 1;
        return this.f2474d.get(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2475e;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final Object previous() {
        int i4 = this.f2475e - 1;
        this.f2475e = i4;
        return this.f2474d.get(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2475e - 1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i4 = this.f2475e - 1;
        this.f2475e = i4;
        this.f2474d.remove(i4);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f2474d.set(this.f2475e, obj);
    }
}
