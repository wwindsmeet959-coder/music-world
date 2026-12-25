package p090y;

import C.Q;
import D0.C0046e;
import D0.C0048g;
import D2.f;
import E2.l;
import J.C0103d;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0124n0;
import V.a;
import V.n;
import V.q;
import java.util.List;
import p064q2.i;
import p067r2.t;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: y.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0925h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f12443a;

    static {
        t tVar = t.f10570d;
        f12443a = new i(tVar, tVar);
    }

    public static final void a(C0048g c0048g, List list, C0127p c0127p, int i4) {
        c0127p.X(-1794596951);
        int i5 = (i4 & 6) == 0 ? (c0127p.g(c0048g) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(list) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                C0046e c0046e = (C0046e) list.get(i6);
                f fVar = (f) c0046e.f651a;
                C0923g c0923g = C0923g.f12437b;
                n nVar = n.f3688a;
                int i7 = c0127p.f2059P;
                InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                q qVarD = a.d(c0127p, nVar);
                InterfaceC0812k.f11355c.getClass();
                C0810i c0810i = C0811j.f11347b;
                c0127p.Z();
                if (c0127p.f2058O) {
                    c0127p.m(c0810i);
                } else {
                    c0127p.i0();
                }
                C0103d.V(C0811j.f11351f, c0127p, c0923g);
                C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
                C0809h c0809h = C0811j.f11352g;
                if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i7))) {
                    p046m0.a.h(i7, c0127p, i7, c0809h);
                }
                C0103d.V(C0811j.f11349d, c0127p, qVarD);
                fVar.b(c0048g.subSequence(c0046e.f652b, c0046e.f653c).f655a, c0127p, 0);
                c0127p.q(true);
            }
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new Q(i4, 11, c0048g, list);
        }
    }
}
