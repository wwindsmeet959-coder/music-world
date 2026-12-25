package K;

import C.C0031o;
import I0.C0091h;
import J.C0134t;
import J.H0;

/* JADX INFO: loaded from: classes.dex */
public final class z extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f2381c = new z(0, 2, 1);

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        ((D2.e) c0031o.e(1)).invoke(c0091h.k(), c0031o.e(0));
    }

    @Override // K.C
    public final String c(int i4) {
        if (android.support.v4.media.session.b.I(i4, 0)) {
            return "value";
        }
        return android.support.v4.media.session.b.I(i4, 1) ? "block" : super.c(i4);
    }
}
