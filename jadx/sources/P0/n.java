package P0;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2778a;

    public static final boolean a(long j4, long j5) {
        return j4 == j5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f2778a == ((n) obj).f2778a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2778a);
    }

    public final String toString() {
        long j4 = this.f2778a;
        if (a(j4, 0L)) {
            return "Unspecified";
        }
        if (a(j4, 4294967296L)) {
            return "Sp";
        }
        return a(j4, 8589934592L) ? "Em" : "Invalid";
    }
}
