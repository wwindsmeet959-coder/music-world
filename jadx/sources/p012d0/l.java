package p012d0;

import p009c0.AbstractC0514p;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class l extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f7453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[] f7454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float[] f7455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float[] f7456g;

    static {
        float[] fArrH = j.h(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, j.c(a.f7408b.f7409a, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f7453d = fArrH;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f7454e = fArr;
        f7455f = j.g(fArrH);
        f7456g = j.g(fArr);
    }

    @Override // p012d0.c
    public final float a(int i4) {
        return i4 == 0 ? 1.0f : 0.5f;
    }

    @Override // p012d0.c
    public final float b(int i4) {
        return i4 == 0 ? 0.0f : -0.5f;
    }

    @Override // p012d0.c
    public final long d(float f4, float f5, float f6) {
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        if (f5 < -0.5f) {
            f5 = -0.5f;
        }
        if (f5 > 0.5f) {
            f5 = 0.5f;
        }
        if (f6 < -0.5f) {
            f6 = -0.5f;
        }
        float f7 = f6 <= 0.5f ? f6 : 0.5f;
        float[] fArr = f7456g;
        float f8 = (fArr[6] * f7) + (fArr[3] * f5) + (fArr[0] * f4);
        float f9 = (fArr[7] * f7) + (fArr[4] * f5) + (fArr[1] * f4);
        float f10 = (fArr[8] * f7) + (fArr[5] * f5) + (fArr[2] * f4);
        float f11 = f8 * f8 * f8;
        float f12 = f9 * f9 * f9;
        float f13 = f10 * f10 * f10;
        float[] fArr2 = f7455f;
        return (((long) Float.floatToRawIntBits((fArr2[7] * f13) + (fArr2[4] * f12) + (fArr2[1] * f11))) & 4294967295L) | (((long) Float.floatToRawIntBits((fArr2[6] * f13) + ((fArr2[3] * f12) + (fArr2[0] * f11)))) << 32);
    }

    @Override // p012d0.c
    public final float e(float f4, float f5, float f6) {
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        if (f5 < -0.5f) {
            f5 = -0.5f;
        }
        if (f5 > 0.5f) {
            f5 = 0.5f;
        }
        if (f6 < -0.5f) {
            f6 = -0.5f;
        }
        float f7 = f6 <= 0.5f ? f6 : 0.5f;
        float[] fArr = f7456g;
        float f8 = (fArr[6] * f7) + (fArr[3] * f5) + (fArr[0] * f4);
        float f9 = (fArr[7] * f7) + (fArr[4] * f5) + (fArr[1] * f4);
        float f10 = (fArr[8] * f7) + (fArr[5] * f5) + (fArr[2] * f4);
        float f11 = f8 * f8 * f8;
        float f12 = f9 * f9 * f9;
        float f13 = f10 * f10 * f10;
        float[] fArr2 = f7455f;
        return (fArr2[8] * f13) + (fArr2[5] * f12) + (fArr2[2] * f11);
    }

    @Override // p012d0.c
    public final long f(float f4, float f5, float f6, float f7, c cVar) {
        float[] fArr = f7453d;
        float f8 = (fArr[6] * f6) + (fArr[3] * f5) + (fArr[0] * f4);
        float f9 = (fArr[7] * f6) + (fArr[4] * f5) + (fArr[1] * f4);
        float f10 = (fArr[8] * f6) + (fArr[5] * f5) + (fArr[2] * f4);
        float fX = d.x(f8);
        float fX2 = d.x(f9);
        float fX3 = d.x(f10);
        float[] fArr2 = f7454e;
        return AbstractC0514p.b((fArr2[6] * fX3) + (fArr2[3] * fX2) + (fArr2[0] * fX), (fArr2[7] * fX3) + (fArr2[4] * fX2) + (fArr2[1] * fX), (fArr2[8] * fX3) + (fArr2[5] * fX2) + (fArr2[2] * fX), f7, cVar);
    }
}
