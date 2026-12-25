package p064q2;

import E2.l;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10145d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [E2.b.next():java.lang.Object, G2.a.P(java.lang.String):q2.t] */
    public /* synthetic */ t(long j4) {
        this.f10145d = j4;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j4 = ((t) obj).f10145d;
        long j5 = this.f10145d ^ Long.MIN_VALUE;
        long j6 = j4 ^ Long.MIN_VALUE;
        if (j5 < j6) {
            return -1;
        }
        return j5 == j6 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            return this.f10145d == ((t) obj).f10145d;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f10145d);
    }

    public final String toString() {
        long j4 = this.f10145d;
        if (j4 >= 0) {
            d.q(10);
            String string = Long.toString(j4, 10);
            l.d("toString(...)", string);
            return string;
        }
        long j5 = 10;
        long j6 = ((j4 >>> 1) / j5) << 1;
        long j7 = j4 - (j6 * j5);
        if (j7 >= j5) {
            j7 -= j5;
            j6++;
        }
        d.q(10);
        String string2 = Long.toString(j6, 10);
        l.d("toString(...)", string2);
        d.q(10);
        String string3 = Long.toString(j7, 10);
        l.d("toString(...)", string3);
        return string2.concat(string3);
    }
}
