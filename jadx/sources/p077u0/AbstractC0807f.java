package p077u0;

import B1.c;
import E2.l;
import J.AbstractC0128p0;
import J.C0103d;
import J.C0134t;
import L.d;
import V.a;
import V.p;
import android.view.View;
import androidx.media3.session.MediaUtils;
import java.util.ArrayList;
import p013d1.r;
import p053o.AbstractC0649j;
import p054o0.m;
import p069s0.C0765n;
import p069s0.InterfaceC0766o;
import p081v0.C0897t;

/* JADX INFO: renamed from: u0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0807f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0805d f11326a = new C0805d(0);

    public static final long a(float f4, boolean z3) {
        return ((z3 ? 1L : 0L) & 4294967295L) | (((long) Float.floatToIntBits(f4)) << 32);
    }

    public static final void b(d dVar, p pVar) {
        d dVarV = v(pVar).v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            int i5 = i4 - 1;
            Object[] objArr = dVarV.f2476d;
            do {
                dVar.c((p) ((D) objArr[i5]).f11148y.f2110f);
                i5--;
            } while (i5 >= 0);
        }
    }

    public static final int c(N n4, C0765n c0765n) {
        N nA0 = n4.A0();
        if (nA0 == null) {
            r.r("Child of " + n4 + " cannot be null when calculating alignment line");
            throw null;
        }
        if (n4.E0().l().containsKey(c0765n)) {
            Integer num = (Integer) n4.E0().l().get(c0765n);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int iZ0 = nA0.z0(c0765n);
        if (iZ0 == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        nA0.f11234j = true;
        n4.f11235k = true;
        n4.I0();
        nA0.f11234j = false;
        n4.f11235k = false;
        return iZ0 + ((int) (c0765n instanceof C0765n ? nA0.G0() & 4294967295L : nA0.G0() >> 32));
    }

    public static final boolean d(C0804c c0804c) {
        n0 n0Var = (n0) v(c0804c).f11148y.f2109e;
        l.c("null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode", n0Var);
        return n0Var.f11358q;
    }

    public static final p e(InterfaceC0814m interfaceC0814m, int i4) {
        p pVar = ((p) interfaceC0814m).f3689d.f3694i;
        if (pVar == null || (pVar.f3692g & i4) == 0) {
            return null;
        }
        while (pVar != null) {
            int i5 = pVar.f3691f;
            if ((i5 & 2) != 0) {
                return null;
            }
            if ((i5 & i4) != 0) {
                return pVar;
            }
            pVar = pVar.f3694i;
        }
        return null;
    }

    public static final p f(d dVar) {
        if (dVar == null || dVar.l()) {
            return null;
        }
        return (p) dVar.o(dVar.f2478f - 1);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x0016 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x0016 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: V.p */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: V.p */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: V.p */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: V.p */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: V.p */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: V.p */
    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC0823w g(p pVar) {
        if ((pVar.f3691f & 2) != 0) {
            if (pVar instanceof InterfaceC0823w) {
                return (InterfaceC0823w) pVar;
            }
            if (pVar instanceof AbstractC0815n) {
                p pVar2 = ((AbstractC0815n) pVar).f11357r;
                while (pVar2 != 0) {
                    if (pVar2 instanceof InterfaceC0823w) {
                        return (InterfaceC0823w) pVar2;
                    }
                    pVar2 = (!(pVar2 instanceof AbstractC0815n) || (pVar2.f3691f & 2) == 0) ? pVar2.f3694i : ((AbstractC0815n) pVar2).f11357r;
                }
            }
        }
        return null;
    }

    public static final int h(long j4, long j5) {
        boolean z3 = ((int) (j4 & 4294967295L)) != 0;
        if (z3 != (((int) (4294967295L & j5)) != 0)) {
            return z3 ? -1 : 1;
        }
        return (int) Math.signum(Float.intBitsToFloat((int) (j4 >> 32)) - Float.intBitsToFloat((int) (j5 >> 32)));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: u0.l */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object i(InterfaceC0813l interfaceC0813l, AbstractC0128p0 abstractC0128p0) {
        if (!((p) interfaceC0813l).f3689d.f3701p) {
            r.r("Cannot read CompositionLocal because the Modifier node is not currently attached.");
            throw null;
        }
        R.d dVar = (R.d) v(interfaceC0813l).f11146w;
        dVar.getClass();
        return C0103d.P(dVar, abstractC0128p0);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x0063 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:63:0x0072 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:65:0x0028 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:67:0x0028 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x006c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [V.p] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [V.p] */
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
    public static final p0 j(InterfaceC0814m interfaceC0814m, Object obj) {
        C0134t c0134t;
        p pVar = ((p) interfaceC0814m).f3689d;
        if (!pVar.f3701p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        p pVar2 = pVar.f3693h;
        D dV = v(interfaceC0814m);
        while (dV != null) {
            if ((((p) dV.f11148y.f2110f).f3692g & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                        ?? F3 = pVar2;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof p0) {
                                p0 p0Var = (p0) F3;
                                if (obj.equals(p0Var.l())) {
                                    return p0Var;
                                }
                            } else if ((F3.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 && (F3 instanceof AbstractC0815n)) {
                                p pVar3 = ((AbstractC0815n) F3).f11357r;
                                int i4 = 0;
                                F3 = F3;
                                dVar = dVar;
                                while (pVar3 != null) {
                                    if ((pVar3.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                                        i4++;
                                        dVar = dVar;
                                        if (i4 == 1) {
                                            F3 = pVar3;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new d(new p[16]);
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
                            F3 = f(dVar);
                        }
                    }
                    pVar2 = pVar2.f3693h;
                }
            }
            dV = dV.s();
            pVar2 = (dV == null || (c0134t = dV.f11148y) == null) ? null : (n0) c0134t.f2109e;
        }
        return null;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:35:0x006d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:65:0x007c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:67:0x0028 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:69:0x0028 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:0x0076 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, u0.m, u0.p0] */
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
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final p0 k(p0 p0Var) {
        C0134t c0134t;
        p pVar = ((p) p0Var).f3689d;
        if (!pVar.f3701p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        p pVar2 = pVar.f3693h;
        D dV = v(p0Var);
        while (dV != null) {
            if ((((p) dV.f11148y.f2110f).f3692g & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                        ?? F3 = pVar2;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof p0) {
                                p0 p0Var2 = (p0) F3;
                                if (l.a(p0Var.l(), p0Var2.l()) && a.a(p0Var, p0Var2)) {
                                    return p0Var2;
                                }
                            } else if ((F3.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 && (F3 instanceof AbstractC0815n)) {
                                p pVar3 = ((AbstractC0815n) F3).f11357r;
                                int i4 = 0;
                                F3 = F3;
                                dVar = dVar;
                                while (pVar3 != null) {
                                    if ((pVar3.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                                        i4++;
                                        dVar = dVar;
                                        if (i4 == 1) {
                                            F3 = pVar3;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new d(new p[16]);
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
                            F3 = f(dVar);
                        }
                    }
                    pVar2 = pVar2.f3693h;
                }
            }
            dV = dV.s();
            pVar2 = (dV == null || (c0134t = dV.f11148y) == null) ? null : (n0) c0134t.f2109e;
        }
        return null;
    }

    public static final ArrayList l(InterfaceC0766o interfaceC0766o) {
        l.c("null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode", interfaceC0766o);
        D dD0 = ((N) interfaceC0766o).D0();
        boolean zQ = q(dD0);
        L.a aVar = (L.a) dD0.p();
        d dVar = aVar.f2470d;
        ArrayList arrayList = new ArrayList(dVar.f2478f);
        int i4 = dVar.f2478f;
        for (int i5 = 0; i5 < i4; i5++) {
            D d4 = (D) aVar.get(i5);
            arrayList.add(zQ ? d4.l() : d4.m());
        }
        return arrayList;
    }

    public static final int m(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: u0.o */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void n(InterfaceC0816o interfaceC0816o) {
        if (((p) interfaceC0816o).f3689d.f3701p) {
            t(interfaceC0816o, 1).b1();
        }
    }

    public static final void o(InterfaceC0823w interfaceC0823w) {
        v(interfaceC0823w).A();
    }

    public static final void p(m0 m0Var) {
        v(m0Var).B();
    }

    public static final boolean q(D d4) {
        int iB = AbstractC0649j.b(d4.f11149z.f11208c);
        if (iB != 0) {
            if (iB == 1) {
                return true;
            }
            if (iB != 2) {
                if (iB == 3) {
                    return true;
                }
                if (iB != 4) {
                    throw new c();
                }
                D dS = d4.s();
                if (dS != null) {
                    return q(dS);
                }
                throw new IllegalArgumentException("no parent for idle node");
            }
        }
        return false;
    }

    public static final boolean r(D d4) {
        if (d4.f11129f != null) {
            D dS = d4.s();
            if ((dS != null ? dS.f11129f : null) == null || d4.f11149z.f11207b) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: V.p */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void s(p pVar, D2.a aVar) {
        c0 c0Var = pVar.f3695j;
        if (c0Var == null) {
            c0Var = new c0((b0) pVar);
            pVar.f3695j = c0Var;
        }
        ((C0897t) w(pVar)).getSnapshotObserver().a(c0Var, C0806e.f11316j, aVar);
    }

    public static final Z t(InterfaceC0814m interfaceC0814m, int i4) {
        Z z3 = ((p) interfaceC0814m).f3689d.f3696k;
        l.b(z3);
        if (z3.V0() != interfaceC0814m || !a0.h(i4)) {
            return z3;
        }
        Z z4 = z3.f11291p;
        l.b(z4);
        return z4;
    }

    public static final Z u(InterfaceC0814m interfaceC0814m) {
        if (!((p) interfaceC0814m).f3689d.f3701p) {
            r.r("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
            throw null;
        }
        Z zT = t(interfaceC0814m, 2);
        if (zT.V0().f3701p) {
            return zT;
        }
        r.r("LayoutCoordinates is not attached.");
        throw null;
    }

    public static final D v(InterfaceC0814m interfaceC0814m) {
        Z z3 = ((p) interfaceC0814m).f3689d.f3696k;
        if (z3 != null) {
            return z3.f11290o;
        }
        r.s("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw null;
    }

    public static final f0 w(InterfaceC0814m interfaceC0814m) {
        C0897t c0897t = v(interfaceC0814m).f11135l;
        if (c0897t != null) {
            return c0897t;
        }
        r.s("This node does not have an owner.");
        throw null;
    }

    public static final View x(InterfaceC0814m interfaceC0814m) {
        if (((p) interfaceC0814m).f3689d.f3701p) {
            return (View) G.a(v(interfaceC0814m));
        }
        r.r("Cannot get View because the Modifier node is not currently attached.");
        throw null;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x004a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:41:0x007f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:73:0x0025 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:75:0x0025 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:78:0x0088 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [D2.c] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [V.p] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [V.p] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void y(m mVar, D2.c cVar) {
        C0134t c0134t;
        p pVar = mVar.f3689d;
        if (!pVar.f3701p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        p pVar2 = pVar.f3693h;
        D dV = v(mVar);
        while (dV != null) {
            if ((((p) dV.f11148y.f2110f).f3692g & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                        ?? F3 = pVar2;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            boolean zBooleanValue = true;
                            if (F3 instanceof p0) {
                                p0 p0Var = (p0) F3;
                                if ("androidx.compose.ui.input.pointer.PointerHoverIcon".equals(p0Var.l()) && a.a(mVar, p0Var)) {
                                    zBooleanValue = ((Boolean) cVar.invoke(p0Var)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((F3.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) && (F3 instanceof AbstractC0815n)) {
                                    p pVar3 = ((AbstractC0815n) F3).f11357r;
                                    int i4 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar3 != null) {
                                        if ((pVar3.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                                            i4++;
                                            dVar = dVar;
                                            if (i4 == 1) {
                                                F3 = pVar3;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new d(new p[16]);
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
                            }
                            F3 = f(dVar);
                        }
                    }
                    pVar2 = pVar2.f3693h;
                }
            }
            dV = dV.s();
            pVar2 = (dV == null || (c0134t = dV.f11148y) == null) ? null : (n0) c0134t.f2109e;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x0093 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:67:0x00a2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:71:0x003f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:73:0x003f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:0x009c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, u0.p0] */
    /* JADX WARN: Type inference failed for: r13v0, types: [D2.c] */
    /* JADX WARN: Type inference failed for: r7v10, types: [V.p] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [V.p] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void z(p0 p0Var, D2.c cVar) {
        p pVar = ((p) p0Var).f3689d;
        if (!pVar.f3701p) {
            r.r("visitSubtreeIf called on an unattached node");
            throw null;
        }
        d dVar = new d(new p[16]);
        p pVar2 = pVar.f3694i;
        if (pVar2 == null) {
            b(dVar, pVar);
        } else {
            dVar.c(pVar2);
        }
        while (dVar.m()) {
            p pVar3 = (p) dVar.o(dVar.f2478f - 1);
            if ((pVar3.f3692g & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                p pVar4 = pVar3;
                while (true) {
                    if (pVar4 != null) {
                        if ((pVar4.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                            ?? dVar2 = 0;
                            ?? F3 = pVar4;
                            while (F3 != 0) {
                                if (F3 instanceof p0) {
                                    p0 p0Var2 = (p0) F3;
                                    o0 o0Var = (l.a(p0Var.l(), p0Var2.l()) && a.a(p0Var, p0Var2)) ? (o0) cVar.invoke(p0Var2) : o0.f11359d;
                                    if (o0Var != o0.f11361f) {
                                        if (o0Var == o0.f11360e) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((F3.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0 && (F3 instanceof AbstractC0815n)) {
                                    p pVar5 = ((AbstractC0815n) F3).f11357r;
                                    int i4 = 0;
                                    F3 = F3;
                                    dVar2 = dVar2;
                                    while (pVar5 != null) {
                                        if ((pVar5.f3691f & MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES) != 0) {
                                            i4++;
                                            dVar2 = dVar2;
                                            if (i4 == 1) {
                                                F3 = pVar5;
                                            } else {
                                                if (dVar2 == 0) {
                                                    dVar2 = new d(new p[16]);
                                                }
                                                if (F3 != 0) {
                                                    dVar2.c(F3);
                                                    F3 = 0;
                                                }
                                                dVar2.c(pVar5);
                                            }
                                        }
                                        pVar5 = pVar5.f3694i;
                                        F3 = F3;
                                        dVar2 = dVar2;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                F3 = f(dVar2);
                            }
                        }
                        pVar4 = pVar4.f3694i;
                    }
                }
            }
            b(dVar, pVar3);
        }
    }
}
