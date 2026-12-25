package T;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class x implements ListIterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f3343h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x(p077u0.r rVar, int i4, int i5) {
        this(rVar, (i5 & 1) != 0 ? 0 : i4, 0, rVar.f11369g);
        this.f3339d = 3;
    }

    public void a() {
        if (((AbstractList) ((p071s2.a) this.f3343h).f10707h).modCount != this.f3342g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f3339d) {
            case 0:
                c();
                int i4 = this.f3340e + 1;
                t tVar = (t) this.f3343h;
                tVar.add(i4, obj);
                this.f3341f = -1;
                this.f3340e++;
                this.f3342g = tVar.j();
                return;
            case 1:
                a();
                int i5 = this.f3340e;
                this.f3340e = i5 + 1;
                p071s2.a aVar = (p071s2.a) this.f3343h;
                aVar.add(i5, obj);
                this.f3341f = -1;
                this.f3342g = ((AbstractList) aVar).modCount;
                return;
            case 2:
                b();
                int i6 = this.f3340e;
                this.f3340e = i6 + 1;
                p071s2.b bVar = (p071s2.b) this.f3343h;
                bVar.add(i6, obj);
                this.f3341f = -1;
                this.f3342g = ((AbstractList) bVar).modCount;
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public void b() {
        if (((AbstractList) ((p071s2.b) this.f3343h)).modCount != this.f3342g) {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        if (((t) this.f3343h).j() != this.f3342g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3339d) {
            case 0:
                return this.f3340e < ((t) this.f3343h).size() - 1;
            case 1:
                return this.f3340e < ((p071s2.a) this.f3343h).f10705f;
            case 2:
                return this.f3340e < ((p071s2.b) this.f3343h).f10710e;
            default:
                return this.f3340e < this.f3342g;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f3339d) {
            case 0:
                return this.f3340e >= 0;
            case 1:
                return this.f3340e > 0;
            case 2:
                return this.f3340e > 0;
            default:
                return this.f3340e > this.f3341f;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f3339d) {
            case 0:
                c();
                int i4 = this.f3340e + 1;
                this.f3341f = i4;
                t tVar = (t) this.f3343h;
                u.a(i4, tVar.size());
                Object obj = tVar.get(i4);
                this.f3340e = i4;
                return obj;
            case 1:
                a();
                int i5 = this.f3340e;
                p071s2.a aVar = (p071s2.a) this.f3343h;
                if (i5 >= aVar.f10705f) {
                    throw new NoSuchElementException();
                }
                this.f3340e = i5 + 1;
                this.f3341f = i5;
                return aVar.f10703d[aVar.f10704e + i5];
            case 2:
                b();
                int i6 = this.f3340e;
                p071s2.b bVar = (p071s2.b) this.f3343h;
                if (i6 >= bVar.f10710e) {
                    throw new NoSuchElementException();
                }
                this.f3340e = i6 + 1;
                this.f3341f = i6;
                return bVar.f10709d[i6];
            default:
                Object[] objArr = ((p077u0.r) this.f3343h).f11366d;
                int i7 = this.f3340e;
                this.f3340e = i7 + 1;
                Object obj2 = objArr[i7];
                E2.l.c("null cannot be cast to non-null type androidx.compose.ui.Modifier.Node", obj2);
                return (V.p) obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f3339d) {
            case 0:
                return this.f3340e + 1;
            case 1:
                return this.f3340e;
            case 2:
                return this.f3340e;
            default:
                return this.f3340e - this.f3341f;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f3339d) {
            case 0:
                c();
                int i4 = this.f3340e;
                t tVar = (t) this.f3343h;
                u.a(i4, tVar.size());
                int i5 = this.f3340e;
                this.f3341f = i5;
                Object obj = tVar.get(i5);
                this.f3340e--;
                return obj;
            case 1:
                a();
                int i6 = this.f3340e;
                if (i6 <= 0) {
                    throw new NoSuchElementException();
                }
                int i7 = i6 - 1;
                this.f3340e = i7;
                this.f3341f = i7;
                p071s2.a aVar = (p071s2.a) this.f3343h;
                return aVar.f10703d[aVar.f10704e + i7];
            case 2:
                b();
                int i8 = this.f3340e;
                if (i8 <= 0) {
                    throw new NoSuchElementException();
                }
                int i9 = i8 - 1;
                this.f3340e = i9;
                this.f3341f = i9;
                return ((p071s2.b) this.f3343h).f10709d[i9];
            default:
                Object[] objArr = ((p077u0.r) this.f3343h).f11366d;
                int i10 = this.f3340e - 1;
                this.f3340e = i10;
                Object obj2 = objArr[i10];
                E2.l.c("null cannot be cast to non-null type androidx.compose.ui.Modifier.Node", obj2);
                return (V.p) obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f3339d) {
            case 0:
                return this.f3340e;
            case 1:
                return this.f3340e - 1;
            case 2:
                return this.f3340e - 1;
            default:
                return (this.f3340e - this.f3341f) - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f3339d) {
            case 0:
                c();
                int i4 = this.f3340e;
                t tVar = (t) this.f3343h;
                tVar.remove(i4);
                this.f3340e--;
                this.f3341f = -1;
                this.f3342g = tVar.j();
                return;
            case 1:
                a();
                int i5 = this.f3341f;
                if (i5 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                p071s2.a aVar = (p071s2.a) this.f3343h;
                aVar.g(i5);
                this.f3340e = this.f3341f;
                this.f3341f = -1;
                this.f3342g = ((AbstractList) aVar).modCount;
                return;
            case 2:
                b();
                int i6 = this.f3341f;
                if (i6 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                p071s2.b bVar = (p071s2.b) this.f3343h;
                bVar.g(i6);
                this.f3340e = this.f3341f;
                this.f3341f = -1;
                this.f3342g = ((AbstractList) bVar).modCount;
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f3339d) {
            case 0:
                c();
                int i4 = this.f3341f;
                if (i4 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                }
                t tVar = (t) this.f3343h;
                tVar.set(i4, obj);
                this.f3342g = tVar.j();
                return;
            case 1:
                a();
                int i5 = this.f3341f;
                if (i5 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((p071s2.a) this.f3343h).set(i5, obj);
                return;
            case 2:
                b();
                int i6 = this.f3341f;
                if (i6 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((p071s2.b) this.f3343h).set(i6, obj);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public x(p077u0.r rVar, int i4, int i5, int i6) {
        this.f3339d = 3;
        this.f3343h = rVar;
        this.f3340e = i4;
        this.f3341f = i5;
        this.f3342g = i6;
    }

    public x(p071s2.b bVar, int i4) {
        this.f3339d = 2;
        E2.l.e("list", bVar);
        this.f3343h = bVar;
        this.f3340e = i4;
        this.f3341f = -1;
        this.f3342g = ((AbstractList) bVar).modCount;
    }

    public x(t tVar, int i4) {
        this.f3339d = 0;
        this.f3343h = tVar;
        this.f3340e = i4 - 1;
        this.f3341f = -1;
        this.f3342g = tVar.j();
    }

    public x(p071s2.a aVar, int i4) {
        this.f3339d = 1;
        E2.l.e("list", aVar);
        this.f3343h = aVar;
        this.f3340e = i4;
        this.f3341f = -1;
        this.f3342g = ((AbstractList) aVar).modCount;
    }
}
