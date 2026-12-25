package p012d0;

import p009c0.C0518u;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f7442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f7443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f7444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f7445d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(c cVar, c cVar2, c cVar3, float[] fArr) {
        this.f7442a = cVar;
        this.f7443b = cVar2;
        this.f7444c = cVar3;
        this.f7445d = fArr;
    }

    public long a(long j4) {
        float fI = C0518u.i(j4);
        float fH = C0518u.h(j4);
        float f4 = C0518u.f(j4);
        float fE = C0518u.e(j4);
        c cVar = this.f7443b;
        long jD = cVar.d(fI, fH, f4);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = cVar.e(fI, fH, f4);
        float[] fArr = this.f7445d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f5 = fIntBitsToFloat;
        float f6 = fIntBitsToFloat2;
        return this.f7444c.f(f5, f6, fE2, fE, this.f7442a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g(c cVar, c cVar2, int i4) {
        long j4 = cVar.f7416b;
        long j5 = b.f7410a;
        c cVarA = b.a(j4, j5) ? j.a(cVar) : cVar;
        c cVarA2 = b.a(cVar2.f7416b, j5) ? j.a(cVar2) : cVar2;
        float[] fArr = null;
        if (i4 == 3) {
            boolean zA = b.a(cVar.f7416b, j5);
            boolean zA2 = b.a(cVar2.f7416b, j5);
            if ((!zA || !zA2) && (zA || zA2)) {
                cVar = zA ? cVar : cVar2;
                float[] fArrA = j.f7451e;
                s sVar = ((q) cVar).f7466d;
                float[] fArrA2 = zA ? sVar.a() : fArrA;
                fArrA = zA2 ? sVar.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            }
        }
        this(cVar2, cVarA, cVarA2, fArr);
    }
}
