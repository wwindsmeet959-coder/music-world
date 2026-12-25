package K;

import C.C0031o;
import I0.C0091h;
import J.A0;
import J.C0134t;
import J.H0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class r extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f2373c;

    static {
        int i4 = 1;
        f2373c = new r(0, i4, i4);
    }

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        ((ArrayList) c0134t.f2107c).add((A0) c0031o.e(0));
    }

    @Override // K.C
    public final String c(int i4) {
        return android.support.v4.media.session.b.I(i4, 0) ? "value" : super.c(i4);
    }
}
