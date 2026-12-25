package p065r;

import A.G;
import D2.c;
import E1.b;
import E2.m;
import E2.t;
import G2.a;
import I0.C0091h;
import p009c0.C0505g;
import p009c0.C0510l;
import p015e0.d;
import p053o.C0650k;
import p053o.C0653n;
import p064q2.y;
import p077u0.F;

/* JADX INFO: loaded from: classes.dex */
public final class X0 extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f10353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f10354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f10355h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X0(float f4, Object obj, Object obj2, int i4) {
        super(1);
        this.f10352e = i4;
        this.f10353f = f4;
        this.f10354g = obj;
        this.f10355h = obj2;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        long jI;
        switch (this.f10352e) {
            case 0:
                long jLongValue = ((Number) obj).longValue();
                Y0 y3 = (Y0) this.f10354g;
                if (y3.f10360b == Long.MIN_VALUE) {
                    y3.f10360b = jLongValue;
                }
                float f4 = y3.f10363e;
                C0653n c0653n = new C0653n(f4);
                float f5 = this.f10353f;
                C0653n c0653n2 = Y0.f10358f;
                if (f5 == 0.0f) {
                    jI = y3.f10359a.g(new C0653n(f4), c0653n2, y3.f10361c);
                } else {
                    jI = a.I((jLongValue - y3.f10360b) / f5);
                }
                long j4 = jI;
                float f6 = ((C0653n) y3.f10359a.f(j4, c0653n, c0653n2, y3.f10361c)).f9382a;
                y3.f10361c = (C0653n) y3.f10359a.e(j4, c0653n, c0653n2, y3.f10361c);
                y3.f10360b = jLongValue;
                float f7 = y3.f10363e - f6;
                y3.f10363e = f6;
                ((c) this.f10355h).invoke(Float.valueOf(f7));
                return y.f10150a;
            case 1:
                C0650k c0650k = (C0650k) obj;
                float f8 = this.f10353f;
                float fY = 0.0f;
                if (f8 > 0.0f) {
                    fY = b.z(((Number) c0650k.f9365e.getValue()).floatValue(), f8);
                } else if (f8 < 0.0f) {
                    fY = b.y(((Number) c0650k.f9365e.getValue()).floatValue(), f8);
                }
                t tVar = (t) this.f10354g;
                float f9 = fY - tVar.f878d;
                if (f9 != ((X) this.f10355h).a(f9) || fY != ((Number) c0650k.f9365e.getValue()).floatValue()) {
                    c0650k.a();
                }
                tVar.f878d += f9;
                return y.f10150a;
            default:
                F f10 = (F) obj;
                f10.c();
                float f11 = this.f10353f;
                C0505g c0505g = (C0505g) this.f10354g;
                C0510l c0510l = (C0510l) this.f10355h;
                C0091h c0091h = f10.f11158d.f7680e;
                long jO = c0091h.o();
                c0091h.j().n();
                try {
                    G g4 = (G) c0091h.f1744e;
                    g4.B(f11, 0.0f);
                    g4.w(45.0f, 0L);
                    d.x(f10, c0505g, c0510l);
                    return y.f10150a;
                } finally {
                    p046m0.a.j(c0091h, jO);
                }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X0(Y0 y3, float f4, c cVar) {
        super(1);
        this.f10352e = 0;
        this.f10354g = y3;
        this.f10353f = f4;
        this.f10355h = cVar;
    }
}
