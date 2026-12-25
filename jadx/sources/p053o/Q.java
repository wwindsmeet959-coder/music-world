package p053o;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f9211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f9213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f9214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f9215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9216g;

    public final long a(float f4, float f5, long j4) {
        double dCos;
        double dExp;
        if (!this.f9212c) {
            if (this.f9210a == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f6 = this.f9216g;
            double d4 = f6;
            double d5 = d4 * d4;
            if (f6 > 1.0f) {
                double d6 = this.f9211b;
                double d7 = d5 - ((double) 1);
                this.f9213d = (Math.sqrt(d7) * d6) + (((double) (-f6)) * d6);
                double d8 = -this.f9216g;
                double d9 = this.f9211b;
                this.f9214e = (d8 * d9) - (Math.sqrt(d7) * d9);
            } else if (f6 >= 0.0f && f6 < 1.0f) {
                this.f9215f = Math.sqrt(((double) 1) - d5) * this.f9211b;
            }
            this.f9212c = true;
        }
        float f7 = f4 - this.f9210a;
        double d10 = j4 / 1000.0d;
        float f8 = this.f9216g;
        if (f8 > 1.0f) {
            double d11 = f7;
            double d12 = this.f9214e;
            double d13 = ((d12 * d11) - ((double) f5)) / (d12 - this.f9213d);
            double d14 = d11 - d13;
            dExp = (Math.exp(this.f9213d * d10) * d13) + (Math.exp(d12 * d10) * d14);
            double d15 = this.f9214e;
            double dExp2 = Math.exp(d15 * d10) * d14 * d15;
            double d16 = this.f9213d;
            dCos = (Math.exp(d16 * d10) * d13 * d16) + dExp2;
        } else if (f8 == 1.0f) {
            double d17 = this.f9211b;
            double d18 = f7;
            double d19 = (d17 * d18) + ((double) f5);
            double d20 = (d19 * d10) + d18;
            dExp = Math.exp((-d17) * d10) * d20;
            double dExp3 = Math.exp((-this.f9211b) * d10) * d20;
            double d21 = -this.f9211b;
            dCos = (dExp3 * d21) + (Math.exp(d21 * d10) * d19);
        } else {
            double d22 = ((double) 1) / this.f9215f;
            double d23 = this.f9211b;
            double d24 = f7;
            double d25 = ((((double) f8) * d23 * d24) + ((double) f5)) * d22;
            double dExp4 = Math.exp(((double) (-f8)) * d23 * d10) * ((Math.sin(this.f9215f * d10) * d25) + (Math.cos(this.f9215f * d10) * d24));
            double d26 = this.f9211b;
            float f9 = this.f9216g;
            double d27 = (-d26) * dExp4 * ((double) f9);
            double dExp5 = Math.exp(((double) (-f9)) * d26 * d10);
            double d28 = this.f9215f;
            double dSin = Math.sin(d28 * d10) * (-d28) * d24;
            double d29 = this.f9215f;
            dCos = (((Math.cos(d29 * d10) * d25 * d29) + dSin) * dExp5) + d27;
            dExp = dExp4;
        }
        return (((long) Float.floatToRawIntBits((float) (dExp + ((double) this.f9210a)))) << 32) | (((long) Float.floatToRawIntBits((float) dCos)) & 4294967295L);
    }
}
