package K;

import C.C0031o;
import I0.C0091h;
import J.C0134t;
import J.H0;

/* JADX INFO: loaded from: classes.dex */
public final class t extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f2375c = new t(2, 0, 2);

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        ((p077u0.D) c0091h.f1746g).M(c0031o.d(0), c0031o.d(1));
    }

    @Override // K.C
    public final String b(int i4) {
        if (p000a.a.g0(i4, 0)) {
            return "removeIndex";
        }
        return p000a.a.g0(i4, 1) ? "count" : super.b(i4);
    }
}
