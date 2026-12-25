package F1;

import J.Y0;
import U1.n;
import V1.AbstractC0287q;
import V1.C0;
import V1.g4;
import e3.p;
import h3.r;
import h3.s;
import java.util.List;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1016d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [D0.p.g():F1.l, G1.c.invoke(java.lang.Object):java.lang.Object, android.support.v4.media.session.b.i(V1.j4, V1.S2, J.p, int):void, android.support.v4.media.session.b.q(V1.j4, V1.S2, J.p, int):void, m0.d.n(V1.j4, V1.S2, J.p, int):void, p3.l.l(V1.j4, V1.S2, J.p, int):void] */
    public /* synthetic */ e(int i4) {
        this.f1016d = i4;
    }

    @Override // D2.a
    public final Object a() {
        y yVar = y.f10150a;
        switch (this.f1016d) {
            case 0:
                return new s(new r());
            case 1:
                return null;
            case 2:
                return new n();
            case 3:
                List list = AbstractC0287q.f4856a;
                return yVar;
            case 4:
                Y0 y3 = C0.f3756a;
                return Boolean.FALSE;
            case 6:
                List list2 = g4.f4618a;
            case 5:
                return yVar;
            case 7:
                return W1.c.f5206a;
            case 8:
                throw new IllegalStateException("ArType not provided");
            case 9:
                W1.a aVar = W1.c.f5206a;
                return Boolean.FALSE;
            case 10:
                return e3.s.f7768b;
            case 11:
                return p.f7761b;
            case 12:
                return e3.n.f7759b;
            case 13:
                return e3.r.f7766b;
            default:
                return e3.e.f7717b;
        }
    }
}
