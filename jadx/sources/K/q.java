package K;

import C.C0031o;
import I0.C0091h;
import J.C0134t;
import J.H0;

/* JADX INFO: loaded from: classes.dex */
public final class q extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f2372c = new q(3, 0, 2);

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        ((p077u0.D) c0091h.f1746g).I(c0031o.d(0), c0031o.d(1), c0031o.d(2));
    }

    @Override // K.C
    public final String b(int i4) {
        if (p000a.a.g0(i4, 0)) {
            return "from";
        }
        if (p000a.a.g0(i4, 1)) {
            return "to";
        }
        return p000a.a.g0(i4, 2) ? "count" : super.b(i4);
    }
}
