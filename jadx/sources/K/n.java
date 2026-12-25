package K;

import C.C0031o;
import I0.C0091h;
import J.C0101c;
import J.C0134t;
import J.F0;
import J.H0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f2369c = new n(0, 2, 1);

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        F0 f4 = (F0) c0031o.e(1);
        C0101c c0101c = (C0101c) c0031o.e(0);
        h4.d();
        c0101c.getClass();
        h4.t(f4, f4.a(c0101c));
        h4.j();
    }

    @Override // K.C
    public final String c(int i4) {
        if (android.support.v4.media.session.b.I(i4, 0)) {
            return "anchor";
        }
        return android.support.v4.media.session.b.I(i4, 1) ? "from" : super.c(i4);
    }
}
