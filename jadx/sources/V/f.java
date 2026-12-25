package V;

/* JADX INFO: loaded from: classes.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3678a;

    public f(float f4) {
        this.f3678a = f4;
    }

    @Override // V.d
    public final long a(long j4, long j5, P0.k kVar) {
        long jF = p3.d.f(((int) (j5 >> 32)) - ((int) (j4 >> 32)), ((int) (j5 & 4294967295L)) - ((int) (j4 & 4294967295L)));
        float f4 = 1;
        return android.support.v4.media.session.b.d(Math.round((this.f3678a + f4) * (((int) (jF >> 32)) / 2.0f)), Math.round((f4 - 1.0f) * (((int) (jF & 4294967295L)) / 2.0f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            return Float.compare(this.f3678a, ((f) obj).f3678a) == 0 && Float.compare(-1.0f, -1.0f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (Float.hashCode(this.f3678a) * 31);
    }

    public final String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.f3678a + ", verticalBias=-1.0)";
    }
}
