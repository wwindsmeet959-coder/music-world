package p009c0;

/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f7257b = AbstractC0514p.i(0.5f, 0.5f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f7258c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7259a;

    public static final float a(long j4) {
        return Float.intBitsToFloat((int) (j4 >> 32));
    }

    public static final float b(long j4) {
        return Float.intBitsToFloat((int) (j4 & 4294967295L));
    }

    public static String c(long j4) {
        return "TransformOrigin(packedValue=" + j4 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof U) {
            return this.f7259a == ((U) obj).f7259a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7259a);
    }

    public final String toString() {
        return c(this.f7259a);
    }
}
