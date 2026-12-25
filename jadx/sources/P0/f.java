package P0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2762a;

    public static String a(long j4) {
        if (j4 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) e.b(Float.intBitsToFloat((int) (j4 >> 32)))) + ", " + ((Object) e.b(Float.intBitsToFloat((int) (j4 & 4294967295L)))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f2762a == ((f) obj).f2762a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2762a);
    }

    public final String toString() {
        return a(this.f2762a);
    }
}
