package p058p0;

import B1.c;
import p013d1.L;
import p013d1.r;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9992a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9993b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a[] f9995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f9997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f9998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f9999h;

    public b() {
        int i4;
        int iB = AbstractC0649j.b(1);
        if (iB == 0) {
            i4 = 3;
        } else {
            if (iB != 1) {
                throw new c();
            }
            i4 = 2;
        }
        this.f9994c = i4;
        this.f9995d = new a[20];
        this.f9997f = new float[20];
        this.f9998g = new float[20];
        this.f9999h = new float[3];
    }

    public final void a(float f4, long j4) {
        int i4 = (this.f9996e + 1) % 20;
        this.f9996e = i4;
        a[] aVarArr = this.f9995d;
        a aVar = aVarArr[i4];
        if (aVar != null) {
            aVar.f9990a = j4;
            aVar.f9991b = f4;
        } else {
            a aVar2 = new a();
            aVar2.f9990a = j4;
            aVar2.f9991b = f4;
            aVarArr[i4] = aVar2;
        }
    }

    public final float b(float f4) {
        int i4;
        float[] fArr;
        float[] fArr2;
        boolean z3;
        float f5;
        float fSignum;
        float f6 = 0.0f;
        if (f4 <= 0.0f) {
            r.r("maximumVelocity should be a positive value. You specified=" + f4);
            throw null;
        }
        int i5 = this.f9996e;
        a[] aVarArr = this.f9995d;
        a aVar = aVarArr[i5];
        if (aVar == null) {
            f5 = 0.0f;
        } else {
            int i6 = 0;
            a aVar2 = aVar;
            do {
                a aVar3 = aVarArr[i5];
                boolean z4 = this.f9992a;
                i4 = this.f9993b;
                fArr = this.f9997f;
                fArr2 = this.f9998g;
                if (aVar3 == null) {
                    z3 = z4;
                    break;
                }
                long j4 = aVar.f9990a;
                int i7 = i5;
                long j5 = aVar3.f9990a;
                float f7 = j4 - j5;
                z3 = z4;
                float fAbs = Math.abs(j5 - aVar2.f9990a);
                aVar2 = (i4 == 1 || z3) ? aVar3 : aVar;
                if (f7 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i6] = aVar3.f9991b;
                fArr2[i6] = -f7;
                i5 = (i7 == 0 ? 20 : i7) - 1;
                i6++;
            } while (i6 < 20);
            if (i6 >= this.f9994c) {
                int iB = AbstractC0649j.b(i4);
                if (iB == 0) {
                    try {
                        float[] fArr3 = this.f9999h;
                        L.q(fArr2, fArr, i6, fArr3);
                        fSignum = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        fSignum = 0.0f;
                    }
                } else {
                    if (iB != 1) {
                        throw new c();
                    }
                    int i8 = i6 - 1;
                    float f8 = fArr2[i8];
                    int i9 = i8;
                    float fAbs2 = 0.0f;
                    while (i9 > 0) {
                        int i10 = i9 - 1;
                        float f9 = fArr2[i10];
                        if (f8 != f9) {
                            float f10 = (z3 ? -fArr[i10] : fArr[i9] - fArr[i10]) / (f8 - f9);
                            fAbs2 += Math.abs(f10) * (f10 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2))));
                            if (i9 == i8) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i9--;
                        f8 = f9;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2));
                }
                f6 = fSignum * 1000;
            } else {
                f6 = 0.0f;
            }
            f5 = 0.0f;
        }
        if (f6 == f5 || Float.isNaN(f6)) {
            return f5;
        }
        return f6 > f5 ? E1.b.z(f6, f4) : E1.b.y(f6, -f4);
    }
}
