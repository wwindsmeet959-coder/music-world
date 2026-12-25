package K;

import C.C0031o;
import I0.C0091h;
import J.C0134t;
import J.H0;

/* JADX INFO: loaded from: classes.dex */
public final class A extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A f2328c = new A(1, 0, 2);

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        int iD = c0031o.d(0);
        for (int i4 = 0; i4 < iD; i4++) {
            c0091h.B();
        }
    }

    @Override // K.C
    public final String b(int i4) {
        return p000a.a.g0(i4, 0) ? "count" : super.b(i4);
    }
}
