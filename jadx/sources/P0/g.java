package P0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2763a;

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f2763a == ((g) obj).f2763a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2763a);
    }

    public final String toString() {
        long j4 = this.f2763a;
        if (j4 == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) e.b(Float.intBitsToFloat((int) (j4 >> 32)))) + " x " + ((Object) e.b(Float.intBitsToFloat((int) (j4 & 4294967295L))));
    }
}
