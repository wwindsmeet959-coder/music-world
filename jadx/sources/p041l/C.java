package p041l;

import E2.k;
import E2.l;
import F2.a;
import F2.e;
import M2.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class C implements e, Set, a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ D f8713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f8714e;

    public C(D d4) {
        this.f8714e = d4;
        this.f8713d = d4;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f8714e.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        l.e("elements", collection);
        D d4 = this.f8714e;
        int i4 = d4.f8718d;
        for (Object obj : collection) {
            d4.f8716b[d4.d(obj)] = obj;
        }
        return i4 != d4.f8718d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f8714e.b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f8713d.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        l.e("elements", collection);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f8713d.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f8713d.g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new h(this.f8714e);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f8714e.j(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int iHashCode;
        int iNumberOfTrailingZeros;
        l.e("elements", collection);
        D d4 = this.f8714e;
        int i4 = d4.f8718d;
        Iterator it = collection.iterator();
        while (true) {
            int i5 = 1;
            int i6 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                d4.getClass();
                iHashCode = next.hashCode();
            } else {
                iHashCode = 0;
            }
            int i7 = iHashCode * (-862048943);
            int i8 = i7 ^ (i7 << 16);
            int i9 = i8 & 127;
            int i10 = d4.f8717c;
            int i11 = (i8 >>> 7) & i10;
            while (true) {
                long[] jArr = d4.f8715a;
                int i12 = i11 >> 3;
                int i13 = (i11 & 7) << 3;
                int i14 = i6;
                long j4 = (((-i13) >> 63) & (jArr[i12 + i5] << (64 - i13))) | (jArr[i12] >>> i13);
                long j5 = (((long) i9) * 72340172838076673L) ^ j4;
                for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i11) & i10;
                    if (l.a(d4.f8716b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                }
                if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i6 = i14 + 8;
                i11 = (i11 + i6) & i10;
                i5 = 1;
            }
            if (iNumberOfTrailingZeros >= 0) {
                d4.k(iNumberOfTrailingZeros);
            }
        }
        return i4 != d4.f8718d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        l.e("elements", collection);
        D d4 = this.f8714e;
        long[] jArr = d4.f8715a;
        int length = jArr.length - 2;
        boolean z3 = false;
        if (length >= 0) {
            int i4 = 0;
            boolean z4 = false;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            int i7 = (i4 << 3) + i6;
                            if (!collection.contains(d4.f8716b[i7])) {
                                d4.k(i7);
                                z4 = true;
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        return z4;
                    }
                }
                if (i4 != length) {
                    i4++;
                } else {
                    z3 = z4;
                }
            }
        }
        return z3;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f8713d.f8718d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return k.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        l.e("array", objArr);
        return k.b(this, objArr);
    }
}
