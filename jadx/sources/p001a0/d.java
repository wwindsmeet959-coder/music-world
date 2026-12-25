package p001a0;

import B1.c;
import C.S;
import E2.l;
import J.C0110g0;
import J.C0134t;
import J.F;
import V.p;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.focus.b;
import androidx.media3.extractor.ts.TsExtractor;
import java.util.Arrays;
import p053o.AbstractC0649j;
import p054o0.h;
import p069s0.AbstractC0757f;
import p069s0.W;
import p073t0.g;
import p076u.f;
import p076u.w;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.D;
import p077u0.Z;
import p077u0.n0;
import p080v.C0852m;
import p080v.C0854o;
import p080v.C0855p;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f5555a = new int[2];

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x006a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:67:0x0079 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:69:0x0030 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:71:0x0030 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:74:0x0073 */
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
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [L.d] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static final void A(t tVar) {
        C0134t c0134t;
        p pVar = tVar.f3689d;
        if (!pVar.f3701p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        D dV = AbstractC0807f.v(tVar);
        p pVar2 = pVar;
        while (dV != null) {
            if ((((p) dV.f11148y.f2110f).f3692g & 5120) != 0) {
                while (pVar2 != null) {
                    int i4 = pVar2.f3691f;
                    if ((i4 & 5120) != 0) {
                        if (pVar2 != pVar && (i4 & 1024) != 0) {
                            return;
                        }
                        if ((i4 & 4096) != 0) {
                            ?? F3 = pVar2;
                            ?? dVar = 0;
                            while (F3 != 0) {
                                if (F3 instanceof c) {
                                    c cVar = (c) F3;
                                    cVar.Y(o(cVar));
                                } else if ((F3.f3691f & 4096) != 0 && (F3 instanceof AbstractC0815n)) {
                                    p pVar3 = ((AbstractC0815n) F3).f11357r;
                                    int i5 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar3 != null) {
                                        if ((pVar3.f3691f & 4096) != 0) {
                                            i5++;
                                            dVar = dVar;
                                            if (i5 == 1) {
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
                                    if (i5 == 1) {
                                    }
                                }
                                F3 = AbstractC0807f.f(dVar);
                            }
                        }
                    }
                    pVar2 = pVar2.f3693h;
                }
            }
            dV = dV.s();
            pVar2 = (dV == null || (c0134t = dV.f11148y) == null) ? null : (n0) c0134t.f2109e;
        }
    }

    public static final boolean B(t tVar) {
        Boolean boolC = C(tVar, 7);
        if (boolC != null) {
            return boolC.booleanValue();
        }
        return false;
    }

    public static final Boolean C(t tVar, int i4) {
        Boolean boolValueOf;
        S sF = F(tVar);
        u uVar = new u(tVar, 1);
        try {
            if (sF.f403b) {
                S.a(sF);
            }
            sF.f403b = true;
            ((L.d) sF.f405d).c(uVar);
            int iB = AbstractC0649j.b(w(tVar, i4));
            if (iB == 0) {
                boolValueOf = Boolean.valueOf(x(tVar));
            } else if (iB == 1) {
                boolValueOf = null;
            } else if (iB == 2) {
                boolValueOf = Boolean.TRUE;
            } else {
                if (iB != 3) {
                    throw new c();
                }
                boolValueOf = null;
            }
            S.b(sF);
            return boolValueOf;
        } catch (Throwable th) {
            S.b(sF);
            throw th;
        }
    }

    public static final boolean D(t tVar, t tVar2) {
        p pVarF;
        p pVarF2;
        C0134t c0134t;
        C0134t c0134t2;
        p pVar = tVar2.f3689d;
        if (!pVar.f3701p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        p pVar2 = pVar.f3693h;
        D dV = AbstractC0807f.v(tVar2);
        loop0: while (true) {
            if (dV == null) {
                pVarF = null;
                break;
            }
            if ((((p) dV.f11148y.f2110f).f3692g & 1024) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f3691f & 1024) != 0) {
                        pVarF = pVar2;
                        L.d dVar = null;
                        while (pVarF != null) {
                            if (pVarF instanceof t) {
                                break loop0;
                            }
                            if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                int i4 = 0;
                                for (p pVar3 = ((AbstractC0815n) pVarF).f11357r; pVar3 != null; pVar3 = pVar3.f3694i) {
                                    if ((pVar3.f3691f & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            pVarF = pVar3;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new L.d(new p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar.c(pVarF);
                                                pVarF = null;
                                            }
                                            dVar.c(pVar3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            pVarF = AbstractC0807f.f(dVar);
                        }
                    }
                    pVar2 = pVar2.f3693h;
                }
            }
            dV = dV.s();
            pVar2 = (dV == null || (c0134t2 = dV.f11148y) == null) ? null : (n0) c0134t2.f2109e;
        }
        if (!l.a(pVarF, tVar)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int iOrdinal = tVar.J0().ordinal();
        s sVar = s.f5591e;
        if (iOrdinal == 0) {
            p(tVar2);
            tVar.N0(sVar);
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return false;
            }
            if (iOrdinal != 3) {
                throw new c();
            }
            p pVar4 = tVar.f3689d;
            if (!pVar4.f3701p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            p pVar5 = pVar4.f3693h;
            D dV2 = AbstractC0807f.v(tVar);
            loop4: while (true) {
                if (dV2 == null) {
                    pVarF2 = null;
                    break;
                }
                if ((((p) dV2.f11148y.f2110f).f3692g & 1024) != 0) {
                    while (pVar5 != null) {
                        if ((pVar5.f3691f & 1024) != 0) {
                            pVarF2 = pVar5;
                            L.d dVar2 = null;
                            while (pVarF2 != null) {
                                if (pVarF2 instanceof t) {
                                    break loop4;
                                }
                                if ((pVarF2.f3691f & 1024) != 0 && (pVarF2 instanceof AbstractC0815n)) {
                                    int i5 = 0;
                                    for (p pVar6 = ((AbstractC0815n) pVarF2).f11357r; pVar6 != null; pVar6 = pVar6.f3694i) {
                                        if ((pVar6.f3691f & 1024) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                pVarF2 = pVar6;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new L.d(new p[16]);
                                                }
                                                if (pVarF2 != null) {
                                                    dVar2.c(pVarF2);
                                                    pVarF2 = null;
                                                }
                                                dVar2.c(pVar6);
                                            }
                                        }
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                pVarF2 = AbstractC0807f.f(dVar2);
                            }
                        }
                        pVar5 = pVar5.f3693h;
                    }
                }
                dV2 = dV2.s();
                pVar5 = (dV2 == null || (c0134t = dV2.f11148y) == null) ? null : (n0) c0134t.f2109e;
            }
            t tVar3 = (t) pVarF2;
            if (tVar3 != null || !((Boolean) ((b) ((C0897t) AbstractC0807f.w(tVar)).getFocusOwner()).f5831a.invoke(null, null)).booleanValue()) {
                if (tVar3 == null || !D(tVar3, tVar)) {
                    return false;
                }
                boolean zD = D(tVar, tVar2);
                if (tVar.J0() != sVar) {
                    throw new IllegalStateException("Deactivated node is focused");
                }
                if (!zD) {
                    return zD;
                }
                A(tVar3);
                return zD;
            }
            p(tVar2);
            tVar.N0(sVar);
        } else {
            if (n(tVar) == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            t tVarN = n(tVar);
            if (!(tVarN != null ? e(tVarN, false, true) : true)) {
                return false;
            }
            p(tVar2);
        }
        return true;
    }

    public static final boolean E(View view, Integer num, Rect rect) {
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if ((!viewGroup.isFocusable() || view.hasFocus()) && !(view instanceof C0897t)) {
            if (rect != null) {
                View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
                return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
            return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
        }
        return view.requestFocus(num.intValue(), rect);
    }

    public static final S F(t tVar) {
        return ((b) ((C0897t) AbstractC0807f.w(tVar)).getFocusOwner()).f5838h;
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.util.Collection] */
    public static final Object G(t tVar, int i4, D2.c cVar) {
        Object objInvoke;
        p pVarF;
        C0134t c0134t;
        p pVar = tVar.f3689d;
        if (!pVar.f3701p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        p pVar2 = pVar.f3693h;
        D dV = AbstractC0807f.v(tVar);
        loop0: while (true) {
            objInvoke = null;
            if (dV == null) {
                pVarF = null;
                break;
            }
            if ((((p) dV.f11148y.f2110f).f3692g & 1024) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f3691f & 1024) != 0) {
                        pVarF = pVar2;
                        L.d dVar = null;
                        while (pVarF != null) {
                            if (pVarF instanceof t) {
                                break loop0;
                            }
                            if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                int i5 = 0;
                                for (p pVar3 = ((AbstractC0815n) pVarF).f11357r; pVar3 != null; pVar3 = pVar3.f3694i) {
                                    if ((pVar3.f3691f & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            pVarF = pVar3;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new L.d(new p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar.c(pVarF);
                                                pVarF = null;
                                            }
                                            dVar.c(pVar3);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            pVarF = AbstractC0807f.f(dVar);
                        }
                    }
                    pVar2 = pVar2.f3693h;
                }
            }
            dV = dV.s();
            pVar2 = (dV == null || (c0134t = dV.f11148y) == null) ? null : (n0) c0134t.f2109e;
        }
        t tVar2 = (t) pVarF;
        if (tVar2 != null) {
            g gVar = AbstractC0757f.f10653a;
            if (l.a((C0855p) tVar2.c(gVar), (C0855p) tVar.c(gVar))) {
                return null;
            }
        }
        C0855p c0855p = (C0855p) tVar.c(AbstractC0757f.f10653a);
        if (c0855p == null) {
            return null;
        }
        int i6 = 5;
        if (!b.a(i4, 5)) {
            i6 = 6;
            if (!b.a(i4, 6)) {
                i6 = 3;
                if (!b.a(i4, 3)) {
                    i6 = 4;
                    if (!b.a(i4, 4)) {
                        if (b.a(i4, 1)) {
                            i6 = 2;
                        } else {
                            if (!b.a(i4, 2)) {
                                throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                            }
                            i6 = 1;
                        }
                    }
                }
            }
        }
        f fVar = c0855p.f11644a;
        if (fVar.f10976a.g().f11049m > 0) {
            w wVar = fVar.f10976a;
            if (!wVar.g().f11046j.isEmpty()) {
                boolean zG = c0855p.g(i6);
                int i7 = fVar.f10977b;
                int iMin = zG ? Math.min(wVar.g().f11049m - 1, ((p076u.p) p067r2.l.N(wVar.g().f11046j)).f11054a + i7) : Math.max(0, ((C0110g0) wVar.f11091d.f897b).f() - i7);
                E2.w wVar2 = new E2.w();
                h hVar = c0855p.f11645b;
                hVar.getClass();
                C0852m c0852m = new C0852m(iMin, iMin);
                L.d dVar2 = hVar.f9469a;
                dVar2.c(c0852m);
                wVar2.f881d = c0852m;
                while (objInvoke == null && c0855p.f((C0852m) wVar2.f881d, i6)) {
                    C0852m c0852m2 = (C0852m) wVar2.f881d;
                    int i8 = c0852m2.f11638a;
                    boolean zG2 = c0855p.g(i6);
                    int i9 = c0852m2.f11639b;
                    if (zG2) {
                        i9++;
                    } else {
                        i8--;
                    }
                    C0852m c0852m3 = new C0852m(i8, i9);
                    dVar2.c(c0852m3);
                    dVar2.n((C0852m) wVar2.f881d);
                    wVar2.f881d = c0852m3;
                    D d4 = wVar.f11098k;
                    if (d4 != null) {
                        d4.k();
                    }
                    objInvoke = cVar.invoke(new C0854o(c0855p, wVar2, i6));
                }
                dVar2.n((C0852m) wVar2.f881d);
                D d5 = wVar.f11098k;
                if (d5 == null) {
                    return objInvoke;
                }
                d5.k();
                return objInvoke;
            }
        }
        return cVar.invoke(C0855p.f11643f);
    }

    public static final boolean H(int i4, S.h hVar, t tVar, p005b0.d dVar) {
        t tVarH;
        L.d dVar2 = new L.d(new t[16]);
        p pVar = tVar.f3689d;
        if (!pVar.f3701p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        L.d dVar3 = new L.d(new p[16]);
        p pVar2 = pVar.f3694i;
        if (pVar2 == null) {
            AbstractC0807f.b(dVar3, pVar);
        } else {
            dVar3.c(pVar2);
        }
        while (dVar3.m()) {
            p pVarF = (p) dVar3.o(dVar3.f2478f - 1);
            if ((pVarF.f3692g & 1024) == 0) {
                AbstractC0807f.b(dVar3, pVarF);
            } else {
                while (pVarF != null) {
                    if ((pVarF.f3691f & 1024) != 0) {
                        L.d dVar4 = null;
                        while (pVarF != null) {
                            if (pVarF instanceof t) {
                                t tVar2 = (t) pVarF;
                                if (tVar2.f3701p) {
                                    dVar2.c(tVar2);
                                }
                            } else if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                int i5 = 0;
                                for (p pVar3 = ((AbstractC0815n) pVarF).f11357r; pVar3 != null; pVar3 = pVar3.f3694i) {
                                    if ((pVar3.f3691f & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            pVarF = pVar3;
                                        } else {
                                            if (dVar4 == null) {
                                                dVar4 = new L.d(new p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar4.c(pVarF);
                                                pVarF = null;
                                            }
                                            dVar4.c(pVar3);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            pVarF = AbstractC0807f.f(dVar4);
                        }
                        break;
                    }
                    pVarF = pVarF.f3694i;
                }
            }
        }
        while (dVar2.m() && (tVarH = h(dVar2, dVar, i4)) != null) {
            if (tVarH.I0().f5574a) {
                return ((Boolean) hVar.invoke(tVarH)).booleanValue();
            }
            if (l(i4, hVar, tVarH, dVar)) {
                return true;
            }
            dVar2.n(tVarH);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01ad  */
    public static final boolean I(t tVar, t tVar2, int i4, S.h hVar) {
        p pVar;
        C0134t c0134t;
        if (tVar.J0() != s.f5591e) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        Object[] objArrCopyOf = new t[16];
        p pVar2 = tVar.f3689d;
        if (!pVar2.f3701p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        L.d dVar = new L.d(new p[16]);
        p pVar3 = pVar2.f3694i;
        if (pVar3 == null) {
            AbstractC0807f.b(dVar, pVar2);
        } else {
            dVar.c(pVar3);
        }
        int i5 = 0;
        while (dVar.m()) {
            p pVarF = (p) dVar.o(dVar.f2478f - 1);
            if ((pVarF.f3692g & 1024) == 0) {
                AbstractC0807f.b(dVar, pVarF);
            } else {
                while (pVarF != null) {
                    if ((pVarF.f3691f & 1024) != 0) {
                        L.d dVar2 = null;
                        while (pVarF != null) {
                            if (pVarF instanceof t) {
                                t tVar3 = (t) pVarF;
                                int i6 = i5 + 1;
                                if (objArrCopyOf.length < i6) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i6, objArrCopyOf.length * 2));
                                    l.d("copyOf(this, newSize)", objArrCopyOf);
                                }
                                objArrCopyOf[i5] = tVar3;
                                i5 = i6;
                            } else if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                int i7 = 0;
                                for (p pVar4 = ((AbstractC0815n) pVarF).f11357r; pVar4 != null; pVar4 = pVar4.f3694i) {
                                    if ((pVar4.f3691f & 1024) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            pVarF = pVar4;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new L.d(new p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar2.c(pVarF);
                                                pVarF = null;
                                            }
                                            dVar2.c(pVar4);
                                        }
                                    }
                                }
                                if (i7 == 1) {
                                }
                            }
                            pVarF = AbstractC0807f.f(dVar2);
                        }
                        break;
                    }
                    pVarF = pVarF.f3694i;
                }
            }
        }
        v vVar = v.f5599d;
        l.e("<this>", objArrCopyOf);
        Arrays.sort(objArrCopyOf, 0, i5, vVar);
        if (b.a(i4, 1)) {
            int i8 = new K2.d(0, i5 - 1, 1).f2463e;
            if (i8 >= 0) {
                boolean z3 = false;
                int i9 = 0;
                while (true) {
                    if (z3) {
                        t tVar4 = (t) objArrCopyOf[i9];
                        if (t(tVar4) && k(tVar4, hVar)) {
                            return true;
                        }
                    }
                    if (l.a(objArrCopyOf[i9], tVar2)) {
                        z3 = true;
                    }
                    if (i9 == i8) {
                        break;
                    }
                    i9++;
                }
            }
        } else {
            if (!b.a(i4, 2)) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            int i10 = new K2.d(0, i5 - 1, 1).f2463e;
            if (i10 >= 0) {
                boolean z4 = false;
                while (true) {
                    if (z4) {
                        t tVar5 = (t) objArrCopyOf[i10];
                        if (t(tVar5) && a(tVar5, hVar)) {
                            return true;
                        }
                    }
                    if (l.a(objArrCopyOf[i10], tVar2)) {
                        z4 = true;
                    }
                    if (i10 == 0) {
                        break;
                    }
                    i10--;
                }
            }
        }
        if (!b.a(i4, 1) && tVar.I0().f5574a) {
            p pVar5 = tVar.f3689d;
            if (!pVar5.f3701p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            p pVar6 = pVar5.f3693h;
            D dV = AbstractC0807f.v(tVar);
            while (dV != null) {
                if ((((p) dV.f11148y.f2110f).f3692g & 1024) != 0) {
                    while (pVar6 != null) {
                        if ((pVar6.f3691f & 1024) != 0) {
                            p pVarF2 = pVar6;
                            L.d dVar3 = null;
                            while (pVarF2 != null) {
                                if (pVarF2 instanceof t) {
                                    pVar = pVarF2;
                                    if (pVar != null) {
                                        return ((Boolean) hVar.invoke(tVar)).booleanValue();
                                    }
                                } else {
                                    if ((pVarF2.f3691f & 1024) != 0 && (pVarF2 instanceof AbstractC0815n)) {
                                        int i11 = 0;
                                        for (p pVar7 = ((AbstractC0815n) pVarF2).f11357r; pVar7 != null; pVar7 = pVar7.f3694i) {
                                            if ((pVar7.f3691f & 1024) != 0) {
                                                i11++;
                                                if (i11 == 1) {
                                                    pVarF2 = pVar7;
                                                } else {
                                                    if (dVar3 == null) {
                                                        dVar3 = new L.d(new p[16]);
                                                    }
                                                    if (pVarF2 != null) {
                                                        dVar3.c(pVarF2);
                                                        pVarF2 = null;
                                                    }
                                                    dVar3.c(pVar7);
                                                }
                                            }
                                        }
                                        if (i11 == 1) {
                                        }
                                    }
                                    pVarF2 = AbstractC0807f.f(dVar3);
                                }
                            }
                        }
                        pVar6 = pVar6.f3693h;
                    }
                }
                dV = dV.s();
                pVar6 = (dV == null || (c0134t = dV.f11148y) == null) ? null : (n0) c0134t.f2109e;
            }
            pVar = null;
            if (pVar != null) {
                return ((Boolean) hVar.invoke(tVar)).booleanValue();
            }
        }
        return false;
    }

    public static final Integer J(int i4) {
        if (b.a(i4, 5)) {
            return 33;
        }
        if (b.a(i4, 6)) {
            return Integer.valueOf(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        }
        if (b.a(i4, 3)) {
            return 17;
        }
        if (b.a(i4, 4)) {
            return 66;
        }
        if (b.a(i4, 1)) {
            return 2;
        }
        return b.a(i4, 2) ? 1 : null;
    }

    public static final b K(int i4) {
        if (i4 == 1) {
            return new b(2);
        }
        if (i4 == 2) {
            return new b(1);
        }
        if (i4 == 17) {
            return new b(3);
        }
        if (i4 == 33) {
            return new b(5);
        }
        if (i4 == 66) {
            return new b(4);
        }
        if (i4 != 130) {
            return null;
        }
        return new b(6);
    }

    public static final Boolean L(int i4, S.h hVar, t tVar, p005b0.d dVar) {
        int iOrdinal = tVar.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t tVarN = n(tVar);
                if (tVarN == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int iOrdinal2 = tVarN.J0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolL = L(i4, hVar, tVarN, dVar);
                        if (!l.a(boolL, Boolean.FALSE)) {
                            return boolL;
                        }
                        if (dVar == null) {
                            if (tVarN.J0() != s.f5591e) {
                                throw new IllegalStateException("Searching for active node in inactive hierarchy");
                            }
                            t tVarG = g(tVarN);
                            if (tVarG == null) {
                                throw new IllegalStateException("ActiveParent must have a focusedChild");
                            }
                            dVar = j(tVarG);
                        }
                        return Boolean.valueOf(l(i4, hVar, tVar, dVar));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            throw new c();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                }
                if (dVar == null) {
                    dVar = j(tVarN);
                }
                return Boolean.valueOf(l(i4, hVar, tVar, dVar));
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new c();
                }
                if (tVar.I0().f5574a) {
                    return (Boolean) hVar.invoke(tVar);
                }
                return dVar == null ? Boolean.valueOf(i(tVar, i4, hVar)) : Boolean.valueOf(H(i4, hVar, tVar, dVar));
            }
        }
        return Boolean.valueOf(i(tVar, i4, hVar));
    }

    public static final boolean a(t tVar, S.h hVar) {
        int iOrdinal = tVar.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t tVarN = n(tVar);
                if (tVarN == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int iOrdinal2 = tVarN.J0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            if (iOrdinal2 != 3) {
                                throw new c();
                            }
                            throw new IllegalStateException("ActiveParent must have a focusedChild");
                        }
                    } else if (!a(tVarN, hVar) && !m(tVar, tVarN, 2, hVar) && (!tVarN.I0().f5574a || !((Boolean) hVar.invoke(tVarN)).booleanValue())) {
                        return false;
                    }
                }
                return m(tVar, tVarN, 2, hVar);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new c();
                }
                if (!y(tVar, hVar)) {
                    if (!(tVar.I0().f5574a ? ((Boolean) hVar.invoke(tVar)).booleanValue() : false)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return y(tVar, hVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    public static final boolean b(p005b0.d dVar, p005b0.d dVar2, p005b0.d dVar3, int i4) {
        float f4;
        float fMax;
        float f5;
        if (!c(i4, dVar3, dVar) && c(i4, dVar2, dVar)) {
            boolean zA = b.a(i4, 3);
            float f6 = dVar3.f7063b;
            float f7 = dVar3.f7065d;
            float f8 = dVar3.f7062a;
            float f9 = dVar3.f7064c;
            float f10 = dVar.f7065d;
            float f11 = dVar.f7063b;
            float f12 = dVar.f7064c;
            float f13 = dVar.f7062a;
            if (zA) {
                if (f13 >= f9) {
                    if (!b.a(i4, 3) && !b.a(i4, 4)) {
                        if (b.a(i4, 3)) {
                            f4 = f13 - dVar2.f7064c;
                        } else if (b.a(i4, 4)) {
                            f4 = dVar2.f7062a - f12;
                        } else if (b.a(i4, 5)) {
                            f4 = f11 - dVar2.f7065d;
                        } else {
                            if (b.a(i4, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f4 = dVar2.f7063b - f10;
                        }
                        fMax = Math.max(0.0f, f4);
                        if (b.a(i4, 3)) {
                            f5 = f13 - f8;
                        } else if (b.a(i4, 4)) {
                            f5 = f9 - f12;
                        } else if (b.a(i4, 5)) {
                            f5 = f11 - f6;
                        } else {
                            if (b.a(i4, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f5 = f7 - f10;
                        }
                        if (fMax < Math.max(1.0f, f5)) {
                        }
                    }
                }
            } else if (b.a(i4, 4)) {
                if (f12 <= f8) {
                    if (!b.a(i4, 3)) {
                        if (b.a(i4, 3)) {
                            f4 = f13 - dVar2.f7064c;
                        } else if (b.a(i4, 4)) {
                            f4 = dVar2.f7062a - f12;
                        } else if (b.a(i4, 5)) {
                            f4 = f11 - dVar2.f7065d;
                        } else {
                            if (b.a(i4, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f4 = dVar2.f7063b - f10;
                        }
                        fMax = Math.max(0.0f, f4);
                        if (b.a(i4, 3)) {
                            f5 = f13 - f8;
                        } else if (b.a(i4, 4)) {
                            f5 = f9 - f12;
                        } else if (b.a(i4, 5)) {
                            f5 = f11 - f6;
                        } else {
                            if (b.a(i4, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f5 = f7 - f10;
                        }
                        if (fMax < Math.max(1.0f, f5)) {
                        }
                    }
                }
            } else if (b.a(i4, 5)) {
                if (f11 >= f7) {
                    if (!b.a(i4, 3)) {
                        if (b.a(i4, 3)) {
                            f4 = f13 - dVar2.f7064c;
                        } else if (b.a(i4, 4)) {
                            f4 = dVar2.f7062a - f12;
                        } else if (b.a(i4, 5)) {
                            f4 = f11 - dVar2.f7065d;
                        } else {
                            if (b.a(i4, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f4 = dVar2.f7063b - f10;
                        }
                        fMax = Math.max(0.0f, f4);
                        if (b.a(i4, 3)) {
                            f5 = f13 - f8;
                        } else if (b.a(i4, 4)) {
                            f5 = f9 - f12;
                        } else if (b.a(i4, 5)) {
                            f5 = f11 - f6;
                        } else {
                            if (b.a(i4, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f5 = f7 - f10;
                        }
                        if (fMax < Math.max(1.0f, f5)) {
                        }
                    }
                }
            } else {
                if (!b.a(i4, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                if (f10 <= f6) {
                    if (!b.a(i4, 3)) {
                        if (b.a(i4, 3)) {
                            f4 = f13 - dVar2.f7064c;
                        } else if (b.a(i4, 4)) {
                            f4 = dVar2.f7062a - f12;
                        } else if (b.a(i4, 5)) {
                            f4 = f11 - dVar2.f7065d;
                        } else {
                            if (b.a(i4, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f4 = dVar2.f7063b - f10;
                        }
                        fMax = Math.max(0.0f, f4);
                        if (b.a(i4, 3)) {
                            f5 = f13 - f8;
                        } else if (b.a(i4, 4)) {
                            f5 = f9 - f12;
                        } else if (b.a(i4, 5)) {
                            f5 = f11 - f6;
                        } else {
                            if (b.a(i4, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f5 = f7 - f10;
                        }
                        if (fMax < Math.max(1.0f, f5)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean c(int i4, p005b0.d dVar, p005b0.d dVar2) {
        if (b.a(i4, 3) ? true : b.a(i4, 4)) {
            if (dVar.f7065d > dVar2.f7063b && dVar.f7063b < dVar2.f7065d) {
                return true;
            }
        } else {
            if (!(b.a(i4, 5) ? true : b.a(i4, 6))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (dVar.f7064c > dVar2.f7062a && dVar.f7062a < dVar2.f7064c) {
                return true;
            }
        }
        return false;
    }

    public static final p005b0.d d(View view) {
        int[] iArr = f5555a;
        view.getLocationInWindow(iArr);
        float f4 = iArr[0];
        return new p005b0.d(f4, iArr[1], view.getWidth() + f4, iArr[1] + view.getHeight());
    }

    public static final boolean e(t tVar, boolean z3, boolean z4) {
        int iOrdinal = tVar.J0().ordinal();
        s sVar = s.f5592f;
        if (iOrdinal == 0) {
            tVar.N0(sVar);
            if (z4) {
                A(tVar);
            }
        } else if (iOrdinal == 1) {
            t tVarN = n(tVar);
            if (!(tVarN != null ? e(tVarN, z3, z4) : true)) {
                return false;
            }
            tVar.N0(sVar);
            if (z4) {
                A(tVar);
            }
        } else {
            if (iOrdinal == 2) {
                if (!z3) {
                    return z3;
                }
                tVar.N0(sVar);
                if (!z4) {
                    return z3;
                }
                A(tVar);
                return z3;
            }
            if (iOrdinal != 3) {
                throw new c();
            }
        }
        return true;
    }

    public static final void f(t tVar, L.d dVar) {
        p pVar = tVar.f3689d;
        if (!pVar.f3701p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        L.d dVar2 = new L.d(new p[16]);
        p pVar2 = pVar.f3694i;
        if (pVar2 == null) {
            AbstractC0807f.b(dVar2, pVar);
        } else {
            dVar2.c(pVar2);
        }
        while (dVar2.m()) {
            p pVarF = (p) dVar2.o(dVar2.f2478f - 1);
            if ((pVarF.f3692g & 1024) == 0) {
                AbstractC0807f.b(dVar2, pVarF);
            } else {
                while (pVarF != null) {
                    if ((pVarF.f3691f & 1024) != 0) {
                        L.d dVar3 = null;
                        while (pVarF != null) {
                            if (pVarF instanceof t) {
                                t tVar2 = (t) pVarF;
                                if (tVar2.f3701p && !AbstractC0807f.v(tVar2).f11124G) {
                                    if (tVar2.I0().f5574a) {
                                        dVar.c(tVar2);
                                    } else {
                                        f(tVar2, dVar);
                                    }
                                }
                            } else if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                int i4 = 0;
                                for (p pVar3 = ((AbstractC0815n) pVarF).f11357r; pVar3 != null; pVar3 = pVar3.f3694i) {
                                    if ((pVar3.f3691f & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            pVarF = pVar3;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new L.d(new p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar3.c(pVarF);
                                                pVarF = null;
                                            }
                                            dVar3.c(pVar3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            pVarF = AbstractC0807f.f(dVar3);
                        }
                        break;
                    }
                    pVarF = pVarF.f3694i;
                }
            }
        }
    }

    public static final t g(t tVar) {
        int iOrdinal = tVar.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                p pVar = tVar.f3689d;
                if (!pVar.f3701p) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                L.d dVar = new L.d(new p[16]);
                p pVar2 = pVar.f3694i;
                if (pVar2 == null) {
                    AbstractC0807f.b(dVar, pVar);
                } else {
                    dVar.c(pVar2);
                }
                while (dVar.m()) {
                    p pVarF = (p) dVar.o(dVar.f2478f - 1);
                    if ((pVarF.f3692g & 1024) == 0) {
                        AbstractC0807f.b(dVar, pVarF);
                    } else {
                        while (pVarF != null) {
                            if ((pVarF.f3691f & 1024) != 0) {
                                L.d dVar2 = null;
                                while (pVarF != null) {
                                    if (pVarF instanceof t) {
                                        t tVarG = g((t) pVarF);
                                        if (tVarG != null) {
                                            return tVarG;
                                        }
                                    } else if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                        int i4 = 0;
                                        for (p pVar3 = ((AbstractC0815n) pVarF).f11357r; pVar3 != null; pVar3 = pVar3.f3694i) {
                                            if ((pVar3.f3691f & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    pVarF = pVar3;
                                                } else {
                                                    if (dVar2 == null) {
                                                        dVar2 = new L.d(new p[16]);
                                                    }
                                                    if (pVarF != null) {
                                                        dVar2.c(pVarF);
                                                        pVarF = null;
                                                    }
                                                    dVar2.c(pVar3);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    pVarF = AbstractC0807f.f(dVar2);
                                }
                                break;
                            }
                            pVarF = pVarF.f3694i;
                        }
                    }
                }
                return null;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return null;
                }
                throw new c();
            }
        }
        return tVar;
    }

    public static final t h(L.d dVar, p005b0.d dVar2, int i4) {
        p005b0.d dVarG;
        if (b.a(i4, 3)) {
            dVarG = dVar2.g(dVar2.c() + 1, 0.0f);
        } else if (b.a(i4, 4)) {
            dVarG = dVar2.g(-(dVar2.c() + 1), 0.0f);
        } else if (b.a(i4, 5)) {
            dVarG = dVar2.g(0.0f, dVar2.b() + 1);
        } else {
            if (!b.a(i4, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            dVarG = dVar2.g(0.0f, -(dVar2.b() + 1));
        }
        int i5 = dVar.f2478f;
        t tVar = null;
        if (i5 > 0) {
            Object[] objArr = dVar.f2476d;
            int i6 = 0;
            do {
                t tVar2 = (t) objArr[i6];
                if (t(tVar2)) {
                    p005b0.d dVarJ = j(tVar2);
                    if (r(i4, dVarJ, dVar2) && (!r(i4, dVarG, dVar2) || b(dVar2, dVarJ, dVarG, i4) || (!b(dVar2, dVarG, dVarJ, i4) && s(i4, dVar2, dVarJ) < s(i4, dVar2, dVarG)))) {
                        tVar = tVar2;
                        dVarG = dVarJ;
                    }
                }
                i6++;
            } while (i6 < i5);
        }
        return tVar;
    }

    public static final boolean i(t tVar, int i4, D2.c cVar) {
        p005b0.d dVar;
        L.d dVar2 = new L.d(new t[16]);
        f(tVar, dVar2);
        if (dVar2.f2478f <= 1) {
            t tVar2 = (t) (dVar2.l() ? null : dVar2.f2476d[0]);
            if (tVar2 != null) {
                return ((Boolean) cVar.invoke(tVar2)).booleanValue();
            }
            return false;
        }
        if (b.a(i4, 7)) {
            i4 = 4;
        }
        if (b.a(i4, 4) ? true : b.a(i4, 6)) {
            p005b0.d dVarJ = j(tVar);
            float f4 = dVarJ.f7063b;
            float f5 = dVarJ.f7062a;
            dVar = new p005b0.d(f5, f4, f5, f4);
        } else {
            if (!(b.a(i4, 3) ? true : b.a(i4, 5))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            p005b0.d dVarJ2 = j(tVar);
            float f6 = dVarJ2.f7065d;
            float f7 = dVarJ2.f7064c;
            dVar = new p005b0.d(f7, f6, f7, f6);
        }
        t tVarH = h(dVar2, dVar, i4);
        if (tVarH != null) {
            return ((Boolean) cVar.invoke(tVarH)).booleanValue();
        }
        return false;
    }

    public static final p005b0.d j(t tVar) {
        Z z3 = tVar.f3696k;
        return z3 != null ? W.g(z3).u(z3, false) : p005b0.d.f7061e;
    }

    public static final boolean k(t tVar, S.h hVar) {
        int iOrdinal = tVar.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t tVarN = n(tVar);
                if (tVarN != null) {
                    return k(tVarN, hVar) || m(tVar, tVarN, 1, hVar);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return tVar.I0().f5574a ? ((Boolean) hVar.invoke(tVar)).booleanValue() : z(tVar, hVar);
                }
                throw new c();
            }
        }
        return z(tVar, hVar);
    }

    public static final boolean l(int i4, S.h hVar, t tVar, p005b0.d dVar) {
        if (H(i4, hVar, tVar, dVar)) {
            return true;
        }
        Boolean bool = (Boolean) G(tVar, i4, new F(tVar, dVar, i4, hVar, 2));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean m(t tVar, t tVar2, int i4, S.h hVar) {
        if (I(tVar, tVar2, i4, hVar)) {
            return true;
        }
        Boolean bool = (Boolean) G(tVar, i4, new F(tVar, tVar2, i4, hVar, 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final t n(t tVar) {
        int iOrdinal;
        p pVar = tVar.f3689d;
        boolean z3 = pVar.f3701p;
        if (!z3) {
            return null;
        }
        if (!z3) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        L.d dVar = new L.d(new p[16]);
        p pVar2 = pVar.f3694i;
        if (pVar2 == null) {
            AbstractC0807f.b(dVar, pVar);
        } else {
            dVar.c(pVar2);
        }
        while (dVar.m()) {
            p pVarF = (p) dVar.o(dVar.f2478f - 1);
            if ((pVarF.f3692g & 1024) == 0) {
                AbstractC0807f.b(dVar, pVarF);
            } else {
                while (pVarF != null) {
                    if ((pVarF.f3691f & 1024) != 0) {
                        L.d dVar2 = null;
                        while (pVarF != null) {
                            if (pVarF instanceof t) {
                                t tVar2 = (t) pVarF;
                                if (tVar2.f3689d.f3701p && ((iOrdinal = tVar2.J0().ordinal()) == 0 || iOrdinal == 1 || iOrdinal == 2)) {
                                    return tVar2;
                                }
                            } else if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                int i4 = 0;
                                for (p pVar3 = ((AbstractC0815n) pVarF).f11357r; pVar3 != null; pVar3 = pVar3.f3694i) {
                                    if ((pVar3.f3691f & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            pVarF = pVar3;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new L.d(new p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar2.c(pVarF);
                                                pVarF = null;
                                            }
                                            dVar2.c(pVar3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            pVarF = AbstractC0807f.f(dVar2);
                        }
                        break;
                    }
                    pVarF = pVarF.f3694i;
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: a0.c */
    /* JADX WARN: Multi-variable type inference failed */
    public static final s o(c cVar) {
        p pVar = (p) cVar;
        p pVarF = pVar.f3689d;
        L.d dVar = null;
        while (true) {
            int i4 = 0;
            if (pVarF == null) {
                p pVar2 = pVar.f3689d;
                if (!pVar2.f3701p) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                L.d dVar2 = new L.d(new p[16]);
                p pVar3 = pVar2.f3694i;
                if (pVar3 == null) {
                    AbstractC0807f.b(dVar2, pVar2);
                } else {
                    dVar2.c(pVar3);
                }
                while (dVar2.m()) {
                    p pVarF2 = (p) dVar2.o(dVar2.f2478f - 1);
                    if ((pVarF2.f3692g & 1024) == 0) {
                        AbstractC0807f.b(dVar2, pVarF2);
                    } else {
                        while (pVarF2 != null) {
                            if ((pVarF2.f3691f & 1024) != 0) {
                                L.d dVar3 = null;
                                while (pVarF2 != null) {
                                    if (pVarF2 instanceof t) {
                                        s sVarJ0 = ((t) pVarF2).J0();
                                        int iOrdinal = sVarJ0.ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return sVarJ0;
                                        }
                                    } else if ((pVarF2.f3691f & 1024) != 0 && (pVarF2 instanceof AbstractC0815n)) {
                                        int i5 = 0;
                                        for (p pVar4 = ((AbstractC0815n) pVarF2).f11357r; pVar4 != null; pVar4 = pVar4.f3694i) {
                                            if ((pVar4.f3691f & 1024) != 0) {
                                                i5++;
                                                if (i5 == 1) {
                                                    pVarF2 = pVar4;
                                                } else {
                                                    if (dVar3 == null) {
                                                        dVar3 = new L.d(new p[16]);
                                                    }
                                                    if (pVarF2 != null) {
                                                        dVar3.c(pVarF2);
                                                        pVarF2 = null;
                                                    }
                                                    dVar3.c(pVar4);
                                                }
                                            }
                                        }
                                        if (i5 == 1) {
                                        }
                                    }
                                    pVarF2 = AbstractC0807f.f(dVar3);
                                }
                                break;
                            }
                            pVarF2 = pVarF2.f3694i;
                        }
                    }
                }
                return s.f5592f;
            }
            if (pVarF instanceof t) {
                s sVarJ1 = ((t) pVarF).J0();
                int iOrdinal2 = sVarJ1.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1 || iOrdinal2 == 2) {
                    return sVarJ1;
                }
            } else if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                for (p pVar5 = ((AbstractC0815n) pVarF).f11357r; pVar5 != null; pVar5 = pVar5.f3694i) {
                    if ((pVar5.f3691f & 1024) != 0) {
                        i4++;
                        if (i4 == 1) {
                            pVarF = pVar5;
                        } else {
                            if (dVar == null) {
                                dVar = new L.d(new p[16]);
                            }
                            if (pVarF != null) {
                                dVar.c(pVarF);
                                pVarF = null;
                            }
                            dVar.c(pVar5);
                        }
                    }
                }
                if (i4 == 1) {
                }
            }
            pVarF = AbstractC0807f.f(dVar);
        }
    }

    public static final void p(t tVar) {
        AbstractC0807f.s(tVar, new u(tVar, 0));
        int iOrdinal = tVar.J0().ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            tVar.N0(s.f5590d);
        }
    }

    public static final void q(t tVar) {
        f fVar = ((b) ((C0897t) AbstractC0807f.w(tVar)).getFocusOwner()).f5837g;
        fVar.b(fVar.f5559c, tVar);
    }

    public static final boolean r(int i4, p005b0.d dVar, p005b0.d dVar2) {
        boolean zA = b.a(i4, 3);
        float f4 = dVar.f7062a;
        float f5 = dVar.f7064c;
        if (zA) {
            float f6 = dVar2.f7064c;
            float f7 = dVar2.f7062a;
            if ((f6 <= f5 && f7 < f5) || f7 <= f4) {
                return false;
            }
        } else if (b.a(i4, 4)) {
            float f8 = dVar2.f7062a;
            float f9 = dVar2.f7064c;
            if ((f8 >= f4 && f9 > f4) || f9 >= f5) {
                return false;
            }
        } else {
            boolean zA2 = b.a(i4, 5);
            float f10 = dVar.f7063b;
            float f11 = dVar.f7065d;
            if (zA2) {
                float f12 = dVar2.f7065d;
                float f13 = dVar2.f7063b;
                if ((f12 <= f11 && f13 < f11) || f13 <= f10) {
                    return false;
                }
            } else {
                if (!b.a(i4, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                float f14 = dVar2.f7063b;
                float f15 = dVar2.f7065d;
                if ((f14 >= f10 && f15 > f10) || f15 >= f11) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    public static final long s(int i4, p005b0.d dVar, p005b0.d dVar2) {
        float f4;
        float f5;
        float f6;
        boolean zA;
        float fC;
        float fC2;
        boolean zA2 = b.a(i4, 3);
        float f7 = dVar2.f7063b;
        float f8 = dVar2.f7062a;
        if (!zA2) {
            if (b.a(i4, 4)) {
                f4 = f8 - dVar.f7064c;
            } else if (b.a(i4, 5)) {
                f5 = dVar.f7063b;
                f6 = dVar2.f7065d;
            } else {
                if (!b.a(i4, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                f4 = f7 - dVar.f7065d;
            }
            long jAbs = (long) Math.abs(Math.max(0.0f, f4));
            if (b.a(i4, 3)) {
                zA = true;
            } else {
                zA = b.a(i4, 4);
            }
            if (zA) {
                float f9 = 2;
                fC = (dVar.b() / f9) + dVar.f7063b;
                fC2 = (dVar2.b() / f9) + f7;
            } else {
                if (b.a(i4, 5) ? true : b.a(i4, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                float f10 = 2;
                fC = (dVar.c() / f10) + dVar.f7062a;
                fC2 = (dVar2.c() / f10) + f8;
            }
            long jAbs2 = (long) Math.abs(fC - fC2);
            return (jAbs2 * jAbs2) + (((long) 13) * jAbs * jAbs);
        }
        f5 = dVar.f7062a;
        f6 = dVar2.f7064c;
        f4 = f5 - f6;
        long jAbs3 = (long) Math.abs(Math.max(0.0f, f4));
        if (b.a(i4, 3)) {
            zA = true;
        } else {
            zA = b.a(i4, 4);
        }
        if (zA) {
            float f11 = 2;
            fC = (dVar.b() / f11) + dVar.f7063b;
            fC2 = (dVar2.b() / f11) + f7;
        } else {
            if (b.a(i4, 5) ? true : b.a(i4, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float f12 = 2;
            fC = (dVar.c() / f12) + dVar.f7062a;
            fC2 = (dVar2.c() / f12) + f8;
        }
        long jAbs4 = (long) Math.abs(fC - fC2);
        return (jAbs4 * jAbs4) + (((long) 13) * jAbs3 * jAbs3);
    }

    public static final boolean t(t tVar) {
        D d4;
        Z z3;
        D d5;
        Z z4 = tVar.f3696k;
        return (z4 == null || (d4 = z4.f11290o) == null || !d4.E() || (z3 = tVar.f3696k) == null || (d5 = z3.f11290o) == null || !d5.D()) ? false : true;
    }

    public static final int u(t tVar, int i4) {
        int iOrdinal = tVar.J0().ordinal();
        if (iOrdinal == 0) {
            return 1;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return 2;
            }
            if (iOrdinal == 3) {
                return 1;
            }
            throw new c();
        }
        t tVarN = n(tVar);
        if (tVarN == null) {
            throw new IllegalArgumentException("ActiveParent with no focused child");
        }
        int iU = u(tVarN, i4);
        if (iU == 1) {
            iU = 0;
        }
        if (iU != 0) {
            return iU;
        }
        if (tVar.f5594q) {
            return 1;
        }
        tVar.f5594q = true;
        try {
            tVar.I0().f5584k.getClass();
            p pVar = p.f5586b;
            return 1;
        } finally {
            tVar.f5594q = false;
        }
    }

    public static final void v(t tVar) {
        if (tVar.f5595r) {
            return;
        }
        tVar.f5595r = true;
        try {
            tVar.I0().f5583j.getClass();
            p pVar = p.f5586b;
        } finally {
            tVar.f5595r = false;
        }
    }

    public static final int w(t tVar, int i4) {
        p pVar;
        C0134t c0134t;
        int iOrdinal = tVar.J0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t tVarN = n(tVar);
                if (tVarN != null) {
                    return u(tVarN, i4);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new c();
                }
                p pVar2 = tVar.f3689d;
                if (!pVar2.f3701p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                p pVar3 = pVar2.f3693h;
                D dV = AbstractC0807f.v(tVar);
                loop0: while (true) {
                    pVar = null;
                    if (dV == null) {
                        break;
                    }
                    if ((((p) dV.f11148y.f2110f).f3692g & 1024) != 0) {
                        while (pVar3 != null) {
                            if ((pVar3.f3691f & 1024) != 0) {
                                p pVarF = pVar3;
                                L.d dVar = null;
                                while (pVarF != null) {
                                    if (pVarF instanceof t) {
                                        pVar = pVarF;
                                        break loop0;
                                    }
                                    if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                        int i5 = 0;
                                        for (p pVar4 = ((AbstractC0815n) pVarF).f11357r; pVar4 != null; pVar4 = pVar4.f3694i) {
                                            if ((pVar4.f3691f & 1024) != 0) {
                                                i5++;
                                                if (i5 == 1) {
                                                    pVarF = pVar4;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new L.d(new p[16]);
                                                    }
                                                    if (pVarF != null) {
                                                        dVar.c(pVarF);
                                                        pVarF = null;
                                                    }
                                                    dVar.c(pVar4);
                                                }
                                            }
                                        }
                                        if (i5 == 1) {
                                        }
                                    }
                                    pVarF = AbstractC0807f.f(dVar);
                                }
                            }
                            pVar3 = pVar3.f3693h;
                        }
                    }
                    dV = dV.s();
                    pVar3 = (dV == null || (c0134t = dV.f11148y) == null) ? null : (n0) c0134t.f2109e;
                }
                t tVar2 = (t) pVar;
                if (tVar2 == null) {
                    return 1;
                }
                int iOrdinal2 = tVar2.J0().ordinal();
                if (iOrdinal2 == 0) {
                    v(tVar2);
                    return 1;
                }
                if (iOrdinal2 == 1) {
                    return w(tVar2, i4);
                }
                if (iOrdinal2 == 2) {
                    return 2;
                }
                if (iOrdinal2 != 3) {
                    throw new c();
                }
                int iW = w(tVar2, i4);
                int i6 = iW != 1 ? iW : 0;
                if (i6 != 0) {
                    return i6;
                }
                v(tVar2);
                return 1;
            }
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
    public static final boolean x(t tVar) {
        p pVarF;
        C0134t c0134t;
        int iOrdinal = tVar.J0().ordinal();
        boolean zD = true;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                t tVarN = n(tVar);
                if (tVarN != null ? e(tVarN, false, true) : true) {
                    p(tVar);
                } else {
                    zD = false;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new c();
                }
                p pVar = tVar.f3689d;
                if (!pVar.f3701p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                p pVar2 = pVar.f3693h;
                D dV = AbstractC0807f.v(tVar);
                loop0: while (true) {
                    if (dV == null) {
                        pVarF = null;
                        break;
                    }
                    if ((((p) dV.f11148y.f2110f).f3692g & 1024) != 0) {
                        while (pVar2 != null) {
                            if ((pVar2.f3691f & 1024) != 0) {
                                pVarF = pVar2;
                                L.d dVar = null;
                                while (pVarF != null) {
                                    if (pVarF instanceof t) {
                                        break loop0;
                                    }
                                    if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                        int i4 = 0;
                                        for (p pVar3 = ((AbstractC0815n) pVarF).f11357r; pVar3 != null; pVar3 = pVar3.f3694i) {
                                            if ((pVar3.f3691f & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    pVarF = pVar3;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new L.d(new p[16]);
                                                    }
                                                    if (pVarF != null) {
                                                        dVar.c(pVarF);
                                                        pVarF = null;
                                                    }
                                                    dVar.c(pVar3);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    pVarF = AbstractC0807f.f(dVar);
                                }
                            }
                            pVar2 = pVar2.f3693h;
                        }
                    }
                    dV = dV.s();
                    pVar2 = (dV == null || (c0134t = dV.f11148y) == null) ? null : (n0) c0134t.f2109e;
                }
                t tVar2 = (t) pVarF;
                if (tVar2 != null) {
                    s sVarJ0 = tVar2.J0();
                    zD = D(tVar2, tVar);
                    if (zD && sVarJ0 != tVar2.J0()) {
                        A(tVar2);
                    }
                } else if (((Boolean) ((b) ((C0897t) AbstractC0807f.w(tVar)).getFocusOwner()).f5831a.invoke(null, null)).booleanValue()) {
                    p(tVar);
                } else {
                    zD = false;
                }
            }
        }
        if (zD) {
            A(tVar);
        }
        return zD;
    }

    public static final boolean y(t tVar, S.h hVar) {
        Object[] objArrCopyOf = new t[16];
        p pVar = tVar.f3689d;
        if (!pVar.f3701p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        L.d dVar = new L.d(new p[16]);
        p pVar2 = pVar.f3694i;
        if (pVar2 == null) {
            AbstractC0807f.b(dVar, pVar);
        } else {
            dVar.c(pVar2);
        }
        int i4 = 0;
        while (dVar.m()) {
            p pVarF = (p) dVar.o(dVar.f2478f - 1);
            if ((pVarF.f3692g & 1024) == 0) {
                AbstractC0807f.b(dVar, pVarF);
            } else {
                while (pVarF != null) {
                    if ((pVarF.f3691f & 1024) != 0) {
                        L.d dVar2 = null;
                        while (pVarF != null) {
                            if (pVarF instanceof t) {
                                t tVar2 = (t) pVarF;
                                int i5 = i4 + 1;
                                if (objArrCopyOf.length < i5) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i5, objArrCopyOf.length * 2));
                                    l.d("copyOf(this, newSize)", objArrCopyOf);
                                }
                                objArrCopyOf[i4] = tVar2;
                                i4 = i5;
                            } else if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                int i6 = 0;
                                for (p pVar3 = ((AbstractC0815n) pVarF).f11357r; pVar3 != null; pVar3 = pVar3.f3694i) {
                                    if ((pVar3.f3691f & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            pVarF = pVar3;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new L.d(new p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar2.c(pVarF);
                                                pVarF = null;
                                            }
                                            dVar2.c(pVar3);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            pVarF = AbstractC0807f.f(dVar2);
                        }
                        break;
                    }
                    pVarF = pVarF.f3694i;
                }
            }
        }
        v vVar = v.f5599d;
        l.e("<this>", objArrCopyOf);
        Arrays.sort(objArrCopyOf, 0, i4, vVar);
        if (i4 > 0) {
            int i7 = i4 - 1;
            do {
                t tVar3 = (t) objArrCopyOf[i7];
                if (t(tVar3) && a(tVar3, hVar)) {
                    return true;
                }
                i7--;
            } while (i7 >= 0);
        }
        return false;
    }

    public static final boolean z(t tVar, S.h hVar) {
        Object[] objArrCopyOf = new t[16];
        p pVar = tVar.f3689d;
        if (!pVar.f3701p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        L.d dVar = new L.d(new p[16]);
        p pVar2 = pVar.f3694i;
        if (pVar2 == null) {
            AbstractC0807f.b(dVar, pVar);
        } else {
            dVar.c(pVar2);
        }
        int i4 = 0;
        while (dVar.m()) {
            p pVarF = (p) dVar.o(dVar.f2478f - 1);
            if ((pVarF.f3692g & 1024) == 0) {
                AbstractC0807f.b(dVar, pVarF);
            } else {
                while (pVarF != null) {
                    if ((pVarF.f3691f & 1024) != 0) {
                        L.d dVar2 = null;
                        while (pVarF != null) {
                            if (pVarF instanceof t) {
                                t tVar2 = (t) pVarF;
                                int i5 = i4 + 1;
                                if (objArrCopyOf.length < i5) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i5, objArrCopyOf.length * 2));
                                    l.d("copyOf(this, newSize)", objArrCopyOf);
                                }
                                objArrCopyOf[i4] = tVar2;
                                i4 = i5;
                            } else if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                int i6 = 0;
                                for (p pVar3 = ((AbstractC0815n) pVarF).f11357r; pVar3 != null; pVar3 = pVar3.f3694i) {
                                    if ((pVar3.f3691f & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            pVarF = pVar3;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new L.d(new p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar2.c(pVarF);
                                                pVarF = null;
                                            }
                                            dVar2.c(pVar3);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            pVarF = AbstractC0807f.f(dVar2);
                        }
                        break;
                    }
                    pVarF = pVarF.f3694i;
                }
            }
        }
        v vVar = v.f5599d;
        l.e("<this>", objArrCopyOf);
        Arrays.sort(objArrCopyOf, 0, i4, vVar);
        if (i4 <= 0) {
            return false;
        }
        int i7 = 0;
        do {
            t tVar3 = (t) objArrCopyOf[i7];
            if (t(tVar3) && k(tVar3, hVar)) {
                return true;
            }
            i7++;
        } while (i7 < i4);
        return false;
    }
}
