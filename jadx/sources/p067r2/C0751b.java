package p067r2;

import E2.b;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p046m0.a;

/* JADX INFO: renamed from: r2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0751b extends b implements ListIterator {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f10559g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0751b(d dVar, int i4) {
        super(5, dVar);
        this.f10559g = dVar;
        int iA = dVar.a();
        if (i4 < 0 || i4 > iA) {
            throw new IndexOutOfBoundsException(a.d(i4, iA, "index: ", ", size: "));
        }
        this.f858e = i4;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f858e > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f858e;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f858e - 1;
        this.f858e = i4;
        return this.f10559g.get(i4);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f858e - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
