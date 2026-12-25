package Q0;

import p041l.I;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f2891a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile I f2892b = new I(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object[] f2893c;

    static {
        Object[] objArr = new Object[0];
        f2893c = objArr;
        synchronized (objArr) {
            f2892b.c((int) 115.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f2892b.c((int) 130.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f2892b.c((int) 150.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f2892b.c((int) 180.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f2892b.c((int) 200.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((f2892b.f8724d[0] / 100.0f) - 0.01f <= 1.03f) {
            throw new IllegalStateException("You should only apply non-linear scaling to font scales > 1");
        }
    }

    public static a a(float f4) {
        float f5;
        a cVar;
        if (f4 < 1.03f) {
            return null;
        }
        int i4 = (int) (f4 * 100.0f);
        a aVar = (a) f2892b.b(i4);
        if (aVar != null) {
            return aVar;
        }
        I i5 = f2892b;
        int iA = p045m.a.a(i5.f8726f, i4, i5.f8724d);
        if (iA >= 0) {
            return (a) f2892b.f8725e[iA];
        }
        int i6 = -(iA + 1);
        int i7 = i6 - 1;
        if (i6 >= f2892b.f8726f) {
            c cVar2 = new c(new float[]{1.0f}, new float[]{f4});
            b(f4, cVar2);
            return cVar2;
        }
        float[] fArr = f2891a;
        if (i7 < 0) {
            cVar = new c(fArr, fArr);
            f5 = 1.0f;
        } else {
            f5 = f2892b.f8724d[i7] / 100.0f;
            cVar = (a) f2892b.f8725e[i7];
        }
        float f6 = f2892b.f8724d[i6] / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, f5 == f6 ? 0.0f : (f4 - f5) / (f6 - f5))) * 1.0f) + 0.0f;
        a aVar2 = (a) f2892b.f8725e[i6];
        float[] fArr2 = new float[9];
        for (int i8 = 0; i8 < 9; i8++) {
            float f7 = fArr[i8];
            float fB = cVar.b(f7);
            fArr2[i8] = ((aVar2.b(f7) - fB) * fMax) + fB;
        }
        c cVar3 = new c(fArr, fArr2);
        b(f4, cVar3);
        return cVar3;
    }

    public static void b(float f4, c cVar) {
        synchronized (f2893c) {
            I iA = f2892b.clone();
            iA.c((int) (f4 * 100.0f), cVar);
            f2892b = iA;
        }
    }
}
