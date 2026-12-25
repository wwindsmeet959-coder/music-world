package N;

import E2.l;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class j extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f2585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2586h;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public j(Object[] objArr, int i4, int i5, int i6) {
        super(i4, i5);
        this.f2584f = i6;
        Object[] objArr2 = new Object[i6];
        this.f2585g = objArr2;
        ?? r5 = i4 == i5 ? 1 : 0;
        this.f2586h = r5;
        objArr2[0] = objArr;
        b(i4 - r5, 1);
    }

    public final Object a() {
        int i4 = this.f2558d & 31;
        Object obj = this.f2585g[this.f2584f - 1];
        l.c("null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>", obj);
        return ((Object[]) obj)[i4];
    }

    public final void b(int i4, int i5) {
        int i6 = (this.f2584f - i5) * 5;
        while (i5 < this.f2584f) {
            Object[] objArr = this.f2585g;
            Object obj = objArr[i5 - 1];
            l.c("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
            objArr[i5] = ((Object[]) obj)[p046m0.d.Y(i4, i6)];
            i6 -= 5;
            i5++;
        }
    }

    public final void c(int i4) {
        int i5 = 0;
        while (p046m0.d.Y(this.f2558d, i5) == i4) {
            i5 += 5;
        }
        if (i5 > 0) {
            b(this.f2558d, ((this.f2584f - 1) - (i5 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a();
        int i4 = this.f2558d + 1;
        this.f2558d = i4;
        if (i4 == this.f2559e) {
            this.f2586h = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f2558d--;
        if (this.f2586h) {
            this.f2586h = false;
            return a();
        }
        c(31);
        return a();
    }
}
