package p053o;

/* JADX INFO: loaded from: classes.dex */
public final class B implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q f9156b;

    public B(float f4, float f5, float f6) {
        this.f9155a = f6;
        Q q4 = new Q();
        q4.f9210a = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        q4.f9211b = dSqrt;
        q4.f9216g = 1.0f;
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        q4.f9216g = f4;
        q4.f9212c = false;
        if (((float) (dSqrt * dSqrt)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        q4.f9211b = Math.sqrt(f5);
        q4.f9212c = false;
        this.f9156b = q4;
    }

    @Override // p053o.A
    public final float b(long j4, float f4, float f5, float f6) {
        Q q4 = this.f9156b;
        q4.f9210a = f5;
        return Float.intBitsToFloat((int) (q4.a(f4, f6, j4 / 1000000) >> 32));
    }

    @Override // p053o.A
    public final float c(long j4, float f4, float f5, float f6) {
        Q q4 = this.f9156b;
        q4.f9210a = f5;
        return Float.intBitsToFloat((int) (q4.a(f4, f6, j4 / 1000000) & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0144  */
    @Override // p053o.A
    public final long d(float f4, float f5, float f6) {
        double d4;
        double dLog;
        long j4;
        double d5;
        long j5;
        Q q4 = this.f9156b;
        double d6 = q4.f9211b;
        float f7 = (float) (d6 * d6);
        float f8 = q4.f9216g;
        float f9 = this.f9155a;
        float f10 = (f4 - f5) / f9;
        float f11 = f6 / f9;
        if (f8 == 0.0f) {
            j5 = 9223372036854L;
        } else {
            double d7 = f7;
            double d8 = f8;
            double d9 = f11;
            double d10 = f10;
            double d11 = 1.0f;
            double dSqrt = d8 * 2.0d * Math.sqrt(d7);
            double d12 = (dSqrt * dSqrt) - (d7 * 4.0d);
            double d13 = -dSqrt;
            C0658t c0658t = d12 < 0.0d ? new C0658t(0.0d, Math.sqrt(Math.abs(d12))) : new C0658t(Math.sqrt(d12), 0.0d);
            c0658t.f9410a = (c0658t.f9410a + d13) * 0.5d;
            c0658t.f9411b *= 0.5d;
            C0658t c0658t2 = d12 < 0.0d ? new C0658t(0.0d, Math.sqrt(Math.abs(d12))) : new C0658t(Math.sqrt(d12), 0.0d);
            double d14 = -1;
            double d15 = c0658t2.f9410a * d14;
            double d16 = c0658t2.f9411b * d14;
            c0658t2.f9410a = (d15 + d13) * 0.5d;
            c0658t2.f9411b = d16 * 0.5d;
            if (d10 == 0.0d && d9 == 0.0d) {
                j4 = 0;
            } else {
                if (d10 < 0.0d) {
                    d9 = -d9;
                }
                double dAbs = Math.abs(d10);
                if (d8 > 1.0d) {
                    double d17 = c0658t.f9410a;
                    double d18 = c0658t2.f9410a;
                    double d19 = (d17 * dAbs) - d9;
                    double d20 = d17 - d18;
                    double d21 = d19 / d20;
                    double d22 = dAbs - d21;
                    double dLog2 = Math.log(Math.abs(d11 / d22)) / d17;
                    double dLog3 = Math.log(Math.abs(d11 / d21)) / d18;
                    if (Double.isInfinite(dLog2) || Double.isNaN(dLog2)) {
                        dLog2 = dLog3;
                    } else if (!Double.isInfinite(dLog3) && !Double.isNaN(dLog3)) {
                        dLog2 = Math.max(dLog2, dLog3);
                    }
                    double d23 = d22 * d17;
                    double d24 = dLog2;
                    double dLog4 = Math.log(d23 / ((-d21) * d18)) / (d18 - d17);
                    if (Double.isNaN(dLog4) || dLog4 <= 0.0d) {
                        d5 = -d11;
                        dLog = d24;
                    } else if (dLog4 <= 0.0d) {
                        d5 = d11;
                        dLog = Math.log((-((d21 * d18) * d18)) / (d23 * d17)) / d20;
                    } else if ((-((Math.exp(dLog4 * d18) * d21) + (Math.exp(d17 * dLog4) * d22))) < d11) {
                        dLog = (d21 <= 0.0d || d22 >= 0.0d) ? d24 : 0.0d;
                        d5 = -d11;
                    } else {
                        d5 = d11;
                        dLog = Math.log((-((d21 * d18) * d18)) / (d23 * d17)) / d20;
                    }
                    double d25 = d21 * d18;
                    if (Math.abs((Math.exp(d18 * dLog) * d25) + (Math.exp(d17 * dLog) * d23)) >= 1.0E-4d) {
                        int i4 = 0;
                        double dAbs2 = Double.MAX_VALUE;
                        for (double d26 = 0.001d; dAbs2 > d26 && i4 < 100; d26 = 0.001d) {
                            i4++;
                            double d27 = d17 * dLog;
                            double d28 = d18 * dLog;
                            double dExp = dLog - ((((Math.exp(d28) * d21) + (Math.exp(d27) * d22)) + d5) / ((Math.exp(d28) * d25) + (Math.exp(d27) * d23)));
                            dAbs2 = Math.abs(dLog - dExp);
                            dLog = dExp;
                        }
                    }
                } else {
                    C0658t c0658t3 = c0658t;
                    double d29 = d11;
                    if (d8 < 1.0d) {
                        double d30 = c0658t3.f9410a;
                        double d31 = (d9 - (d30 * dAbs)) / c0658t3.f9411b;
                        dLog = Math.log(d29 / Math.sqrt((d31 * d31) + (dAbs * dAbs))) / d30;
                    } else {
                        double d32 = c0658t3.f9410a;
                        double d33 = d32 * dAbs;
                        double d34 = d9 - d33;
                        double dLog5 = Math.log(Math.abs(d29 / dAbs)) / d32;
                        double dLog6 = Math.log(Math.abs(d29 / d34));
                        double dLog7 = dLog6;
                        for (int i5 = 0; i5 < 6; i5++) {
                            dLog7 = dLog6 - Math.log(Math.abs(dLog7 / d32));
                        }
                        double d35 = dLog7 / d32;
                        if (Double.isInfinite(dLog5) || Double.isNaN(dLog5)) {
                            dLog5 = d35;
                        } else if (!Double.isInfinite(d35) && !Double.isNaN(d35)) {
                            dLog5 = Math.max(dLog5, d35);
                        }
                        double d36 = (-(d33 + d34)) / (d32 * d34);
                        double d37 = d32 * d36;
                        double d38 = dLog5;
                        double dExp2 = (Math.exp(d37) * d34 * d36) + (Math.exp(d37) * dAbs);
                        if (Double.isNaN(d36) || d36 <= 0.0d) {
                            d29 = -d29;
                            d4 = d38;
                        } else if (d36 <= 0.0d || (-dExp2) >= d29) {
                            d4 = (-(2.0d / d32)) - (dAbs / d34);
                        } else {
                            d29 = -d29;
                            d4 = (d34 >= 0.0d || dAbs <= 0.0d) ? d38 : 0.0d;
                        }
                        dLog = d4;
                        int i6 = 0;
                        double dAbs3 = Double.MAX_VALUE;
                        while (dAbs3 > 0.001d && i6 < 100) {
                            i6++;
                            double d39 = d32 * dLog;
                            double dExp3 = dLog - (((Math.exp(d39) * ((d34 * dLog) + dAbs)) + d29) / (Math.exp(d39) * (((d39 + ((double) 1)) * d34) + d33)));
                            dAbs3 = Math.abs(dLog - dExp3);
                            dLog = dExp3;
                        }
                    }
                }
                j4 = (long) (1000.0d * dLog);
            }
            j5 = j4;
        }
        return j5 * 1000000;
    }

    @Override // p053o.A
    public final float e(float f4, float f5, float f6) {
        return 0.0f;
    }
}
