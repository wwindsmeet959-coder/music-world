package p012d0;

import E2.l;
import java.util.Arrays;
import p009c0.AbstractC0514p;
import p009c0.C0518u;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f7439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f7440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f7441g;

    public f(q qVar, q qVar2, int i4) {
        float[] fArrH;
        super(qVar2, qVar, qVar2, null);
        this.f7439e = qVar;
        this.f7440f = qVar2;
        s sVar = qVar2.f7466d;
        s sVar2 = qVar.f7466d;
        boolean zD = j.d(sVar2, sVar);
        float[] fArrH2 = qVar.f7471i;
        float[] fArrG = qVar2.f7472j;
        if (zD) {
            fArrH = j.h(fArrG, fArrH2);
        } else {
            float[] fArrA = sVar2.a();
            s sVar3 = qVar2.f7466d;
            float[] fArrA2 = sVar3.a();
            s sVar4 = j.f7448b;
            boolean zD2 = j.d(sVar2, sVar4);
            float[] fArr = j.f7451e;
            float[] fArr2 = a.f7408b.f7409a;
            if (!zD2) {
                float[] fArrCopyOf = Arrays.copyOf(fArr, 3);
                l.d("copyOf(this, size)", fArrCopyOf);
                fArrH2 = j.h(j.c(fArr2, fArrA, fArrCopyOf), fArrH2);
            }
            if (!j.d(sVar3, sVar4)) {
                float[] fArrCopyOf2 = Arrays.copyOf(fArr, 3);
                l.d("copyOf(this, size)", fArrCopyOf2);
                fArrG = j.g(j.h(j.c(fArr2, fArrA2, fArrCopyOf2), qVar2.f7471i));
            }
            fArrH = j.h(fArrG, i4 == 3 ? j.i(new float[]{fArrA[0] / fArrA2[0], fArrA[1] / fArrA2[1], fArrA[2] / fArrA2[2]}, fArrH2) : fArrH2);
        }
        this.f7441g = fArrH;
    }

    @Override // p012d0.g
    public final long a(long j4) {
        float fI = C0518u.i(j4);
        float fH = C0518u.h(j4);
        float f4 = C0518u.f(j4);
        float fE = C0518u.e(j4);
        m mVar = this.f7439e.f7478p;
        float fB = (float) mVar.b(fI);
        float fB2 = (float) mVar.b(fH);
        float fB3 = (float) mVar.b(f4);
        float[] fArr = this.f7441g;
        float f5 = (fArr[6] * fB3) + (fArr[3] * fB2) + (fArr[0] * fB);
        float f6 = (fArr[7] * fB3) + (fArr[4] * fB2) + (fArr[1] * fB);
        float f7 = (fArr[8] * fB3) + (fArr[5] * fB2) + (fArr[2] * fB);
        q qVar = this.f7440f;
        float fB4 = (float) qVar.f7475m.b(f5);
        double d4 = f6;
        m mVar2 = qVar.f7475m;
        return AbstractC0514p.b(fB4, (float) mVar2.b(d4), (float) mVar2.b(f7), fE, qVar);
    }
}
