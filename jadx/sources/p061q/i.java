package p061q;

import C.Q;
import D2.a;
import D2.f;
import J.C0127p;
import J.C0133s0;
import T.t;
import V.n;
import p090y.r;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f10083a = new t();

    public static void b(i iVar, r rVar, boolean z3, a aVar) {
        n nVar = n.f3688a;
        iVar.getClass();
        iVar.f10083a.add(new R.a(262103052, true, new h(rVar, z3, nVar, (f) null, aVar)));
    }

    public final void a(b bVar, C0127p c0127p, int i4) {
        c0127p.X(1320309496);
        int i5 = (i4 & 6) == 0 ? (c0127p.g(bVar) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(this) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            t tVar = this.f10083a;
            int size = tVar.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((f) tVar.get(i6)).b(bVar, c0127p, Integer.valueOf(i5 & 14));
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new Q(i4, 7, this, bVar);
        }
    }
}
