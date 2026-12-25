package T;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class B implements ListIterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E2.u f3236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C f3237e;

    public B(E2.u uVar, C c4) {
        this.f3236d = uVar;
        this.f3237e = c4;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f3236d.f879d < this.f3237e.f3241g - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3236d.f879d >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        E2.u uVar = this.f3236d;
        int i4 = uVar.f879d + 1;
        C c4 = this.f3237e;
        u.a(i4, c4.f3241g);
        uVar.f879d = i4;
        return c4.get(i4);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3236d.f879d + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        E2.u uVar = this.f3236d;
        int i4 = uVar.f879d;
        C c4 = this.f3237e;
        u.a(i4, c4.f3241g);
        uVar.f879d = i4 - 1;
        return c4.get(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3236d.f879d;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new IllegalStateException("Cannot modify a state list through an iterator");
    }
}
