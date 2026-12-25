package Z1;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class E implements Iterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ F f5401g;

    public E(F f4) {
        this.f5401g = f4;
        this.f5398d = f4.f5409g;
        this.f5399e = f4.isEmpty() ? -1 : 0;
        this.f5400f = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5399e >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        F f4 = this.f5401g;
        if (f4.f5409g != this.f5398d) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f5399e;
        this.f5400f = i4;
        Object obj = f4.i()[i4];
        int i5 = this.f5399e + 1;
        if (i5 >= f4.f5410h) {
            i5 = -1;
        }
        this.f5399e = i5;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        F f4 = this.f5401g;
        if (f4.f5409g != this.f5398d) {
            throw new ConcurrentModificationException();
        }
        android.support.v4.media.session.b.B("no calls to next() since the last call to remove()", this.f5400f >= 0);
        this.f5398d += 32;
        f4.remove(f4.i()[this.f5400f]);
        this.f5399e--;
        this.f5400f = -1;
    }
}
