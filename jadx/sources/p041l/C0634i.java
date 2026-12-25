package p041l;

import B.j;

/* JADX INFO: renamed from: l.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0634i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8752a;

    public static long a(int i4, int i5) {
        return (((long) i5) & 4294967295L) | (((long) i4) << 32);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0634i) {
            return this.f8752a == ((C0634i) obj).f8752a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8752a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j4 = this.f8752a;
        sb.append((int) (j4 >> 32));
        sb.append(", ");
        return j.l(sb, (int) (j4 & 4294967295L), ')');
    }
}
