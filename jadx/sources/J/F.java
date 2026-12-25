package J;

import androidx.media3.common.util.Log;
import java.io.Serializable;
import p069s0.InterfaceC0755d;
import p072t.AbstractC0778b;

/* JADX INFO: loaded from: classes.dex */
public final class F extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f1865i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(int i4, int i5, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f1861e = i5;
        this.f1863g = obj;
        this.f1864h = obj2;
        this.f1865i = obj3;
        this.f1862f = i4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f1861e) {
            case 0:
                if (obj == ((G) this.f1863g)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself");
                }
                if (obj instanceof T.y) {
                    int i4 = ((R.b) this.f1864h).f3018a - this.f1862f;
                    p041l.x xVar = (p041l.x) this.f1865i;
                    int iC = xVar.c(obj);
                    xVar.f(Math.min(i4, iC >= 0 ? xVar.f8808c[iC] : Log.LOG_LEVEL_OFF), obj);
                }
                return p064q2.y.f10150a;
            case 1:
                InterfaceC0755d interfaceC0755d = (InterfaceC0755d) obj;
                boolean zI = p001a0.d.I((p001a0.t) this.f1863g, (p001a0.t) this.f1864h, this.f1862f, (S.h) this.f1865i);
                Boolean boolValueOf = Boolean.valueOf(zI);
                if (zI || !interfaceC0755d.a()) {
                    return boolValueOf;
                }
                return null;
            case 2:
                InterfaceC0755d interfaceC0755d2 = (InterfaceC0755d) obj;
                boolean zH = p001a0.d.H(this.f1862f, (S.h) this.f1865i, (p001a0.t) this.f1863g, (p005b0.d) this.f1864h);
                Boolean boolValueOf2 = Boolean.valueOf(zH);
                if (zH || !interfaceC0755d2.a()) {
                    return boolValueOf2;
                }
                return null;
            case 3:
                p069s0.P p4 = (p069s0.P) obj;
                p069s0.Q[] qArr = (p069s0.Q[]) this.f1863g;
                int length = qArr.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length) {
                    p069s0.Q q4 = qArr[i5];
                    int i7 = i6 + 1;
                    E2.l.b(q4);
                    Object objJ = q4.j();
                    p072t.c0 c0Var = objJ instanceof p072t.c0 ? (p072t.c0) objJ : null;
                    p072t.e0 e0Var = (p072t.e0) this.f1864h;
                    e0Var.getClass();
                    AbstractC0778b abstractC0778b = c0Var != null ? c0Var.f10842c : null;
                    int i8 = this.f1862f;
                    p069s0.P.d(p4, q4, ((int[]) this.f1865i)[i6], abstractC0778b != null ? abstractC0778b.c(i8 - q4.f10625e, P0.k.f2771d) : e0Var.f10847b.a(0, i8 - q4.f10625e));
                    i5++;
                    i6 = i7;
                }
                return p064q2.y.f10150a;
            case 4:
                p069s0.P p5 = (p069s0.P) obj;
                p090y.S s3 = (p090y.S) this.f1864h;
                int i9 = s3.f12362b;
                p090y.D0 d4 = (p090y.D0) s3.f12364d.a();
                D0.G g4 = d4 != null ? d4.f12288a : null;
                p069s0.J j4 = (p069s0.J) this.f1863g;
                boolean z3 = j4.getLayoutDirection() == P0.k.f2772e;
                p069s0.Q q5 = (p069s0.Q) this.f1865i;
                p005b0.d dVarJ = p090y.X.j(j4, i9, s3.f12363c, g4, z3, q5.f10624d);
                p065r.T t4 = p065r.T.f10319e;
                int i10 = q5.f10624d;
                p090y.B0 b4 = s3.f12361a;
                b4.a(t4, dVarJ, this.f1862f, i10);
                p069s0.P.f(p5, q5, Math.round(-b4.f12261a.f()), 0);
                return p064q2.y.f10150a;
            default:
                p069s0.P p6 = (p069s0.P) obj;
                p090y.K0 k4 = (p090y.K0) this.f1864h;
                int i11 = k4.f12338b;
                p090y.D0 d5 = (p090y.D0) k4.f12340d.a();
                D0.G g5 = d5 != null ? d5.f12288a : null;
                p069s0.Q q6 = (p069s0.Q) this.f1865i;
                p005b0.d dVarJ2 = p090y.X.j((p069s0.J) this.f1863g, i11, k4.f12339c, g5, false, q6.f10624d);
                p065r.T t5 = p065r.T.f10318d;
                int i12 = q6.f10625e;
                p090y.B0 b5 = k4.f12337a;
                b5.a(t5, dVarJ2, this.f1862f, i12);
                p069s0.P.f(p6, q6, 0, Math.round(-b5.f12261a.f()));
                return p064q2.y.f10150a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(Object obj, Object obj2, int i4, Serializable serializable, int i5) {
        super(1);
        this.f1861e = i5;
        this.f1863g = obj;
        this.f1864h = obj2;
        this.f1862f = i4;
        this.f1865i = serializable;
    }
}
