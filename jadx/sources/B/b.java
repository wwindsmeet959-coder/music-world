package B;

import D0.J;
import I0.InterfaceC0094k;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static b f160h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P0.k f161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P0.c f163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0094k f164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J f165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f166f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f167g = Float.NaN;

    public b(P0.k kVar, J j4, P0.c cVar, InterfaceC0094k interfaceC0094k) {
        this.f161a = kVar;
        this.f162b = j4;
        this.f163c = cVar;
        this.f164d = interfaceC0094k;
        this.f165e = p3.d.O(j4, kVar);
    }

    public final long a(int i4, long j4) {
        int i5;
        float f4 = this.f167g;
        float fB = this.f166f;
        if (Float.isNaN(f4) || Float.isNaN(fB)) {
            String str = c.f168a;
            long jE = p3.l.e(0, 0, 15);
            P0.c cVar = this.f163c;
            float fB2 = android.support.v4.media.session.b.g(str, this.f165e, jE, cVar, this.f164d, null, 1, 96).b();
            fB = android.support.v4.media.session.b.g(c.f169b, this.f165e, p3.l.e(0, 0, 15), cVar, this.f164d, null, 2, 96).b() - fB2;
            this.f167g = fB2;
            this.f166f = fB;
            f4 = fB2;
        }
        if (i4 != 1) {
            int iRound = Math.round((fB * (i4 - 1)) + f4);
            i5 = iRound >= 0 ? iRound : 0;
            int iG = P0.a.g(j4);
            if (i5 > iG) {
                i5 = iG;
            }
        } else {
            i5 = P0.a.i(j4);
        }
        return p3.l.d(P0.a.j(j4), P0.a.h(j4), i5, P0.a.g(j4));
    }
}
