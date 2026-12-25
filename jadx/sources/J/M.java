package J;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class M implements Iterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1916d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F0 f1917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1920h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public M(F0 f4, int i4, int i5) {
        this.f1917e = f4;
        this.f1918f = i5;
        this.f1919g = i4;
        this.f1920h = f4.f1872j;
        if (f4.f1871i) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1916d) {
            case 0:
                return this.f1919g < this.f1918f;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1916d) {
            case 0:
                F0 f4 = this.f1917e;
                int i4 = f4.f1872j;
                int i5 = this.f1920h;
                if (i4 != i5) {
                    throw new ConcurrentModificationException();
                }
                int i6 = this.f1919g;
                this.f1919g = C0103d.m(f4.f1866d, i6) + i6;
                return new G0(f4, i6, i5);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1916d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public M(F0 f4, int i4, N n4, C0103d c0103d) {
        this.f1917e = f4;
        this.f1918f = i4;
        this.f1919g = f4.f1872j;
    }
}
