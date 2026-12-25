package p064q2;

import E2.l;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10143d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [E2.b.next():java.lang.Object, G2.a.O(java.lang.String):q2.r] */
    public /* synthetic */ r(int i4) {
        this.f10143d = i4;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return l.f(this.f10143d ^ Integer.MIN_VALUE, ((r) obj).f10143d ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f10143d == ((r) obj).f10143d;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f10143d);
    }

    public final String toString() {
        return String.valueOf(((long) this.f10143d) & 4294967295L);
    }
}
