package p077u0;

import E2.k;
import E2.l;
import F2.a;
import T.x;
import V.p;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import p067r2.m;

/* JADX INFO: loaded from: classes.dex */
public final class r implements List, a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11369g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f11366d = new Object[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f11367e = new long[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11368f = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11370h = true;

    public final long a() {
        long jA = AbstractC0807f.a(Float.POSITIVE_INFINITY, false);
        int i4 = this.f11368f + 1;
        int iT = m.t(this);
        if (i4 <= iT) {
            while (true) {
                long j4 = this.f11367e[i4];
                if (AbstractC0807f.h(j4, jA) < 0) {
                    jA = j4;
                }
                if (Float.intBitsToFloat((int) (jA >> 32)) < 0.0f && ((int) (4294967295L & jA)) != 0) {
                    return jA;
                }
                if (i4 != iT) {
                    i4++;
                }
            }
        }
        return jA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i4, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List
    public final boolean addAll(int i4, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f11368f = -1;
        h();
        this.f11370h = true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof p) && indexOf((p) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((p) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void g(p pVar, float f4, boolean z3, D2.a aVar) {
        int i4 = this.f11368f;
        int i5 = i4 + 1;
        this.f11368f = i5;
        Object[] objArr = this.f11366d;
        if (i5 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            l.d("copyOf(this, newSize)", objArrCopyOf);
            this.f11366d = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.f11367e, length);
            l.d("copyOf(this, newSize)", jArrCopyOf);
            this.f11367e = jArrCopyOf;
        }
        Object[] objArr2 = this.f11366d;
        int i6 = this.f11368f;
        objArr2[i6] = pVar;
        this.f11367e[i6] = AbstractC0807f.a(f4, z3);
        h();
        aVar.a();
        this.f11368f = i4;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        Object obj = this.f11366d[i4];
        l.c("null cannot be cast to non-null type androidx.compose.ui.Modifier.Node", obj);
        return (p) obj;
    }

    public final void h() {
        int i4 = this.f11368f + 1;
        int iT = m.t(this);
        if (i4 <= iT) {
            while (true) {
                this.f11366d[i4] = null;
                if (i4 == iT) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        this.f11369g = this.f11368f + 1;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof p)) {
            return -1;
        }
        p pVar = (p) obj;
        int iT = m.t(this);
        if (iT < 0) {
            return -1;
        }
        int i4 = 0;
        while (!l.a(this.f11366d[i4], pVar)) {
            if (i4 == iT) {
                return -1;
            }
            i4++;
        }
        return i4;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f11369g == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new x(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof p)) {
            return -1;
        }
        p pVar = (p) obj;
        for (int iT = m.t(this); -1 < iT; iT--) {
            if (l.a(this.f11366d[iT], pVar)) {
                return iT;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List
    public final ListIterator listIterator() {
        return new x(this, 0, 7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i4) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i4, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f11369g;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i4, int i5) {
        return new C0818q(this, i4, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return k.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List
    public final ListIterator listIterator(int i4) {
        return new x(this, i4, 6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return k.b(this, objArr);
    }
}
