package V1;

/* JADX INFO: loaded from: classes.dex */
public final class X2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f4372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f4373b;

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (0.0d double), (0.0d double) A[MD:(double, double):void (m)] (LINE:1) call: V1.X2.<init>(double, double):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ X2() {
        this(0.0d, 0.0d);
    }

    public static X2 a(X2 x3, double d4) {
        double d5 = x3.f4373b;
        x3.getClass();
        return new X2(d4, d5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X2)) {
            return false;
        }
        X2 x3 = (X2) obj;
        return Double.compare(this.f4372a, x3.f4372a) == 0 && Double.compare(this.f4373b, x3.f4373b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f4373b) + (Double.hashCode(this.f4372a) * 31);
    }

    public final String toString() {
        return "PlaybackProgress(positionSec=" + this.f4372a + ", bufferedSec=" + this.f4373b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public X2(double d4, double d5) {
        this.f4372a = d4;
        this.f4373b = d5;
    }
}
