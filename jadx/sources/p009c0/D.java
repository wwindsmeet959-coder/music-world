package p009c0;

import E2.l;
import N2.p;
import java.util.Arrays;
import p000a.a;
import p005b0.b;
import p005b0.c;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f7200a;

    public static float[] a() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static final long b(long j4, float[] fArr) {
        float fD = c.d(j4);
        float fE = c.e(j4);
        float f4 = 1 / (((fArr[7] * fE) + (fArr[3] * fD)) + fArr[15]);
        if (Float.isInfinite(f4) || Float.isNaN(f4)) {
            f4 = 0.0f;
        }
        return a.P(((fArr[4] * fE) + (fArr[0] * fD) + fArr[12]) * f4, ((fArr[5] * fE) + (fArr[1] * fD) + fArr[13]) * f4);
    }

    public static final void c(float[] fArr, b bVar) {
        long jB = b(a.P(bVar.f7056a, bVar.f7057b), fArr);
        long jB2 = b(a.P(bVar.f7056a, bVar.f7059d), fArr);
        long jB3 = b(a.P(bVar.f7058c, bVar.f7057b), fArr);
        long jB4 = b(a.P(bVar.f7058c, bVar.f7059d), fArr);
        bVar.f7056a = Math.min(Math.min(c.d(jB), c.d(jB2)), Math.min(c.d(jB3), c.d(jB4)));
        bVar.f7057b = Math.min(Math.min(c.e(jB), c.e(jB2)), Math.min(c.e(jB3), c.e(jB4)));
        bVar.f7058c = Math.max(Math.max(c.d(jB), c.d(jB2)), Math.max(c.d(jB3), c.d(jB4)));
        bVar.f7059d = Math.max(Math.max(c.e(jB), c.e(jB2)), Math.max(c.e(jB3), c.e(jB4)));
    }

    public static final void d(float[] fArr) {
        int i4 = 0;
        while (i4 < 4) {
            int i5 = 0;
            while (i5 < 4) {
                fArr[(i5 * 4) + i4] = i4 == i5 ? 1.0f : 0.0f;
                i5++;
            }
            i4++;
        }
    }

    public static final void e(float[] fArr, float f4) {
        double d4 = (((double) f4) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d4);
        float fSin = (float) Math.sin(d4);
        float f5 = fArr[0];
        float f6 = fArr[4];
        float f7 = (fSin * f6) + (fCos * f5);
        float f8 = -fSin;
        float f9 = (f6 * fCos) + (f5 * f8);
        float f10 = fArr[1];
        float f11 = fArr[5];
        float f12 = (fSin * f11) + (fCos * f10);
        float f13 = (f11 * fCos) + (f10 * f8);
        float f14 = fArr[2];
        float f15 = fArr[6];
        float f16 = (fSin * f15) + (fCos * f14);
        float f17 = (f15 * fCos) + (f14 * f8);
        float f18 = fArr[3];
        float f19 = fArr[7];
        float f20 = (fSin * f19) + (fCos * f18);
        fArr[0] = f7;
        fArr[1] = f12;
        fArr[2] = f16;
        fArr[3] = f20;
        fArr[4] = f9;
        fArr[5] = f13;
        fArr[6] = f17;
        fArr[7] = (fCos * f19) + (f8 * f18);
    }

    public static final void f(float[] fArr, float f4, float f5, float f6) {
        fArr[0] = fArr[0] * f4;
        fArr[1] = fArr[1] * f4;
        fArr[2] = fArr[2] * f4;
        fArr[3] = fArr[3] * f4;
        fArr[4] = fArr[4] * f5;
        fArr[5] = fArr[5] * f5;
        fArr[6] = fArr[6] * f5;
        fArr[7] = fArr[7] * f5;
        fArr[8] = fArr[8] * f6;
        fArr[9] = fArr[9] * f6;
        fArr[10] = fArr[10] * f6;
        fArr[11] = fArr[11] * f6;
    }

    public static final void g(float[] fArr, float[] fArr2) {
        float fK = AbstractC0514p.k(0, fArr, fArr2, 0);
        float fK2 = AbstractC0514p.k(0, fArr, fArr2, 1);
        float fK3 = AbstractC0514p.k(0, fArr, fArr2, 2);
        float fK4 = AbstractC0514p.k(0, fArr, fArr2, 3);
        float fK5 = AbstractC0514p.k(1, fArr, fArr2, 0);
        float fK6 = AbstractC0514p.k(1, fArr, fArr2, 1);
        float fK7 = AbstractC0514p.k(1, fArr, fArr2, 2);
        float fK8 = AbstractC0514p.k(1, fArr, fArr2, 3);
        float fK9 = AbstractC0514p.k(2, fArr, fArr2, 0);
        float fK10 = AbstractC0514p.k(2, fArr, fArr2, 1);
        float fK11 = AbstractC0514p.k(2, fArr, fArr2, 2);
        float fK12 = AbstractC0514p.k(2, fArr, fArr2, 3);
        float fK13 = AbstractC0514p.k(3, fArr, fArr2, 0);
        float fK14 = AbstractC0514p.k(3, fArr, fArr2, 1);
        float fK15 = AbstractC0514p.k(3, fArr, fArr2, 2);
        float fK16 = AbstractC0514p.k(3, fArr, fArr2, 3);
        fArr[0] = fK;
        fArr[1] = fK2;
        fArr[2] = fK3;
        fArr[3] = fK4;
        fArr[4] = fK5;
        fArr[5] = fK6;
        fArr[6] = fK7;
        fArr[7] = fK8;
        fArr[8] = fK9;
        fArr[9] = fK10;
        fArr[10] = fK11;
        fArr[11] = fK12;
        fArr[12] = fK13;
        fArr[13] = fK14;
        fArr[14] = fK15;
        fArr[15] = fK16;
    }

    public static final void h(float[] fArr, float f4, float f5, float f6) {
        float f7 = (fArr[8] * f6) + (fArr[4] * f5) + (fArr[0] * f4) + fArr[12];
        float f8 = (fArr[9] * f6) + (fArr[5] * f5) + (fArr[1] * f4) + fArr[13];
        float f9 = (fArr[10] * f6) + (fArr[6] * f5) + (fArr[2] * f4) + fArr[14];
        float f10 = (fArr[11] * f6) + (fArr[7] * f5) + (fArr[3] * f4) + fArr[15];
        fArr[12] = f7;
        fArr[13] = f8;
        fArr[14] = f9;
        fArr[15] = f10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof D) {
            return l.a(this.f7200a, ((D) obj).f7200a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7200a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |");
        float[] fArr = this.f7200a;
        sb.append(fArr[0]);
        sb.append(' ');
        sb.append(fArr[1]);
        sb.append(' ');
        sb.append(fArr[2]);
        sb.append(' ');
        sb.append(fArr[3]);
        sb.append("|\n            |");
        sb.append(fArr[4]);
        sb.append(' ');
        sb.append(fArr[5]);
        sb.append(' ');
        sb.append(fArr[6]);
        sb.append(' ');
        sb.append(fArr[7]);
        sb.append("|\n            |");
        sb.append(fArr[8]);
        sb.append(' ');
        sb.append(fArr[9]);
        sb.append(' ');
        sb.append(fArr[10]);
        sb.append(' ');
        sb.append(fArr[11]);
        sb.append("|\n            |");
        sb.append(fArr[12]);
        sb.append(' ');
        sb.append(fArr[13]);
        sb.append(' ');
        sb.append(fArr[14]);
        sb.append(' ');
        sb.append(fArr[15]);
        sb.append("|\n        ");
        return p.i0(sb.toString());
    }
}
