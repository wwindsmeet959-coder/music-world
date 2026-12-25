package K;

import C.C0031o;
import I0.C0091h;
import J.B0;
import J.C0103d;
import J.C0133s0;
import J.C0134t;
import J.H0;

/* JADX INFO: loaded from: classes.dex */
public final class x extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f2379c = new x(1, 0, 2);

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        int iD = c0031o.d(0);
        int iO = h4.o();
        int i4 = h4.f1905v;
        int iE = h4.E(h4.f1885b, h4.p(i4));
        int iF = h4.f(h4.f1885b, h4.p(i4 + 1));
        for (int iMax = Math.max(iE, iF - iD); iMax < iF; iMax++) {
            Object obj = h4.f1886c[h4.g(iMax)];
            if (obj instanceof B0) {
                c0134t.h(iO - iMax, -1, -1, ((B0) obj).f1831a);
            } else if (obj instanceof C0133s0) {
                ((C0133s0) obj).d();
            }
        }
        C0103d.T(iD > 0);
        int i5 = h4.f1905v;
        int iE2 = h4.E(h4.f1885b, h4.p(i5));
        int iF2 = h4.f(h4.f1885b, h4.p(i5 + 1)) - iD;
        C0103d.T(iF2 >= iE2);
        h4.C(iF2, iD, i5);
        int i6 = h4.f1892i;
        if (i6 >= iE2) {
            h4.f1892i = i6 - iD;
        }
    }

    @Override // K.C
    public final String b(int i4) {
        return p000a.a.g0(i4, 0) ? "count" : super.b(i4);
    }
}
