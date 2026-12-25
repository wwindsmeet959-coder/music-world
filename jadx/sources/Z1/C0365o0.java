package Z1;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: renamed from: Z1.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0365o0 extends N0 implements ListIterator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f5506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractList f5507f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0365o0(AbstractList abstractList, ListIterator listIterator, int i4) {
        super(listIterator);
        this.f5506e = i4;
        this.f5507f = abstractList;
    }

    @Override // Z1.N0
    public final Object a(Object obj) {
        switch (this.f5506e) {
            case 0:
                return ((p0) this.f5507f).f5510e.apply(obj);
            default:
                return ((q0) this.f5507f).f5514e.apply(obj);
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return ((ListIterator) this.f5432d).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return ((ListIterator) this.f5432d).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return a(((ListIterator) this.f5432d).previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return ((ListIterator) this.f5432d).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
