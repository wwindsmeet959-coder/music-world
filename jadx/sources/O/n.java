package O;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class n implements Iterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f2677d = m.f2672e.f2676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2679f;

    public final void a(Object[] objArr, int i4, int i5) {
        this.f2677d = objArr;
        this.f2678e = i4;
        this.f2679f = i5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2679f < this.f2678e;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
