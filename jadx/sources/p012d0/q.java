package p012d0;

import E2.l;
import androidx.media3.extractor.metadata.id3.a;
import java.util.Arrays;
import p009c0.AbstractC0514p;

/* JADX INFO: loaded from: classes.dex */
public final class q extends c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f7465r = new a(7);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f7466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f7469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f7470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f7471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f7472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f7473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p f7474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m f7475m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final i f7476n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p f7477o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final m f7478p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f7479q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r10v5, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r10v8, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r10v9, resolved type: boolean */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:40:0x022c  */
    /* JADX WARN: Code duplicated, block: B:65:0x027e  */
    /* JADX WARN: Code duplicated, block: B:77:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public q(String str, float[] fArr, s sVar, float[] fArr2, i iVar, i iVar2, float f4, float f5, r rVar, int i4) {
        int i5;
        boolean z3;
        q qVar;
        double d4;
        super(str, i4, b.f7410a);
        int i6 = 0;
        int i7 = 1;
        this.f7466d = sVar;
        this.f7467e = f4;
        this.f7468f = f5;
        this.f7469g = rVar;
        this.f7473k = iVar;
        this.f7474l = new p(this, i7);
        this.f7475m = new m(this, i6);
        this.f7476n = iVar2;
        this.f7477o = new p(this, i6);
        this.f7478p = new m(this, i7);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f4 >= f5) {
            throw new IllegalArgumentException("Invalid range: min=" + f4 + ", max=" + f5 + "; min must be strictly < max");
        }
        float[] fArr3 = new float[6];
        if (fArr.length == 9) {
            float f6 = fArr[0];
            float f7 = fArr[1];
            float f8 = f6 + f7 + fArr[2];
            fArr3[0] = f6 / f8;
            fArr3[1] = f7 / f8;
            float f9 = fArr[3];
            float f10 = fArr[4];
            float f11 = f9 + f10 + fArr[5];
            fArr3[2] = f9 / f11;
            fArr3[3] = f10 / f11;
            float f12 = fArr[6];
            float f13 = fArr[7];
            float f14 = f12 + f13 + fArr[8];
            fArr3[4] = f12 / f14;
            fArr3[5] = f13 / f14;
        } else {
            System.arraycopy(fArr, 0, fArr3, 0, 6);
        }
        this.f7470h = fArr3;
        if (fArr2 == null) {
            float f15 = fArr3[0];
            float f16 = fArr3[1];
            float f17 = fArr3[2];
            float f18 = fArr3[3];
            float f19 = fArr3[4];
            float f20 = fArr3[5];
            float f21 = 1;
            float f22 = (f21 - f15) / f16;
            float f23 = (f21 - f17) / f18;
            float f24 = (f21 - f19) / f20;
            float f25 = sVar.f7487a;
            float f26 = sVar.f7488b;
            float f27 = (f21 - f25) / f26;
            float f28 = f15 / f16;
            float f29 = (f17 / f18) - f28;
            float f30 = (f25 / f26) - f28;
            float f31 = f23 - f22;
            float f32 = (f19 / f20) - f28;
            float f33 = (((f27 - f22) * f29) - (f30 * f31)) / (((f24 - f22) * f29) - (f31 * f32));
            float f34 = (f30 - (f32 * f33)) / f29;
            float f35 = (1.0f - f34) - f33;
            float f36 = f35 / f16;
            float f37 = f34 / f18;
            float f38 = f33 / f20;
            this.f7471i = new float[]{f36 * f15, f35, ((1.0f - f15) - f16) * f36, f37 * f17, f34, ((1.0f - f17) - f18) * f37, f38 * f19, f33, ((1.0f - f19) - f20) * f38};
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.f7471i = fArr2;
        }
        this.f7472j = j.g(this.f7471i);
        float fB = j.b(fArr3);
        float[] fArr4 = d.f7418a;
        if (fB / j.b(d.f7419b) > 0.9f) {
            float[] fArr5 = d.f7418a;
            float f39 = fArr3[0];
            float f40 = fArr5[0];
            float f41 = fArr3[1];
            float f42 = fArr5[1];
            float f43 = fArr3[2] - fArr5[2];
            float f44 = fArr3[3] - fArr5[3];
            float f45 = fArr3[4];
            float f46 = fArr5[4];
            float f47 = fArr3[5];
            float f48 = fArr5[5];
            float[] fArr6 = {f39 - f40, f41 - f42, f43, f44, f45 - f46, f47 - f48};
            if (j.f(fArr6[0], fArr6[1], f40 - f46, f42 - f48) < 0.0f) {
                i5 = 0;
            } else if (j.f(fArr5[0] - fArr5[2], fArr5[1] - fArr5[3], fArr6[0], fArr6[1]) >= 0.0f && j.f(fArr6[2], fArr6[3], fArr5[2] - fArr5[0], fArr5[3] - fArr5[1]) >= 0.0f && j.f(fArr5[2] - fArr5[4], fArr5[3] - fArr5[5], fArr6[2], fArr6[3]) >= 0.0f && j.f(fArr6[4], fArr6[5], fArr5[4] - fArr5[2], fArr5[5] - fArr5[3]) >= 0.0f) {
                i5 = 0;
                if (j.f(fArr5[4] - fArr5[0], fArr5[5] - fArr5[1], fArr6[4], fArr6[5]) < 0.0f) {
                }
            } else {
                i5 = 0;
            }
            int i8 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
        } else {
            i5 = 0;
            int i9 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
        }
        if (i4 != 0) {
            float[] fArr7 = d.f7418a;
            if (fArr3 != fArr7) {
                int i10 = i5;
                while (true) {
                    if (i10 < 6) {
                        if (Float.compare(fArr3[i10], fArr7[i10]) == 0 || Math.abs(fArr3[i10] - fArr7[i10]) <= 0.001f) {
                            i10++;
                        }
                    } else {
                        if (j.d(sVar, j.f7450d)) {
                            break;
                        }
                        float[] fArr8 = d.f7418a;
                        qVar = d.f7420c;
                        d4 = 0.0d;
                        while (true) {
                            if (d4 <= 1.0d) {
                                z3 = 1;
                                break;
                            } else if (Math.abs(iVar.b(d4) - qVar.f7473k.b(d4)) <= 0.001d) {
                            }
                            d4 += 0.00392156862745098d;
                        }
                    }
                    z3 = i5;
                    break;
                }
            }
            if (j.d(sVar, j.f7450d) || f4 != 0.0f || f5 != 1.0f) {
                z3 = i5;
                break;
            }
            float[] fArr9 = d.f7418a;
            qVar = d.f7420c;
            d4 = 0.0d;
            while (true) {
                if (d4 <= 1.0d) {
                    z3 = 1;
                    break;
                } else {
                    if (Math.abs(iVar.b(d4) - qVar.f7473k.b(d4)) <= 0.001d || Math.abs(iVar2.b(d4) - qVar.f7476n.b(d4)) > 0.001d) {
                        z3 = i5;
                        break;
                    }
                    d4 += 0.00392156862745098d;
                }
            }
        } else {
            z3 = 1;
        }
        this.f7479q = z3;
    }

    @Override // p012d0.c
    public final float a(int i4) {
        return this.f7468f;
    }

    @Override // p012d0.c
    public final float b(int i4) {
        return this.f7467e;
    }

    @Override // p012d0.c
    public final boolean c() {
        return this.f7479q;
    }

    @Override // p012d0.c
    public final long d(float f4, float f5, float f6) {
        double d4 = f4;
        m mVar = this.f7478p;
        float fB = (float) mVar.b(d4);
        float fB2 = (float) mVar.b(f5);
        float fB3 = (float) mVar.b(f6);
        float[] fArr = this.f7471i;
        float f7 = (fArr[6] * fB3) + (fArr[3] * fB2) + (fArr[0] * fB);
        return (((long) Float.floatToRawIntBits((fArr[7] * fB3) + (fArr[4] * fB2) + (fArr[1] * fB))) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32);
    }

    @Override // p012d0.c
    public final float e(float f4, float f5, float f6) {
        double d4 = f4;
        m mVar = this.f7478p;
        float fB = (float) mVar.b(d4);
        float fB2 = (float) mVar.b(f5);
        float fB3 = (float) mVar.b(f6);
        float[] fArr = this.f7471i;
        return (fArr[8] * fB3) + (fArr[5] * fB2) + (fArr[2] * fB);
    }

    @Override // p012d0.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        q qVar = (q) obj;
        if (Float.compare(qVar.f7467e, this.f7467e) != 0 || Float.compare(qVar.f7468f, this.f7468f) != 0 || !l.a(this.f7466d, qVar.f7466d) || !Arrays.equals(this.f7470h, qVar.f7470h)) {
            return false;
        }
        r rVar = qVar.f7469g;
        r rVar2 = this.f7469g;
        if (rVar2 != null) {
            return l.a(rVar2, rVar);
        }
        if (rVar == null) {
            return true;
        }
        if (l.a(this.f7473k, qVar.f7473k)) {
            return l.a(this.f7476n, qVar.f7476n);
        }
        return false;
    }

    @Override // p012d0.c
    public final long f(float f4, float f5, float f6, float f7, c cVar) {
        float[] fArr = this.f7472j;
        float f8 = (fArr[6] * f6) + (fArr[3] * f5) + (fArr[0] * f4);
        float f9 = (fArr[7] * f6) + (fArr[4] * f5) + (fArr[1] * f4);
        float f10 = (fArr[8] * f6) + (fArr[5] * f5) + (fArr[2] * f4);
        m mVar = this.f7475m;
        return AbstractC0514p.b((float) mVar.b(f8), (float) mVar.b(f9), (float) mVar.b(f10), f7, cVar);
    }

    @Override // p012d0.c
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f7470h) + ((this.f7466d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f4 = this.f7467e;
        int iFloatToIntBits = (iHashCode + (f4 == 0.0f ? 0 : Float.floatToIntBits(f4))) * 31;
        float f5 = this.f7468f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f5 == 0.0f ? 0 : Float.floatToIntBits(f5))) * 31;
        r rVar = this.f7469g;
        int iHashCode2 = iFloatToIntBits2 + (rVar != null ? rVar.hashCode() : 0);
        if (rVar == null) {
            return this.f7476n.hashCode() + ((this.f7473k.hashCode() + (iHashCode2 * 31)) * 31);
        }
        return iHashCode2;
    }

    public q(String str, float[] fArr, s sVar, final r rVar, int i4) {
        i iVar;
        i iVar2;
        double d4 = rVar.f7485f;
        double d5 = rVar.f7486g;
        if (d4 == 0.0d && d5 == 0.0d) {
            final int i5 = 0;
            iVar = new i() { // from class: d0.o
                @Override // p012d0.i
                public final double b(double d6) {
                    switch (i5) {
                        case 0:
                            r rVar2 = rVar;
                            double d7 = rVar2.f7484e;
                            double d8 = rVar2.f7483d;
                            return d6 >= d7 * d8 ? (Math.pow(d6, 1.0d / rVar2.f7480a) - rVar2.f7482c) / rVar2.f7481b : d6 / d8;
                        case 1:
                            r rVar3 = rVar;
                            double d9 = rVar3.f7481b;
                            double d10 = rVar3.f7484e;
                            double d11 = rVar3.f7483d;
                            return d6 >= d10 * d11 ? (Math.pow(d6 - rVar3.f7485f, 1.0d / rVar3.f7480a) - rVar3.f7482c) / d9 : (d6 - rVar3.f7486g) / d11;
                        case 2:
                            r rVar4 = rVar;
                            return d6 >= rVar4.f7484e ? Math.pow((rVar4.f7481b * d6) + rVar4.f7482c, rVar4.f7480a) : d6 * rVar4.f7483d;
                        default:
                            r rVar5 = rVar;
                            double d12 = rVar5.f7481b;
                            if (d6 >= rVar5.f7484e) {
                                return Math.pow((d12 * d6) + rVar5.f7482c, rVar5.f7480a) + rVar5.f7485f;
                            }
                            return rVar5.f7486g + (rVar5.f7483d * d6);
                    }
                }
            };
        } else {
            final int i6 = 1;
            iVar = new i() { // from class: d0.o
                @Override // p012d0.i
                public final double b(double d6) {
                    switch (i6) {
                        case 0:
                            r rVar2 = rVar;
                            double d7 = rVar2.f7484e;
                            double d8 = rVar2.f7483d;
                            return d6 >= d7 * d8 ? (Math.pow(d6, 1.0d / rVar2.f7480a) - rVar2.f7482c) / rVar2.f7481b : d6 / d8;
                        case 1:
                            r rVar3 = rVar;
                            double d9 = rVar3.f7481b;
                            double d10 = rVar3.f7484e;
                            double d11 = rVar3.f7483d;
                            return d6 >= d10 * d11 ? (Math.pow(d6 - rVar3.f7485f, 1.0d / rVar3.f7480a) - rVar3.f7482c) / d9 : (d6 - rVar3.f7486g) / d11;
                        case 2:
                            r rVar4 = rVar;
                            return d6 >= rVar4.f7484e ? Math.pow((rVar4.f7481b * d6) + rVar4.f7482c, rVar4.f7480a) : d6 * rVar4.f7483d;
                        default:
                            r rVar5 = rVar;
                            double d12 = rVar5.f7481b;
                            if (d6 >= rVar5.f7484e) {
                                return Math.pow((d12 * d6) + rVar5.f7482c, rVar5.f7480a) + rVar5.f7485f;
                            }
                            return rVar5.f7486g + (rVar5.f7483d * d6);
                    }
                }
            };
        }
        i iVar3 = iVar;
        if (d4 == 0.0d && d5 == 0.0d) {
            final int i7 = 2;
            iVar2 = new i() { // from class: d0.o
                @Override // p012d0.i
                public final double b(double d6) {
                    switch (i7) {
                        case 0:
                            r rVar2 = rVar;
                            double d7 = rVar2.f7484e;
                            double d8 = rVar2.f7483d;
                            return d6 >= d7 * d8 ? (Math.pow(d6, 1.0d / rVar2.f7480a) - rVar2.f7482c) / rVar2.f7481b : d6 / d8;
                        case 1:
                            r rVar3 = rVar;
                            double d9 = rVar3.f7481b;
                            double d10 = rVar3.f7484e;
                            double d11 = rVar3.f7483d;
                            return d6 >= d10 * d11 ? (Math.pow(d6 - rVar3.f7485f, 1.0d / rVar3.f7480a) - rVar3.f7482c) / d9 : (d6 - rVar3.f7486g) / d11;
                        case 2:
                            r rVar4 = rVar;
                            return d6 >= rVar4.f7484e ? Math.pow((rVar4.f7481b * d6) + rVar4.f7482c, rVar4.f7480a) : d6 * rVar4.f7483d;
                        default:
                            r rVar5 = rVar;
                            double d12 = rVar5.f7481b;
                            if (d6 >= rVar5.f7484e) {
                                return Math.pow((d12 * d6) + rVar5.f7482c, rVar5.f7480a) + rVar5.f7485f;
                            }
                            return rVar5.f7486g + (rVar5.f7483d * d6);
                    }
                }
            };
        } else {
            final int i8 = 3;
            iVar2 = new i() { // from class: d0.o
                @Override // p012d0.i
                public final double b(double d6) {
                    switch (i8) {
                        case 0:
                            r rVar2 = rVar;
                            double d7 = rVar2.f7484e;
                            double d8 = rVar2.f7483d;
                            return d6 >= d7 * d8 ? (Math.pow(d6, 1.0d / rVar2.f7480a) - rVar2.f7482c) / rVar2.f7481b : d6 / d8;
                        case 1:
                            r rVar3 = rVar;
                            double d9 = rVar3.f7481b;
                            double d10 = rVar3.f7484e;
                            double d11 = rVar3.f7483d;
                            return d6 >= d10 * d11 ? (Math.pow(d6 - rVar3.f7485f, 1.0d / rVar3.f7480a) - rVar3.f7482c) / d9 : (d6 - rVar3.f7486g) / d11;
                        case 2:
                            r rVar4 = rVar;
                            return d6 >= rVar4.f7484e ? Math.pow((rVar4.f7481b * d6) + rVar4.f7482c, rVar4.f7480a) : d6 * rVar4.f7483d;
                        default:
                            r rVar5 = rVar;
                            double d12 = rVar5.f7481b;
                            if (d6 >= rVar5.f7484e) {
                                return Math.pow((d12 * d6) + rVar5.f7482c, rVar5.f7480a) + rVar5.f7485f;
                            }
                            return rVar5.f7486g + (rVar5.f7483d * d6);
                    }
                }
            };
        }
        this(str, fArr, sVar, null, iVar3, iVar2, 0.0f, 1.0f, rVar, i4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q(String str, float[] fArr, s sVar, final double d4, float f4, float f5, int i4) {
        i iVar;
        i iVar2 = f7465r;
        if (d4 == 1.0d) {
            iVar = iVar2;
        } else {
            final int i5 = 0;
            iVar = new i() { // from class: d0.n
                @Override // p012d0.i
                public final double b(double d5) {
                    switch (i5) {
                        case 0:
                            if (d5 < 0.0d) {
                                d5 = 0.0d;
                            }
                            return Math.pow(d5, 1.0d / d4);
                        default:
                            if (d5 < 0.0d) {
                                d5 = 0.0d;
                            }
                            return Math.pow(d5, d4);
                    }
                }
            };
        }
        if (d4 != 1.0d) {
            final int i6 = 1;
            iVar2 = new i() { // from class: d0.n
                @Override // p012d0.i
                public final double b(double d5) {
                    switch (i6) {
                        case 0:
                            if (d5 < 0.0d) {
                                d5 = 0.0d;
                            }
                            return Math.pow(d5, 1.0d / d4);
                        default:
                            if (d5 < 0.0d) {
                                d5 = 0.0d;
                            }
                            return Math.pow(d5, d4);
                    }
                }
            };
        }
        this(str, fArr, sVar, null, iVar, iVar2, f4, f5, new r(d4, 1.0d, 0.0d, 0.0d, 0.0d), i4);
    }
}
