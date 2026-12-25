package K;

import C.C0031o;
import I0.C0091h;
import J.C0103d;
import J.C0134t;
import J.H0;

/* JADX INFO: loaded from: classes.dex */
public final class u extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f2376c;

    static {
        int i4 = 0;
        f2376c = new u(i4, i4, 3);
    }

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        if (h4.f1897n != 0) {
            C0103d.y("Cannot reset when inserting");
            throw null;
        }
        h4.z();
        h4.f1903t = 0;
        h4.f1904u = h4.m() - h4.f1891h;
        h4.f1892i = 0;
        h4.f1893j = 0;
        h4.f1898o = 0;
    }
}
