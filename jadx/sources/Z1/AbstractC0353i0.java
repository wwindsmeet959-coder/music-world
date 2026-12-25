package Z1;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: renamed from: Z1.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0353i0 extends T implements Set {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f5483f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient Y f5484e;

    public static int m(int i4) {
        int iMax = Math.max(i4, 2);
        if (iMax >= 751619276) {
            android.support.v4.media.session.b.v("collection too large", iMax < 1073741824);
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static AbstractC0353i0 n(Object[] objArr, int i4) {
        if (i4 == 0) {
            return F0.f5412m;
        }
        if (i4 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new M0(obj);
        }
        int iM = m(i4);
        Object[] objArr2 = new Object[iM];
        int i5 = iM - 1;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < i4; i8++) {
            Object obj2 = objArr[i8];
            if (obj2 == null) {
                throw new NullPointerException(B.j.g(i8, "at index "));
            }
            int iHashCode = obj2.hashCode();
            int iP = AbstractC0374y.p(iHashCode);
            while (true) {
                int i9 = iP & i5;
                Object obj3 = objArr2[i9];
                if (obj3 == null) {
                    objArr[i7] = obj2;
                    objArr2[i9] = obj2;
                    i6 += iHashCode;
                    i7++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iP++;
            }
        }
        Arrays.fill(objArr, i7, i4, (Object) null);
        if (i7 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new M0(obj4);
        }
        if (m(i7) < iM / 2) {
            return n(objArr, i7);
        }
        int length = objArr.length;
        if (i7 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i7);
        }
        return new F0(i6, i5, i7, objArr, objArr2);
    }

    public static AbstractC0353i0 o(Collection collection) {
        if ((collection instanceof AbstractC0353i0) && !(collection instanceof SortedSet)) {
            AbstractC0353i0 abstractC0353i0 = (AbstractC0353i0) collection;
            if (!abstractC0353i0.k()) {
                return abstractC0353i0;
            }
        }
        Object[] array = collection.toArray();
        return n(array, array.length);
    }

    @Override // Z1.T
    public Y a() {
        Y y3 = this.f5484e;
        if (y3 != null) {
            return y3;
        }
        Y yP = p();
        this.f5484e = yP;
        return yP;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC0353i0) && (this instanceof F0)) {
            AbstractC0353i0 abstractC0353i0 = (AbstractC0353i0) obj;
            abstractC0353i0.getClass();
            if ((abstractC0353i0 instanceof F0) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return AbstractC0374y.f(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC0374y.i(this);
    }

    public Y p() {
        Object[] array = toArray(T.f5437d);
        W w3 = Y.f5444e;
        return Y.m(array, array.length);
    }
}
