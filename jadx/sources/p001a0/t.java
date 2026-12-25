package p001a0;

import B1.c;
import C.S;
import C.c0;
import E2.l;
import E2.w;
import J.C0134t;
import V.p;
import androidx.compose.ui.focus.b;
import p013d1.r;
import p041l.A;
import p073t0.d;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.D;
import p077u0.InterfaceC0813l;
import p077u0.Z;
import p077u0.b0;
import p077u0.n0;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final class t extends p implements InterfaceC0813l, b0, d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5594q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5595r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public s f5596s;

    public static final boolean K0(t tVar) {
        p pVar = tVar.f3689d;
        if (!pVar.f3701p) {
            r.r("visitSubtreeIf called on an unattached node");
            throw null;
        }
        L.d dVar = new L.d(new p[16]);
        p pVar2 = pVar.f3694i;
        if (pVar2 == null) {
            AbstractC0807f.b(dVar, pVar);
        } else {
            dVar.c(pVar2);
        }
        while (dVar.m()) {
            p pVar3 = (p) dVar.o(dVar.f2478f - 1);
            if ((pVar3.f3692g & 1024) != 0) {
                for (p pVar4 = pVar3; pVar4 != null; pVar4 = pVar4.f3694i) {
                    if ((pVar4.f3691f & 1024) != 0) {
                        L.d dVar2 = null;
                        p pVarF = pVar4;
                        while (pVarF != null) {
                            if (pVarF instanceof t) {
                                t tVar2 = (t) pVarF;
                                if (tVar2.f5596s != null) {
                                    int iOrdinal = tVar2.J0().ordinal();
                                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                        return true;
                                    }
                                    if (iOrdinal == 3) {
                                        return false;
                                    }
                                    throw new c();
                                }
                            } else if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                int i4 = 0;
                                for (p pVar5 = ((AbstractC0815n) pVarF).f11357r; pVar5 != null; pVar5 = pVar5.f3694i) {
                                    if ((pVar5.f3691f & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            pVarF = pVar5;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new L.d(new p[16]);
                                            }
                                            if (pVarF != null) {
                                                dVar2.c(pVarF);
                                                pVarF = null;
                                            }
                                            dVar2.c(pVar5);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            pVarF = AbstractC0807f.f(dVar2);
                        }
                    }
                }
            }
            AbstractC0807f.b(dVar, pVar3);
        }
        return false;
    }

    public static final boolean L0(t tVar) {
        C0134t c0134t;
        p pVar = tVar.f3689d;
        if (!pVar.f3701p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        p pVar2 = pVar.f3693h;
        D dV = AbstractC0807f.v(tVar);
        while (dV != null) {
            if ((((p) dV.f11148y.f2110f).f3692g & 1024) != 0) {
                while (pVar2 != null) {
                    if ((pVar2.f3691f & 1024) != 0) {
                        p pVarF = pVar2;
                        L.d dVar = null;
                        while (pVarF != null) {
                            if (pVarF instanceof t) {
                                t tVar2 = (t) pVarF;
                                if (tVar2.f5596s != null) {
                                    int iOrdinal = tVar2.J0().ordinal();
                                    if (iOrdinal == 0) {
                                        return false;
                                    }
                                    if (iOrdinal == 1) {
                                        return true;
                                    }
                                    if (iOrdinal == 2 || iOrdinal == 3) {
                                        return false;
                                    }
                                    throw new c();
                                }
                            } else if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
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
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    @Override // V.p
    public final void B0() {
        int iOrdinal = J0().ordinal();
        if (iOrdinal == 0) {
            ((b) ((C0897t) AbstractC0807f.w(this)).getFocusOwner()).a(true, 8, false);
            d.q(this);
        } else if (iOrdinal == 1) {
            S sF = d.F(this);
            try {
                if (sF.f403b) {
                    S.a(sF);
                }
                sF.f403b = true;
                N0(s.f5592f);
                S.b(sF);
            } catch (Throwable th) {
                S.b(sF);
                throw th;
            }
        } else if (iOrdinal == 2) {
            ((b) ((C0897t) AbstractC0807f.w(this)).getFocusOwner()).a(true, 8, false);
            d.q(this);
        }
        this.f5596s = null;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:35:0x0087 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:66:0x0096 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:68:0x0052 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x0052 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:73:0x0090 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [V.p] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [V.p] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [L.d] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final l I0() {
        C0134t c0134t;
        l lVar = new l();
        lVar.f5574a = true;
        p pVar = p.f5586b;
        lVar.f5575b = pVar;
        lVar.f5576c = pVar;
        lVar.f5577d = pVar;
        lVar.f5578e = pVar;
        lVar.f5579f = pVar;
        lVar.f5580g = pVar;
        lVar.f5581h = pVar;
        lVar.f5582i = pVar;
        lVar.f5583j = i.f5567g;
        lVar.f5584k = i.f5568h;
        p pVar2 = this.f3689d;
        if (!pVar2.f3701p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        D dV = AbstractC0807f.v(this);
        p pVar3 = pVar2;
        loop0: while (dV != null) {
            if ((((p) dV.f11148y.f2110f).f3692g & 3072) != 0) {
                while (pVar3 != null) {
                    int i4 = pVar3.f3691f;
                    if ((i4 & 3072) != 0) {
                        if (pVar3 != pVar2 && (i4 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i4 & 2048) != 0) {
                            ?? F3 = pVar3;
                            ?? dVar = 0;
                            while (F3 != 0) {
                                if (F3 instanceof n) {
                                    ((n) F3).z(lVar);
                                } else if ((F3.f3691f & 2048) != 0 && (F3 instanceof AbstractC0815n)) {
                                    p pVar4 = ((AbstractC0815n) F3).f11357r;
                                    int i5 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar4 != null) {
                                        if ((pVar4.f3691f & 2048) != 0) {
                                            i5++;
                                            dVar = dVar;
                                            if (i5 == 1) {
                                                F3 = pVar4;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new L.d(new p[16]);
                                                }
                                                if (F3 != 0) {
                                                    dVar.c(F3);
                                                    F3 = 0;
                                                }
                                                dVar.c(pVar4);
                                            }
                                        }
                                        pVar4 = pVar4.f3694i;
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
                    pVar3 = pVar3.f3693h;
                }
            }
            dV = dV.s();
            pVar3 = (dV == null || (c0134t = dV.f11148y) == null) ? null : (n0) c0134t.f2109e;
        }
        return lVar;
    }

    public final s J0() {
        s sVar;
        D d4;
        C0897t c0897t;
        h focusOwner;
        Z z3 = this.f3689d.f3696k;
        S s3 = (z3 == null || (d4 = z3.f11290o) == null || (c0897t = d4.f11135l) == null || (focusOwner = c0897t.getFocusOwner()) == null) ? null : ((b) focusOwner).f5838h;
        if (s3 != null && (sVar = (s) ((A) s3.f404c).e(this)) != null) {
            return sVar;
        }
        s sVar2 = this.f5596s;
        return sVar2 == null ? s.f5592f : sVar2;
    }

    @Override // p077u0.b0
    public final void M() {
        s sVarJ0 = J0();
        M0();
        if (sVarJ0 != J0()) {
            d.A(this);
        }
    }

    public final void M0() {
        s sVar = this.f5596s;
        if (sVar == null) {
            if (sVar != null) {
                throw new IllegalStateException("Re-initializing focus target node.");
            }
            S sF = d.F(this);
            try {
                if (sF.f403b) {
                    S.a(sF);
                }
                sF.f403b = true;
                N0((L0(this) && K0(this)) ? s.f5591e : s.f5592f);
                S.b(sF);
            } catch (Throwable th) {
                S.b(sF);
                throw th;
            }
        }
        int iOrdinal = J0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            w wVar = new w();
            AbstractC0807f.s(this, new c0(wVar, this, 3));
            Object obj = wVar.f881d;
            if (obj == null) {
                l.i("focusProperties");
                throw null;
            }
            if (((k) obj).a()) {
                return;
            }
            ((b) ((C0897t) AbstractC0807f.w(this)).getFocusOwner()).a(true, 8, true);
        }
    }

    public final void N0(s sVar) {
        ((A) d.F(this).f404c).i(this, sVar);
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
