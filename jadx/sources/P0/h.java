package P0;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2764a;

    public static final boolean a(long j4, long j5) {
        return j4 == j5;
    }

    public static final long b(long j4, long j5) {
        return (((long) (((int) (j4 >> 32)) - ((int) (j5 >> 32)))) << 32) | (((long) (((int) (j4 & 4294967295L)) - ((int) (j5 & 4294967295L)))) & 4294967295L);
    }

    public static final long c(long j4, long j5) {
        return (((long) (((int) (j4 >> 32)) + ((int) (j5 >> 32)))) << 32) | (((long) (((int) (j4 & 4294967295L)) + ((int) (j5 & 4294967295L)))) & 4294967295L);
    }

    public static String d(long j4) {
        StringBuilder sb = new StringBuilder("(");
        sb.append((int) (j4 >> 32));
        sb.append(", ");
        return B.j.l(sb, (int) (j4 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f2764a == ((h) obj).f2764a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2764a);
    }

    public final String toString() {
        return d(this.f2764a);
    }
}
