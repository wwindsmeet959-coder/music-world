package K2;

import java.util.Iterator;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public class b implements Iterable, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2464f;

    public b(int i4, int i5, int i6) {
        if (i6 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i6 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f2462d = i4;
        this.f2463e = x.k(i4, i5, i6);
        this.f2464f = i6;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            if (!isEmpty() || !((b) obj).isEmpty()) {
                b bVar = (b) obj;
                if (this.f2462d != bVar.f2462d || this.f2463e != bVar.f2463e || this.f2464f != bVar.f2464f) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f2462d * 31) + this.f2463e) * 31) + this.f2464f;
    }

    public boolean isEmpty() {
        int i4 = this.f2464f;
        int i5 = this.f2463e;
        int i6 = this.f2462d;
        if (i4 > 0) {
            if (i6 <= i5) {
                return false;
            }
        } else if (i6 >= i5) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new c(this.f2462d, this.f2463e, this.f2464f);
    }

    public String toString() {
        StringBuilder sb;
        int i4 = this.f2463e;
        int i5 = this.f2462d;
        int i6 = this.f2464f;
        if (i6 > 0) {
            sb = new StringBuilder();
            sb.append(i5);
            sb.append("..");
            sb.append(i4);
            sb.append(" step ");
            sb.append(i6);
        } else {
            sb = new StringBuilder();
            sb.append(i5);
            sb.append(" downTo ");
            sb.append(i4);
            sb.append(" step ");
            sb.append(-i6);
        }
        return sb.toString();
    }
}
