package K;

import C.C0031o;
import I0.C0091h;
import J.B0;
import J.C0101c;
import J.C0103d;
import J.C0134t;
import J.H0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f2356c = new e(0, 2, 1);

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        C0101c c0101c = (C0101c) c0031o.e(0);
        Object objE = c0031o.e(1);
        if (objE instanceof B0) {
            ((ArrayList) c0134t.f2107c).add(((B0) objE).f1831a);
        }
        if (h4.f1897n != 0) {
            C0103d.y("Can only append a slot if not current inserting");
            throw null;
        }
        int i4 = h4.f1892i;
        int i5 = h4.f1893j;
        int iC = h4.c(c0101c);
        int iF = h4.f(h4.f1885b, h4.p(iC + 1));
        h4.f1892i = iF;
        h4.f1893j = iF;
        h4.s(1, iC);
        if (i4 >= iF) {
            i4++;
            i5++;
        }
        h4.f1886c[iF] = objE;
        h4.f1892i = i4;
        h4.f1893j = i5;
    }

    @Override // K.C
    public final String c(int i4) {
        if (android.support.v4.media.session.b.I(i4, 0)) {
            return "anchor";
        }
        return android.support.v4.media.session.b.I(i4, 1) ? "value" : super.c(i4);
    }
}
