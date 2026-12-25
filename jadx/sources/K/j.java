package K;

import C.C0031o;
import I0.C0091h;
import J.C0103d;
import J.C0134t;
import J.H0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f2361c;

    static {
        int i4 = 0;
        f2361c = new j(i4, i4, 3);
    }

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>", c0091h);
        while (true) {
            int i4 = h4.f1905v;
            if ((i4 < 0 && h4.f1904u > 0) || i4 == 0) {
                break;
            }
            h4.D();
            if (C0103d.p(h4.f1885b, h4.p(h4.f1905v))) {
                c0091h.B();
            }
            h4.i();
        }
        h4.i();
    }
}
