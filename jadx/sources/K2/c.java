package K2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2468g;

    public c(int i4, int i5, int i6) {
        this.f2465d = i6;
        this.f2466e = i5;
        boolean z3 = false;
        if (i6 <= 0 ? i4 >= i5 : i4 <= i5) {
            z3 = true;
        }
        this.f2467f = z3;
        this.f2468g = z3 ? i4 : i5;
    }

    public final int a() {
        int i4 = this.f2468g;
        if (i4 != this.f2466e) {
            this.f2468g = this.f2465d + i4;
        } else {
            if (!this.f2467f) {
                throw new NoSuchElementException();
            }
            this.f2467f = false;
        }
        return i4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2467f;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
