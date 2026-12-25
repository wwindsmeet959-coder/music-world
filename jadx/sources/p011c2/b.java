package p011c2;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f7312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7314f;

    public b(int i4, int i5, int[] iArr) {
        this.f7312d = iArr;
        this.f7313e = i4;
        this.f7314f = i5;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i4 = this.f7313e;
            while (i4 < this.f7314f) {
                if (this.f7312d[i4] != iIntValue) {
                    i4++;
                } else if (i4 != -1) {
                    return true;
                }
            }
            i4 = -1;
            if (i4 != -1) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return super.equals(obj);
        }
        b bVar = (b) obj;
        int size = size();
        if (bVar.size() != size) {
            return false;
        }
        for (int i4 = 0; i4 < size; i4++) {
            if (this.f7312d[this.f7313e + i4] != bVar.f7312d[bVar.f7313e + i4]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        android.support.v4.media.session.b.x(i4, size());
        return Integer.valueOf(this.f7312d[this.f7313e + i4]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i4 = 1;
        for (int i5 = this.f7313e; i5 < this.f7314f; i5++) {
            i4 = (i4 * 31) + this.f7312d[i5];
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i4 = this.f7313e;
            int i5 = i4;
            while (i5 < this.f7314f) {
                if (this.f7312d[i5] != iIntValue) {
                    i5++;
                } else if (i5 >= 0) {
                    return i5 - i4;
                }
            }
            i5 = -1;
            if (i5 >= 0) {
                return i5 - i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:5:0x000f */
    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i4;
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i5 = this.f7314f;
            do {
                i5--;
                i4 = this.f7313e;
                if (i5 < i4) {
                    i5 = -1;
                    break;
                }
            } while (this.f7312d[i5] != iIntValue);
            if (i5 >= 0) {
                return i5 - i4;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i4, Object obj) {
        Integer num = (Integer) obj;
        android.support.v4.media.session.b.x(i4, size());
        int i5 = this.f7313e + i4;
        int[] iArr = this.f7312d;
        int i6 = iArr[i5];
        num.getClass();
        iArr[i5] = num.intValue();
        return Integer.valueOf(i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7314f - this.f7313e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i4, int i5) {
        android.support.v4.media.session.b.A(i4, i5, size());
        if (i4 == i5) {
            return Collections.emptyList();
        }
        int i6 = this.f7313e;
        return new b(i4 + i6, i6 + i5, this.f7312d);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
        sb.append('[');
        int[] iArr = this.f7312d;
        int i4 = this.f7313e;
        sb.append(iArr[i4]);
        while (true) {
            i4++;
            if (i4 >= this.f7314f) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(iArr[i4]);
        }
    }
}
