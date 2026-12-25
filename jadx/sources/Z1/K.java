package Z1;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class K extends x0 implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Comparator[] f5429d;

    public K(C0373x c0373x, C0373x c0373x2) {
        this.f5429d = new Comparator[]{c0373x, c0373x2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i4 = 0;
        while (true) {
            Comparator[] comparatorArr = this.f5429d;
            if (i4 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i4].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i4++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof K) {
            return Arrays.equals(this.f5429d, ((K) obj).f5429d);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f5429d);
    }

    public final String toString() {
        return B.j.n(new StringBuilder("Ordering.compound("), Arrays.toString(this.f5429d), ")");
    }
}
