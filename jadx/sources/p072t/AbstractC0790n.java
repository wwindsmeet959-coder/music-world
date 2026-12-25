package p072t;

import E2.l;
import J.C0103d;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0124n0;
import P0.k;
import V.a;
import V.b;
import V.d;
import V.i;
import V.q;
import java.util.HashMap;
import p069s0.G;
import p069s0.H;
import p069s0.P;
import p069s0.Q;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: t.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0790n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f10904a = c(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f10905b = c(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0789m f10906c = C0789m.f10880b;

    public static final void a(q qVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-211209833);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(qVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            int i6 = c0127p.f2059P;
            q qVarD = a.d(c0127p, qVar);
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, f10906c);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h);
            }
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new S0.q(qVar, i4, 2);
        }
    }

    public static final void b(P p4, Q q4, G g4, k kVar, int i4, int i5, d dVar) {
        i iVar;
        Object objJ = g4.j();
        C0787k c0787k = objJ instanceof C0787k ? (C0787k) objJ : null;
        P.e(p4, q4, ((c0787k == null || (iVar = c0787k.f10871q) == null) ? dVar : iVar).a(p3.d.f(q4.f10624d, q4.f10625e), p3.d.f(i4, i5), kVar));
    }

    public static final HashMap c(boolean z3) {
        HashMap map = new HashMap(9);
        d(map, z3, b.f3661d);
        d(map, z3, b.f3662e);
        d(map, z3, b.f3663f);
        d(map, z3, b.f3664g);
        d(map, z3, b.f3665h);
        d(map, z3, b.f3666i);
        d(map, z3, b.f3667j);
        d(map, z3, b.f3668k);
        d(map, z3, b.f3669l);
        return map;
    }

    public static final void d(HashMap map, boolean z3, i iVar) {
        map.put(iVar, new C0793q(iVar, z3));
    }

    public static final H e(d dVar, boolean z3) {
        H h4 = (H) (z3 ? f10904a : f10905b).get(dVar);
        return h4 == null ? new C0793q(dVar, z3) : h4;
    }
}
