package p061q;

import C.X;
import D0.C0048g;
import D0.I;
import D2.a;
import D2.f;
import E2.m;
import J.C0127p;
import J0.w;
import N2.o;
import V.q;
import p046m0.d;
import p064q2.y;
import p090y.C0914b0;
import p090y.J0;
import p090y.P;
import p090y.r;

/* JADX INFO: loaded from: classes.dex */
public final class h extends m implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10077e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f10078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f10079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f10080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f10081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f10082j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: D2.a */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h(r rVar, boolean z3, q qVar, f fVar, a aVar) {
        super(3);
        this.f10079g = rVar;
        this.f10078f = z3;
        this.f10080h = qVar;
        this.f10081i = fVar;
        this.f10082j = (m) aVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Type inference failed for: r5v3, types: [D2.a, E2.m] */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.f10082j;
        Object obj5 = this.f10081i;
        Object obj6 = this.f10080h;
        boolean z3 = false;
        Object obj7 = this.f10079g;
        switch (this.f10077e) {
            case 0:
                b bVar = (b) obj;
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= c0127p.g(bVar) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    String str = (String) ((r) obj7).invoke(c0127p, 0);
                    if (o.G0(str)) {
                        throw new IllegalStateException("Label must not be blank");
                    }
                    o.b(str, this.f10078f, bVar, (q) obj6, (f) obj5, (m) obj4, c0127p, (iIntValue << 6) & 896);
                }
                return y.f10150a;
            default:
                int iIntValue2 = ((Number) obj).intValue();
                int iIntValue3 = ((Number) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                J0 j4 = (J0) obj7;
                if (!zBooleanValue) {
                    j4.b(iIntValue2);
                }
                if (!zBooleanValue) {
                    j4.b(iIntValue3);
                }
                if (this.f10078f) {
                    w wVar = (w) obj6;
                    int i4 = I.f626c;
                    long j5 = wVar.f2272b;
                    if (iIntValue2 != ((int) (j5 >> 32)) || iIntValue3 != ((int) (j5 & 4294967295L))) {
                        int iMin = Math.min(iIntValue2, iIntValue3);
                        X x3 = (X) obj5;
                        P p4 = P.f12354d;
                        if (iMin >= 0) {
                            int iMax = Math.max(iIntValue2, iIntValue3);
                            C0048g c0048g = wVar.f2271a;
                            if (iMax <= c0048g.f655a.length()) {
                                if (zBooleanValue || iIntValue2 == iIntValue3) {
                                    x3.p(false);
                                    x3.n(p4);
                                } else {
                                    x3.f(true);
                                }
                                ((C0914b0) obj4).f12413t.invoke(new w(c0048g, d.p(iIntValue2, iIntValue3), (I) null));
                                z3 = true;
                            } else {
                                x3.p(false);
                                x3.n(p4);
                            }
                        } else {
                            x3.p(false);
                            x3.n(p4);
                        }
                    }
                }
                return Boolean.valueOf(z3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(J0 j4, boolean z3, w wVar, X x3, C0914b0 c0914b0) {
        super(3);
        this.f10079g = j4;
        this.f10078f = z3;
        this.f10080h = wVar;
        this.f10081i = x3;
        this.f10082j = c0914b0;
    }
}
