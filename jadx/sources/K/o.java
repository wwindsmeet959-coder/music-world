package K;

import C.C0031o;
import I0.C0091h;
import J.C0101c;
import J.C0103d;
import J.C0134t;
import J.F0;
import J.H0;

/* JADX INFO: loaded from: classes.dex */
public final class o extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f2370c = new o(0, 3, 1);

    @Override // K.C
    public final void a(C0031o c0031o, C0091h c0091h, H0 h4, C0134t c0134t) {
        F0 f4 = (F0) c0031o.e(1);
        C0101c c0101c = (C0101c) c0031o.e(0);
        C0155c c0155c = (C0155c) c0031o.e(2);
        H0 h0I = f4.i();
        try {
            if (!c0155c.f2354q.f0()) {
                C0103d.y("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            c0155c.f2353p.e0(c0091h, h0I, c0134t);
            h0I.e(true);
            h4.d();
            c0101c.getClass();
            h4.t(f4, f4.a(c0101c));
            h4.j();
        } catch (Throwable th) {
            h0I.e(false);
            throw th;
        }
    }

    @Override // K.C
    public final String c(int i4) {
        if (android.support.v4.media.session.b.I(i4, 0)) {
            return "anchor";
        }
        if (android.support.v4.media.session.b.I(i4, 1)) {
            return "from";
        }
        return android.support.v4.media.session.b.I(i4, 2) ? "fixups" : super.c(i4);
    }
}
