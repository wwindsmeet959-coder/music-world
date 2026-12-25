package N;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object[] f2576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f2577g;

    public g(int i4, int i5, int i6, Object[] objArr, Object[] objArr2) {
        super(i4, i5);
        this.f2576f = objArr2;
        int i7 = (i5 - 1) & (-32);
        this.f2577g = new j(objArr, i4 > i7 ? i7 : i4, i7, i6);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        j jVar = this.f2577g;
        if (jVar.hasNext()) {
            this.f2558d++;
            return jVar.next();
        }
        int i4 = this.f2558d;
        this.f2558d = i4 + 1;
        return this.f2576f[i4 - jVar.f2559e];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f2558d;
        j jVar = this.f2577g;
        int i5 = jVar.f2559e;
        if (i4 <= i5) {
            this.f2558d = i4 - 1;
            return jVar.previous();
        }
        int i6 = i4 - 1;
        this.f2558d = i6;
        return this.f2576f[i6 - i5];
    }
}
