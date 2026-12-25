package Z1;

import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class F extends AbstractSet implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Object f5406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int[] f5407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient Object[] f5408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient int f5409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f5410h;

    public static F a(int i4) {
        F f4 = new F();
        android.support.v4.media.session.b.v("Expected size must be >= 0", i4 >= 0);
        f4.f5409g = E1.b.E(i4, 1);
        return f4;
    }

    /* JADX DEBUG: Duplicate block (B:26:0x00af) to fix multi-entry loop: BACK_EDGE: B:29:0x00bf -> B:26:0x00af */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int iMin;
        if (h()) {
            android.support.v4.media.session.b.B("Arrays already allocated", h());
            int i4 = this.f5409g;
            int iT = AbstractC0374y.t(i4);
            this.f5406d = AbstractC0374y.d(iT);
            this.f5409g = AbstractC0374y.k(this.f5409g, 32 - Integer.numberOfLeadingZeros(iT - 1), 31);
            this.f5407e = new int[i4];
            this.f5408f = new Object[i4];
        }
        Set setG = g();
        if (setG != null) {
            return setG.add(obj);
        }
        int[] iArrJ = j();
        Object[] objArrI = i();
        int i5 = this.f5410h;
        int i6 = i5 + 1;
        int iQ = AbstractC0374y.q(obj);
        int iK = (1 << (this.f5409g & 31)) - 1;
        int i7 = iQ & iK;
        Object obj2 = this.f5406d;
        Objects.requireNonNull(obj2);
        int iR = AbstractC0374y.r(i7, obj2);
        if (iR != 0) {
            int i8 = ~iK;
            int i9 = iQ & i8;
            int i10 = 0;
            while (true) {
                int i11 = iR - 1;
                int i12 = iArrJ[i11];
                if ((i12 & i8) == i9 && p000a.a.f0(obj, objArrI[i11])) {
                    return false;
                }
                int i13 = i12 & iK;
                i10++;
                if (i13 == 0) {
                    if (i10 < 9) {
                        if (i6 <= iK) {
                            iArrJ[i11] = AbstractC0374y.k(i12, i6, iK);
                            break;
                        }
                        iK = k(iK, AbstractC0374y.l(iK), iQ, i5);
                        break;
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet(1 << (this.f5409g & 31), 1.0f);
                    int i14 = isEmpty() ? -1 : 0;
                    while (i14 >= 0) {
                        linkedHashSet.add(i()[i14]);
                        i14++;
                        if (i14 >= this.f5410h) {
                            i14 = -1;
                        }
                    }
                    this.f5406d = linkedHashSet;
                    this.f5407e = null;
                    this.f5408f = null;
                    this.f5409g += 32;
                    return linkedHashSet.add(obj);
                }
                iR = i13;
            }
        } else if (i6 > iK) {
            iK = k(iK, AbstractC0374y.l(iK), iQ, i5);
        } else {
            Object obj3 = this.f5406d;
            Objects.requireNonNull(obj3);
            AbstractC0374y.s(i7, i6, obj3);
        }
        int length = j().length;
        if (i6 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.f5407e = Arrays.copyOf(j(), iMin);
            this.f5408f = Arrays.copyOf(i(), iMin);
        }
        j()[i5] = AbstractC0374y.k(iQ, 0, iK);
        i()[i5] = obj;
        this.f5410h = i6;
        this.f5409g += 32;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        if (h()) {
            return;
        }
        this.f5409g += 32;
        Set setG = g();
        if (setG != null) {
            this.f5409g = E1.b.E(size(), 3);
            setG.clear();
            this.f5406d = null;
            this.f5410h = 0;
            return;
        }
        Arrays.fill(i(), 0, this.f5410h, (Object) null);
        Object obj = this.f5406d;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(j(), 0, this.f5410h, 0);
        this.f5410h = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (h()) {
            return false;
        }
        Set setG = g();
        if (setG != null) {
            return setG.contains(obj);
        }
        int iQ = AbstractC0374y.q(obj);
        int i4 = (1 << (this.f5409g & 31)) - 1;
        Object obj2 = this.f5406d;
        Objects.requireNonNull(obj2);
        int iR = AbstractC0374y.r(iQ & i4, obj2);
        if (iR == 0) {
            return false;
        }
        int i5 = ~i4;
        int i6 = iQ & i5;
        do {
            int i7 = iR - 1;
            int i8 = j()[i7];
            if ((i8 & i5) == i6 && p000a.a.f0(obj, i()[i7])) {
                return true;
            }
            iR = i8 & i4;
        } while (iR != 0);
        return false;
    }

    public final Set g() {
        Object obj = this.f5406d;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public final boolean h() {
        return this.f5406d == null;
    }

    public final Object[] i() {
        Object[] objArr = this.f5408f;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Set setG = g();
        return setG != null ? setG.iterator() : new E(this);
    }

    public final int[] j() {
        int[] iArr = this.f5407e;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final int k(int i4, int i5, int i6, int i7) {
        Object objD = AbstractC0374y.d(i5);
        int i8 = i5 - 1;
        if (i7 != 0) {
            AbstractC0374y.s(i6 & i8, i7 + 1, objD);
        }
        Object obj = this.f5406d;
        Objects.requireNonNull(obj);
        int[] iArrJ = j();
        for (int i9 = 0; i9 <= i4; i9++) {
            int iR = AbstractC0374y.r(i9, obj);
            while (iR != 0) {
                int i10 = iR - 1;
                int i11 = iArrJ[i10];
                int i12 = ((~i4) & i11) | i9;
                int i13 = i12 & i8;
                int iR2 = AbstractC0374y.r(i13, objD);
                AbstractC0374y.s(i13, iR, objD);
                iArrJ[i10] = AbstractC0374y.k(i12, iR2, i8);
                iR = i11 & i4;
            }
        }
        this.f5406d = objD;
        this.f5409g = AbstractC0374y.k(this.f5409g, 32 - Integer.numberOfLeadingZeros(i8), 31);
        return i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i4;
        int i5;
        if (h()) {
            return false;
        }
        Set setG = g();
        if (setG != null) {
            return setG.remove(obj);
        }
        int i6 = (1 << (this.f5409g & 31)) - 1;
        Object obj2 = this.f5406d;
        Objects.requireNonNull(obj2);
        int iM = AbstractC0374y.m(obj, null, i6, obj2, j(), i(), null);
        if (iM == -1) {
            return false;
        }
        Object obj3 = this.f5406d;
        Objects.requireNonNull(obj3);
        int[] iArrJ = j();
        Object[] objArrI = i();
        int size = size();
        int i7 = size - 1;
        if (iM < i7) {
            Object obj4 = objArrI[i7];
            objArrI[iM] = obj4;
            objArrI[i7] = null;
            iArrJ[iM] = iArrJ[i7];
            iArrJ[i7] = 0;
            int iQ = AbstractC0374y.q(obj4) & i6;
            int iR = AbstractC0374y.r(iQ, obj3);
            if (iR == size) {
                AbstractC0374y.s(iQ, iM + 1, obj3);
            } else {
                while (true) {
                    i4 = iR - 1;
                    i5 = iArrJ[i4];
                    int i8 = i5 & i6;
                    if (i8 == size) {
                        break;
                    }
                    iR = i8;
                }
                iArrJ[i4] = AbstractC0374y.k(i5, iM + 1, i6);
            }
        } else {
            objArrI[iM] = null;
            iArrJ[iM] = 0;
        }
        this.f5410h--;
        this.f5409g += 32;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Set setG = g();
        return setG != null ? setG.size() : this.f5410h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray() {
        if (h()) {
            return new Object[0];
        }
        Set setG = g();
        return setG != null ? setG.toArray() : Arrays.copyOf(i(), this.f5410h);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (h()) {
            if (objArr.length > 0) {
                objArr[0] = null;
            }
            return objArr;
        }
        Set setG = g();
        if (setG != null) {
            return setG.toArray(objArr);
        }
        Object[] objArrI = i();
        int i4 = this.f5410h;
        android.support.v4.media.session.b.A(0, i4, objArrI.length);
        if (objArr.length < i4) {
            if (objArr.length != 0) {
                objArr = Arrays.copyOf(objArr, 0);
            }
            objArr = Arrays.copyOf(objArr, i4);
        } else if (objArr.length > i4) {
            objArr[i4] = null;
        }
        System.arraycopy(objArrI, 0, objArr, 0, i4);
        return objArr;
    }
}
