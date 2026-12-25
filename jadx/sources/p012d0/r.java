package p012d0;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f7480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f7481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f7482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f7483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f7484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f7485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f7486g;

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000f: CONSTRUCTOR (r16v0 double), (r18v0 double), (r20v0 double), (r22v0 double), (r24v0 double), (0.0d double), (0.0d double) A[MD:(double, double, double, double, double, double, double):void (m)] (LINE:1) call: d0.r.<init>(double, double, double, double, double, double, double):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ r(double d4, double d5, double d6, double d7, double d8) {
        this(d4, d5, d6, d7, d8, 0.0d, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Double.compare(this.f7480a, rVar.f7480a) == 0 && Double.compare(this.f7481b, rVar.f7481b) == 0 && Double.compare(this.f7482c, rVar.f7482c) == 0 && Double.compare(this.f7483d, rVar.f7483d) == 0 && Double.compare(this.f7484e, rVar.f7484e) == 0 && Double.compare(this.f7485f, rVar.f7485f) == 0 && Double.compare(this.f7486g, rVar.f7486g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f7486g) + ((Double.hashCode(this.f7485f) + ((Double.hashCode(this.f7484e) + ((Double.hashCode(this.f7483d) + ((Double.hashCode(this.f7482c) + ((Double.hashCode(this.f7481b) + (Double.hashCode(this.f7480a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f7480a + ", a=" + this.f7481b + ", b=" + this.f7482c + ", c=" + this.f7483d + ", d=" + this.f7484e + ", e=" + this.f7485f + ", f=" + this.f7486g + ')';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public r(double d4, double d5, double d6, double d7, double d8, double d9, double d10) {
        this.f7480a = d4;
        this.f7481b = d5;
        this.f7482c = d6;
        this.f7483d = d7;
        this.f7484e = d8;
        this.f7485f = d9;
        this.f7486g = d10;
        if (Double.isNaN(d5) || Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d8) || Double.isNaN(d9) || Double.isNaN(d10) || Double.isNaN(d4)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d8 < 0.0d || d8 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d8);
        }
        if (d8 == 0.0d && (d5 == 0.0d || d4 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d8 >= 1.0d && d7 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d5 == 0.0d || d4 == 0.0d) && d7 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d7 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d5 < 0.0d || d4 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }
}
