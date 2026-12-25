package p053o;

import p009c0.AbstractC0514p;
import p046m0.a;
import p3.d;

/* JADX INFO: renamed from: o.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0659u implements InterfaceC0662x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f9416g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f9417h;

    public C0659u(float f4, float f5, float f6) {
        int iL;
        this.f9413d = f4;
        this.f9414e = f5;
        this.f9415f = f6;
        if (Float.isNaN(f4) || Float.isNaN(f5) || Float.isNaN(f6) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f4 + ", " + f5 + ", " + f6 + ", 1.0.");
        }
        float[] fArr = new float[5];
        float f7 = (f5 - 0.0f) * 3.0f;
        float f8 = (1.0f - f5) * 3.0f;
        double d4 = f7;
        double d5 = f8;
        double d6 = 0.0f;
        double d7 = d5 * 2.0d;
        double d8 = (d4 - d7) + d6;
        if (d8 == 0.0d) {
            iL = d5 == d6 ? 0 : AbstractC0514p.L((float) ((d7 - d6) / (d7 - (d6 * 2.0d))), fArr, 0);
        } else {
            double d9 = -Math.sqrt((d5 * d5) - (d6 * d4));
            double d10 = (-d4) + d5;
            int iL2 = AbstractC0514p.L((float) ((-(d9 + d10)) / d8), fArr, 0);
            iL = AbstractC0514p.L((float) ((d9 - d10) / d8), fArr, iL2) + iL2;
            if (iL > 1) {
                float f9 = fArr[0];
                float f10 = fArr[1];
                if (f9 > f10) {
                    fArr[0] = f10;
                    fArr[1] = f9;
                } else if (f9 == f10) {
                    iL--;
                }
            }
        }
        float f11 = (f8 - f7) * 2.0f;
        int iL3 = AbstractC0514p.L((-f11) / (((0.0f - f8) * 2.0f) - f11), fArr, iL) + iL;
        float fMin = Math.min(0.0f, 1.0f);
        float fMax = Math.max(0.0f, 1.0f);
        for (int i4 = 0; i4 < iL3; i4++) {
            float f12 = fArr[i4];
            float f13 = (((((((((f5 - 1.0f) * 3.0f) + 1.0f) - 0.0f) * f12) + (((1.0f - (f5 * 2.0f)) + 0.0f) * 3.0f)) * f12) + f7) * f12) + 0.0f;
            fMin = Math.min(fMin, f13);
            fMax = Math.max(fMax, f13);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
        this.f9416g = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        this.f9417h = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x013f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0171  */
    @Override // p053o.InterfaceC0662x
    public final float a(float f4) {
        float fX;
        float fCos;
        if (f4 <= 0.0f || f4 >= 1.0f) {
            return f4;
        }
        float f5 = 0.0f - f4;
        float f6 = this.f9413d;
        float f7 = f6 - f4;
        float f8 = this.f9415f;
        float f9 = f8 - f4;
        double d4 = f5;
        double d5 = ((d4 - (((double) f7) * 2.0d)) + ((double) f9)) * 3.0d;
        double d6 = ((double) (f7 - f5)) * 3.0d;
        double d7 = (((double) (f7 - f9)) * 3.0d) + ((double) (-f5)) + ((double) (1.0f - f4));
        float f10 = Float.NaN;
        if (Math.abs(d7 - 0.0d) >= 1.0E-7d) {
            double d8 = d5 / d7;
            double d9 = d6 / d7;
            double d10 = ((d9 * 3.0d) - (d8 * d8)) / 9.0d;
            double d11 = (((d4 / d7) * 27.0d) + ((((2.0d * d8) * d8) * d8) - ((9.0d * d8) * d9))) / 54.0d;
            double d12 = d10 * d10 * d10;
            double d13 = (d11 * d11) + d12;
            double d14 = d8 / 3.0d;
            if (d13 < 0.0d) {
                double dSqrt = Math.sqrt(-d12);
                double d15 = (-d11) / dSqrt;
                if (d15 < -1.0d) {
                    d15 = -1.0d;
                }
                if (d15 > 1.0d) {
                    d15 = 1.0d;
                }
                double dAcos = Math.acos(d15);
                double dX = d.x((float) dSqrt) * 2.0f;
                fCos = (float) ((Math.cos(dAcos / 3.0d) * dX) - d14);
                if (fCos < 0.0f) {
                    if (fCos >= -8.34465E-7f) {
                        fCos = 0.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                } else if (fCos > 1.0f) {
                    if (fCos <= 1.0000008f) {
                        fCos = 1.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                }
                if (Float.isNaN(fCos)) {
                    fCos = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dX) - d14);
                    if (fCos < 0.0f) {
                        if (fCos >= -8.34465E-7f) {
                            fCos = 0.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    } else if (fCos > 1.0f) {
                        if (fCos <= 1.0000008f) {
                            fCos = 1.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    }
                    if (Float.isNaN(fCos)) {
                        fX = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dX) - d14);
                        if (fX < 0.0f) {
                            if (fX >= -8.34465E-7f) {
                                fX = 0.0f;
                            }
                            f10 = fX;
                        } else {
                            if (fX > 1.0f) {
                                if (fX <= 1.0000008f) {
                                    fX = 1.0f;
                                }
                            }
                            f10 = fX;
                        }
                        fX = Float.NaN;
                        f10 = fX;
                    }
                }
                f10 = fCos;
            } else if (d13 == 0.0d) {
                float f11 = -d.x((float) d11);
                float f12 = (float) d14;
                float f13 = (f11 * 2.0f) - f12;
                if (f13 < 0.0f) {
                    if (f13 >= -8.34465E-7f) {
                        f13 = 0.0f;
                    } else {
                        f13 = Float.NaN;
                    }
                } else if (f13 > 1.0f) {
                    if (f13 <= 1.0000008f) {
                        f13 = 1.0f;
                    } else {
                        f13 = Float.NaN;
                    }
                }
                if (Float.isNaN(f13)) {
                    fX = (-f11) - f12;
                    if (fX < 0.0f) {
                        if (fX >= -8.34465E-7f) {
                            fX = 0.0f;
                        }
                        f10 = fX;
                    } else {
                        if (fX > 1.0f) {
                            if (fX <= 1.0000008f) {
                                fX = 1.0f;
                            }
                        }
                        f10 = fX;
                    }
                    fX = Float.NaN;
                    f10 = fX;
                } else {
                    f10 = f13;
                }
            } else {
                double dSqrt2 = Math.sqrt(d13);
                fX = (float) (((double) (d.x((float) ((-d11) + dSqrt2)) - d.x((float) (d11 + dSqrt2)))) - d14);
                if (fX < 0.0f) {
                    if (fX >= -8.34465E-7f) {
                        fX = 0.0f;
                    } else {
                        fX = Float.NaN;
                    }
                } else if (fX > 1.0f) {
                    if (fX <= 1.0000008f) {
                        fX = 1.0f;
                    } else {
                        fX = Float.NaN;
                    }
                }
                f10 = fX;
            }
        } else if (Math.abs(d5 - 0.0d) >= 1.0E-7d) {
            double dSqrt3 = Math.sqrt((d6 * d6) - ((4.0d * d5) * d4));
            double d16 = d5 * 2.0d;
            fCos = (float) ((dSqrt3 - d6) / d16);
            if (fCos < 0.0f) {
                if (fCos >= -8.34465E-7f) {
                    fCos = 0.0f;
                } else {
                    fCos = Float.NaN;
                }
            } else if (fCos > 1.0f) {
                if (fCos <= 1.0000008f) {
                    fCos = 1.0f;
                } else {
                    fCos = Float.NaN;
                }
            }
            if (Float.isNaN(fCos)) {
                fX = (float) (((-d6) - dSqrt3) / d16);
                if (fX < 0.0f) {
                    if (fX >= -8.34465E-7f) {
                        fX = 0.0f;
                    }
                    f10 = fX;
                } else {
                    if (fX > 1.0f) {
                        if (fX <= 1.0000008f) {
                            fX = 1.0f;
                        }
                    }
                    f10 = fX;
                }
                fX = Float.NaN;
                f10 = fX;
            } else {
                f10 = fCos;
            }
        } else if (Math.abs(d6 - 0.0d) >= 1.0E-7d) {
            fX = (float) ((-d4) / d6);
            if (fX < 0.0f) {
                if (fX >= -8.34465E-7f) {
                    fX = 0.0f;
                }
                f10 = fX;
            } else {
                if (fX > 1.0f) {
                    if (fX <= 1.0000008f) {
                        fX = 1.0f;
                    }
                }
                f10 = fX;
            }
            fX = Float.NaN;
            f10 = fX;
        }
        boolean zIsNaN = Float.isNaN(f10);
        float f14 = this.f9414e;
        if (!zIsNaN) {
            float f15 = ((((((f14 - 1.0f) + 0.33333334f) * f10) + (1.0f - (2.0f * f14))) * f10) + f14) * 3.0f * f10;
            float f16 = this.f9416g;
            if (f15 < f16) {
                f15 = f16;
            }
            float f17 = this.f9417h;
            return f15 > f17 ? f17 : f15;
        }
        throw new IllegalArgumentException("The cubic curve with parameters (" + f6 + ", " + f14 + ", " + f8 + ", 1.0) has no solution at " + f4);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0659u) {
            C0659u c0659u = (C0659u) obj;
            if (this.f9413d == c0659u.f9413d && this.f9414e == c0659u.f9414e && this.f9415f == c0659u.f9415f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + a.a(this.f9415f, a.a(this.f9414e, Float.hashCode(this.f9413d) * 31, 31), 31);
    }

    public final String toString() {
        return "CubicBezierEasing(a=" + this.f9413d + ", b=" + this.f9414e + ", c=" + this.f9415f + ", d=1.0)";
    }
}
