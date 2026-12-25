package K;

import C.C0031o;
import I0.C0091h;
import J.C0134t;
import J.H0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f2358c = new g(0, 1, 1);

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>", c0091h);
        for (Object obj : (Object[]) c0031o.e(0)) {
            c0091h.h(obj);
        }
    }

    @Override // K.C
    public final String c(int i4) {
        return android.support.v4.media.session.b.I(i4, 0) ? "nodes" : super.c(i4);
    }
}
