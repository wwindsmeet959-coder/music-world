package p012d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f7447a = new s(0.31006f, 0.31616f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s f7448b = new s(0.34567f, 0.3585f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f7449c = new s(0.32168f, 0.33767f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f7450d = new s(0.31271f, 0.32902f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[] f7451e = {0.964212f, 1.0f, 0.825188f};

    public static c a(c cVar) {
        s sVar = f7448b;
        a aVar = a.f7408b;
        if (!b.a(cVar.f7416b, b.f7410a)) {
            return cVar;
        }
        q qVar = (q) cVar;
        s sVar2 = qVar.f7466d;
        if (d(sVar2, sVar)) {
            return cVar;
        }
        return new q(qVar.f7415a, qVar.f7470h, sVar, h(c(aVar.f7409a, sVar2.a(), sVar.a()), qVar.f7471i), qVar.f7473k, qVar.f7476n, qVar.f7467e, qVar.f7468f, qVar.f7469g, -1);
    }

    public static float b(float[] fArr) {
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[2];
        float f7 = fArr[3];
        float f8 = fArr[4];
        float f9 = fArr[5];
        float f10 = (((((f6 * f9) + ((f5 * f8) + (f4 * f7))) - (f7 * f8)) - (f5 * f6)) - (f4 * f9)) * 0.5f;
        return f10 < 0.0f ? -f10 : f10;
    }

    public static final float[] c(float[] fArr, float[] fArr2, float[] fArr3) {
        j(fArr, fArr2);
        j(fArr, fArr3);
        return h(g(fArr), i(new float[]{fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]}, fArr));
    }

    public static final boolean d(s sVar, s sVar2) {
        if (sVar == sVar2) {
            return true;
        }
        return Math.abs(sVar.f7487a - sVar2.f7487a) < 0.001f && Math.abs(sVar.f7488b - sVar2.f7488b) < 0.001f;
    }

    public static final g e(c cVar, c cVar2, int i4) {
        if (cVar == cVar2) {
            return new e(cVar, cVar, 1);
        }
        long j4 = b.f7410a;
        return (b.a(cVar.f7416b, j4) && b.a(cVar2.f7416b, j4)) ? new f((q) cVar, (q) cVar2, i4) : new g(cVar, cVar2, i4);
    }

    public static float f(float f4, float f5, float f6, float f7) {
        return (f4 * f7) - (f5 * f6);
    }

    public static final float[] g(float[] fArr) {
        float f4 = fArr[0];
        float f5 = fArr[3];
        float f6 = fArr[6];
        float f7 = fArr[1];
        float f8 = fArr[4];
        float f9 = fArr[7];
        float f10 = fArr[2];
        float f11 = fArr[5];
        float f12 = fArr[8];
        float f13 = (f8 * f12) - (f9 * f11);
        float f14 = (f9 * f10) - (f7 * f12);
        float f15 = (f7 * f11) - (f8 * f10);
        float f16 = (f6 * f15) + (f5 * f14) + (f4 * f13);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f13 / f16;
        fArr2[1] = f14 / f16;
        fArr2[2] = f15 / f16;
        fArr2[3] = ((f6 * f11) - (f5 * f12)) / f16;
        fArr2[4] = ((f12 * f4) - (f6 * f10)) / f16;
        fArr2[5] = ((f10 * f5) - (f11 * f4)) / f16;
        fArr2[6] = ((f5 * f9) - (f6 * f8)) / f16;
        fArr2[7] = ((f6 * f7) - (f9 * f4)) / f16;
        fArr2[8] = ((f4 * f8) - (f5 * f7)) / f16;
        return fArr2;
    }

    public static final float[] h(float[] fArr, float[] fArr2) {
        float f4 = fArr[0];
        float f5 = fArr2[0];
        float f6 = fArr[3];
        float f7 = fArr2[1];
        float f8 = fArr[6];
        float f9 = fArr2[2];
        float f10 = (f8 * f9) + (f6 * f7) + (f4 * f5);
        float f11 = fArr[1];
        float f12 = fArr[4];
        float f13 = fArr[7];
        float f14 = (f13 * f9) + (f12 * f7) + (f11 * f5);
        float f15 = fArr[2];
        float f16 = fArr[5];
        float f17 = fArr[8];
        float f18 = (f9 * f17) + (f7 * f16) + (f5 * f15);
        float f19 = fArr2[3];
        float f20 = fArr2[4];
        float f21 = fArr2[5];
        float f22 = (f8 * f21) + (f6 * f20) + (f4 * f19);
        float f23 = (f13 * f21) + (f12 * f20) + (f11 * f19);
        float f24 = (f21 * f17) + (f20 * f16) + (f19 * f15);
        float f25 = fArr2[6];
        float f26 = fArr2[7];
        float f27 = (f6 * f26) + (f4 * f25);
        float f28 = fArr2[8];
        return new float[]{f10, f14, f18, f22, f23, f24, (f8 * f28) + f27, (f13 * f28) + (f12 * f26) + (f11 * f25), (f17 * f28) + (f16 * f26) + (f15 * f25)};
    }

    public static final float[] i(float[] fArr, float[] fArr2) {
        float f4 = fArr[0];
        float f5 = fArr2[0] * f4;
        float f6 = fArr[1];
        float f7 = fArr2[1] * f6;
        float f8 = fArr[2];
        return new float[]{f5, f7, fArr2[2] * f8, fArr2[3] * f4, fArr2[4] * f6, fArr2[5] * f8, f4 * fArr2[6], f6 * fArr2[7], f8 * fArr2[8]};
    }

    public static final void j(float[] fArr, float[] fArr2) {
        float f4 = fArr2[0];
        float f5 = fArr2[1];
        float f6 = fArr2[2];
        fArr2[0] = (fArr[6] * f6) + (fArr[3] * f5) + (fArr[0] * f4);
        fArr2[1] = (fArr[7] * f6) + (fArr[4] * f5) + (fArr[1] * f4);
        fArr2[2] = (fArr[8] * f6) + (fArr[5] * f5) + (fArr[2] * f4);
    }
}
