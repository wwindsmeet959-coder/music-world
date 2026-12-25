package D0;

import android.text.Layout;
import java.io.Serializable;
import p009c0.C0505g;
import p009c0.C0510l;

/* JADX INFO: loaded from: classes.dex */
public final class m extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f672e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Serializable f675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f676i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(long j4, float[] fArr, E2.u uVar, E2.t tVar) {
        super(1);
        this.f673f = j4;
        this.f674g = fArr;
        this.f675h = uVar;
        this.f676i = tVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) throws Throwable {
        E0.A a3;
        Layout layout;
        float fA;
        float fA2;
        float f4;
        switch (this.f672e) {
            case 0:
                q qVar = (q) obj;
                int i4 = qVar.f693b;
                long j4 = this.f673f;
                int iE = i4 > I.e(j4) ? qVar.f693b : I.e(j4);
                int iD = I.d(j4);
                int iD2 = qVar.f694c;
                if (iD2 >= iD) {
                    iD2 = I.d(j4);
                }
                long jP = p046m0.d.p(qVar.b(iE), qVar.b(iD2));
                E2.u uVar = (E2.u) this.f675h;
                int i5 = uVar.f879d;
                C0043b c0043b = qVar.f692a;
                int iE2 = I.e(jP);
                int iD3 = I.d(jP);
                E0.A a4 = c0043b.f639d;
                Layout layout2 = a4.f767f;
                int length = layout2.getText().length();
                if (iE2 < 0) {
                    throw new IllegalArgumentException("startOffset must be > 0");
                }
                if (iE2 >= length) {
                    throw new IllegalArgumentException("startOffset must be less than text length");
                }
                if (iD3 <= iE2) {
                    throw new IllegalArgumentException("endOffset must be greater than startOffset");
                }
                if (iD3 > length) {
                    throw new IllegalArgumentException("endOffset must be smaller or equal to text length");
                }
                int i6 = (iD3 - iE2) * 4;
                float[] fArr = (float[]) this.f674g;
                if (fArr.length - i5 < i6) {
                    throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout2.getLineForOffset(iE2);
                int lineForOffset2 = layout2.getLineForOffset(iD3 - 1);
                A0.k kVar = new A0.k(a4);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout2.getLineStart(lineForOffset);
                        int iF = a4.f(lineForOffset);
                        int iMax = Math.max(iE2, lineStart);
                        int iMin = Math.min(iD3, iF);
                        float fG = a4.g(lineForOffset);
                        float fE = a4.e(lineForOffset);
                        int i7 = i5;
                        int i8 = iE2;
                        int i9 = iD3;
                        boolean z3 = false;
                        boolean z4 = layout2.getParagraphDirection(lineForOffset) == 1;
                        int i10 = iMax;
                        int i11 = i7;
                        while (i10 < iMin) {
                            boolean zIsRtlCharAt = layout2.isRtlCharAt(i10);
                            if (!z4 || zIsRtlCharAt) {
                                a3 = a4;
                                if (z4 && zIsRtlCharAt) {
                                    z3 = false;
                                    float fA3 = kVar.a(i10, false, false, false);
                                    layout = layout2;
                                    fA = kVar.a(i10 + 1, true, true, false);
                                    fA2 = fA3;
                                } else {
                                    layout = layout2;
                                    z3 = false;
                                    if (z4 || !zIsRtlCharAt) {
                                        fA = kVar.a(i10, false, false, false);
                                        fA2 = kVar.a(i10 + 1, true, true, false);
                                    } else {
                                        fA2 = kVar.a(i10, false, false, true);
                                        fA = kVar.a(i10 + 1, true, true, true);
                                        z3 = false;
                                    }
                                }
                            } else {
                                a3 = a4;
                                fA = kVar.a(i10, z3, z3, true);
                                fA2 = kVar.a(i10 + 1, true, true, true);
                                layout = layout2;
                                z3 = false;
                            }
                            fArr[i11] = fA;
                            fArr[i11 + 1] = fG;
                            fArr[i11 + 2] = fA2;
                            fArr[i11 + 3] = fE;
                            i11 += 4;
                            i10++;
                            a4 = a3;
                            layout2 = layout;
                        }
                        E0.A a5 = a4;
                        Layout layout3 = layout2;
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            i5 = i11;
                            iE2 = i8;
                            iD3 = i9;
                            a4 = a5;
                            layout2 = layout3;
                        }
                    }
                }
                int iC = (I.c(jP) * 4) + uVar.f879d;
                int i12 = uVar.f879d;
                while (true) {
                    E2.t tVar = (E2.t) this.f676i;
                    if (i12 >= iC) {
                        uVar.f879d = iC;
                        tVar.f878d = c0043b.b() + tVar.f878d;
                        return p064q2.y.f10150a;
                    }
                    int i13 = i12 + 1;
                    float f5 = fArr[i13];
                    float f6 = tVar.f878d;
                    fArr[i13] = f5 + f6;
                    int i14 = i12 + 3;
                    fArr[i14] = fArr[i14] + f6;
                    i12 += 4;
                }
                break;
            default:
                p077u0.F f7 = (p077u0.F) obj;
                f7.c();
                p005b0.d dVar = (p005b0.d) this.f674g;
                E2.w wVar = (E2.w) this.f675h;
                long j5 = this.f673f;
                C0510l c0510l = (C0510l) this.f676i;
                p015e0.b bVar = f7.f11158d;
                A.G g4 = (A.G) bVar.f7680e.f1744e;
                float f8 = dVar.f7062a;
                float f9 = dVar.f7063b;
                g4.B(f8, f9);
                try {
                    f4 = f9;
                    try {
                        p015e0.d.q(f7, (C0505g) wVar.f881d, 0L, j5, 0L, 0.0f, c0510l, 0, 890);
                        ((A.G) bVar.f7680e.f1744e).B(-f8, -f4);
                        return p064q2.y.f10150a;
                    } catch (Throwable th) {
                        th = th;
                        ((A.G) bVar.f7680e.f1744e).B(-f8, -f4);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    f4 = f9;
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p005b0.d dVar, E2.w wVar, long j4, C0510l c0510l) {
        super(1);
        this.f674g = dVar;
        this.f675h = wVar;
        this.f673f = j4;
        this.f676i = c0510l;
    }
}
