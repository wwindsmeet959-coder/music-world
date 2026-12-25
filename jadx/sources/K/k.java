package K;

import C.C0031o;
import I0.C0091h;
import J.C0101c;
import J.C0134t;
import J.H0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f2362c;

    static {
        int i4 = 1;
        f2362c = new k(0, i4, i4);
    }

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        C0101c c0101c = (C0101c) c0031o.e(0);
        c0101c.getClass();
        h4.k(h4.c(c0101c));
    }

    @Override // K.C
    public final String c(int i4) {
        return android.support.v4.media.session.b.I(i4, 0) ? "anchor" : super.c(i4);
    }
}
