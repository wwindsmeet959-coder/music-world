package p073t0;

import J.C0134t;
import V.p;
import p013d1.r;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.D;
import p077u0.InterfaceC0814m;
import p077u0.n0;

/* JADX INFO: loaded from: classes.dex */
public interface d extends f, InterfaceC0814m {
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x006f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:67:0x007e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:69:0x002a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:71:0x002a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:74:0x0078 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [V.p] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [V.p] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [t0.d, u0.m] */
    @Override // p073t0.f
    default Object c(g gVar) {
        C0134t c0134t;
        p pVar = ((p) this).f3689d;
        boolean z3 = pVar.f3701p;
        if (!z3) {
            r.q("ModifierLocal accessed from an unattached node");
            throw null;
        }
        if (!z3) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        p pVar2 = pVar.f3693h;
        D dV = AbstractC0807f.v(this);
        while (dV != null) {
            if ((((p) dV.f11148y.f2110f).f3692g & 32) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f3691f & 32) != 0) {
                        ?? F3 = pVar2;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof d) {
                                d dVar2 = (d) F3;
                                if (dVar2.i().e(gVar)) {
                                    return dVar2.i().i(gVar);
                                }
                            } else if ((F3.f3691f & 32) != 0 && (F3 instanceof AbstractC0815n)) {
                                p pVar3 = ((AbstractC0815n) F3).f11357r;
                                int i4 = 0;
                                F3 = F3;
                                dVar = dVar;
                                while (pVar3 != null) {
                                    if ((pVar3.f3691f & 32) != 0) {
                                        i4++;
                                        dVar = dVar;
                                        if (i4 == 1) {
                                            F3 = pVar3;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new L.d(new p[16]);
                                            }
                                            if (F3 != 0) {
                                                dVar.c(F3);
                                                F3 = 0;
                                            }
                                            dVar.c(pVar3);
                                        }
                                    }
                                    pVar3 = pVar3.f3694i;
                                    F3 = F3;
                                    dVar = dVar;
                                }
                                if (i4 == 1) {
                                }
                            }
                            F3 = AbstractC0807f.f(dVar);
                        }
                    }
                    pVar2 = pVar2.f3693h;
                }
            }
            dV = dV.s();
            pVar2 = (dV == null || (c0134t = dV.f11148y) == null) ? null : (n0) c0134t.f2109e;
        }
        return gVar.f10948a.a();
    }

    default r i() {
        return b.f10941a;
    }
}
