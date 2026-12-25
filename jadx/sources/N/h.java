package N;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f2578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f2580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2581i;

    public h(f fVar, int i4) {
        super(i4, fVar.a());
        this.f2578f = fVar;
        this.f2579g = fVar.j();
        this.f2581i = -1;
        b();
    }

    public final void a() {
        if (this.f2579g != this.f2578f.j()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // N.a, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i4 = this.f2558d;
        f fVar = this.f2578f;
        fVar.add(i4, obj);
        this.f2558d++;
        this.f2559e = fVar.a();
        this.f2579g = fVar.j();
        this.f2581i = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void b() {
        f fVar = this.f2578f;
        Object[] objArr = fVar.f2573i;
        if (objArr == null) {
            this.f2580h = null;
            return;
        }
        int i4 = (fVar.f2575k - 1) & (-32);
        int i5 = this.f2558d;
        if (i5 > i4) {
            i5 = i4;
        }
        int i6 = (fVar.f2571g / 5) + 1;
        j jVar = this.f2580h;
        if (jVar == null) {
            this.f2580h = new j(objArr, i5, i4, i6);
            return;
        }
        jVar.f2558d = i5;
        jVar.f2559e = i4;
        jVar.f2584f = i6;
        if (jVar.f2585g.length < i6) {
            jVar.f2585g = new Object[i6];
        }
        jVar.f2585g[0] = objArr;
        ?? r6 = i5 == i4 ? 1 : 0;
        jVar.f2586h = r6;
        jVar.b(i5 - r6, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f2558d;
        this.f2581i = i4;
        j jVar = this.f2580h;
        f fVar = this.f2578f;
        if (jVar == null) {
            Object[] objArr = fVar.f2574j;
            this.f2558d = i4 + 1;
            return objArr[i4];
        }
        if (jVar.hasNext()) {
            this.f2558d++;
            return jVar.next();
        }
        Object[] objArr2 = fVar.f2574j;
        int i5 = this.f2558d;
        this.f2558d = i5 + 1;
        return objArr2[i5 - jVar.f2559e];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i4 = this.f2558d;
        this.f2581i = i4 - 1;
        j jVar = this.f2580h;
        f fVar = this.f2578f;
        if (jVar == null) {
            Object[] objArr = fVar.f2574j;
            int i5 = i4 - 1;
            this.f2558d = i5;
            return objArr[i5];
        }
        int i6 = jVar.f2559e;
        if (i4 <= i6) {
            this.f2558d = i4 - 1;
            return jVar.previous();
        }
        Object[] objArr2 = fVar.f2574j;
        int i7 = i4 - 1;
        this.f2558d = i7;
        return objArr2[i7 - i6];
    }

    @Override // N.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i4 = this.f2581i;
        if (i4 == -1) {
            throw new IllegalStateException();
        }
        f fVar = this.f2578f;
        fVar.g(i4);
        int i5 = this.f2581i;
        if (i5 < this.f2558d) {
            this.f2558d = i5;
        }
        this.f2559e = fVar.a();
        this.f2579g = fVar.j();
        this.f2581i = -1;
        b();
    }

    @Override // N.a, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i4 = this.f2581i;
        if (i4 == -1) {
            throw new IllegalStateException();
        }
        f fVar = this.f2578f;
        fVar.set(i4, obj);
        this.f2579g = fVar.j();
        b();
    }
}
