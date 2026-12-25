package p077u0;

import B0.i;
import B0.t;
import E2.l;
import J.C0134t;
import P0.k;
import V.o;
import V.p;
import Z.b;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import p001a0.c;
import p001a0.n;
import p001a0.q;
import p001a0.s;
import p013d1.r;
import p054o0.j;
import p064q2.e;
import p064q2.y;
import p069s0.C0762k;
import p069s0.C0768q;
import p069s0.G;
import p069s0.I;
import p069s0.InterfaceC0769s;
import p069s0.J;
import p072t.T;
import p073t0.a;
import p073t0.d;
import p073t0.f;
import p073t0.g;
import p080v.C0843d;
import p081v0.C0897t;
import p090y.H0;

/* JADX INFO: renamed from: u0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0804c extends p implements InterfaceC0823w, InterfaceC0816o, m0, k0, d, f, i0, InterfaceC0822v, InterfaceC0817p, c, n, q, g0, b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public o f11305q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public a f11306r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public HashSet f11307s;

    @Override // V.p
    public final void A0() {
        I0(true);
    }

    @Override // p077u0.m0
    public final void B(i iVar) {
        o oVar = this.f11305q;
        l.c("null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier", oVar);
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) oVar;
        i iVar2 = new i();
        iVar2.f285e = appendedSemanticsElement.f5878a;
        appendedSemanticsElement.f5879b.invoke(iVar2);
        l.c("null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration", iVar);
        if (iVar2.f285e) {
            iVar.f285e = true;
        }
        if (iVar2.f286f) {
            iVar.f286f = true;
        }
        for (Map.Entry entry : iVar2.f284d.entrySet()) {
            t tVar = (t) entry.getKey();
            Object value = entry.getValue();
            LinkedHashMap linkedHashMap = iVar.f284d;
            if (!linkedHashMap.containsKey(tVar)) {
                linkedHashMap.put(tVar, value);
            } else if (value instanceof B0.a) {
                Object obj = linkedHashMap.get(tVar);
                l.c("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>", obj);
                B0.a aVar = (B0.a) obj;
                String str = aVar.f244a;
                if (str == null) {
                    str = ((B0.a) value).f244a;
                }
                e eVar = aVar.f245b;
                if (eVar == null) {
                    eVar = ((B0.a) value).f245b;
                }
                linkedHashMap.put(tVar, new B0.a(str, eVar));
            }
        }
    }

    @Override // V.p
    public final void B0() {
        J0();
    }

    @Override // p077u0.g0
    public final boolean F() {
        return this.f3701p;
    }

    @Override // p077u0.InterfaceC0823w
    public final int H(N n4, G g4, int i4) {
        o oVar = this.f11305q;
        l.c("null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier", oVar);
        return ((InterfaceC0769s) oVar).e(new C0768q(n4, n4.getLayoutDirection()), new C0762k(g4, 2, 2, 1), p3.l.e(i4, 0, 13)).d();
    }

    public final void I0(boolean z3) {
        if (!this.f3701p) {
            r.r("initializeModifier called on unattached node");
            throw null;
        }
        o oVar = this.f11305q;
        if ((this.f3691f & 32) != 0) {
            if (oVar instanceof T) {
                C0803b c0803b = new C0803b(this, 0);
                L.d dVar = ((C0897t) AbstractC0807f.w(this)).f12068s0;
                if (!dVar.i(c0803b)) {
                    dVar.c(c0803b);
                }
            }
            if (oVar instanceof p073t0.e) {
                p073t0.e eVar = (p073t0.e) oVar;
                a aVar = this.f11306r;
                if (aVar == null || !aVar.e(eVar.getKey())) {
                    a aVar2 = new a();
                    aVar2.f10940a = eVar;
                    this.f11306r = aVar2;
                    if (AbstractC0807f.d(this)) {
                        p073t0.c modifierLocalManager = ((C0897t) AbstractC0807f.w(this)).getModifierLocalManager();
                        g key = eVar.getKey();
                        modifierLocalManager.f10943b.c(this);
                        modifierLocalManager.f10944c.c(key);
                        modifierLocalManager.a();
                    }
                } else {
                    aVar.f10940a = eVar;
                    p073t0.c modifierLocalManager2 = ((C0897t) AbstractC0807f.w(this)).getModifierLocalManager();
                    g key2 = eVar.getKey();
                    modifierLocalManager2.f10943b.c(this);
                    modifierLocalManager2.f10944c.c(key2);
                    modifierLocalManager2.a();
                }
            }
        }
        if ((this.f3691f & 4) != 0 && !z3) {
            AbstractC0807f.t(this, 2).b1();
        }
        if ((this.f3691f & 2) != 0) {
            if (AbstractC0807f.d(this)) {
                Z z4 = this.f3696k;
                l.b(z4);
                ((C0825y) z4).s1(this);
                e0 e0Var = z4.f11289G;
                if (e0Var != null) {
                    e0Var.invalidate();
                }
            }
            if (!z3) {
                AbstractC0807f.t(this, 2).b1();
                AbstractC0807f.v(this).A();
            }
        }
        if (oVar instanceof p076u.r) {
            ((p076u.r) oVar).f11073a.f11098k = AbstractC0807f.v(this);
        }
        if ((this.f3691f & 256) != 0 && (oVar instanceof C0843d) && AbstractC0807f.d(this)) {
            AbstractC0807f.v(this).A();
        }
        if ((this.f3691f & 8) != 0) {
            ((C0897t) AbstractC0807f.w(this)).B();
        }
    }

    public final void J0() {
        if (!this.f3701p) {
            r.r("unInitializeModifier called on unattached node");
            throw null;
        }
        o oVar = this.f11305q;
        if ((this.f3691f & 32) != 0) {
            if (oVar instanceof p073t0.e) {
                p073t0.c modifierLocalManager = ((C0897t) AbstractC0807f.w(this)).getModifierLocalManager();
                g key = ((p073t0.e) oVar).getKey();
                modifierLocalManager.f10945d.c(AbstractC0807f.v(this));
                modifierLocalManager.f10946e.c(key);
                modifierLocalManager.a();
            }
            if (oVar instanceof T) {
                ((T) oVar).f(AbstractC0807f.f11326a);
            }
        }
        if ((this.f3691f & 8) != 0) {
            ((C0897t) AbstractC0807f.w(this)).B();
        }
    }

    @Override // p077u0.InterfaceC0822v
    public final void K(p069s0.r rVar) {
    }

    public final void K0() {
        if (this.f3701p) {
            this.f11307s.clear();
            ((C0897t) AbstractC0807f.w(this)).getSnapshotObserver().a(this, C0806e.f11312f, new C0803b(this, 1));
        }
    }

    @Override // p077u0.InterfaceC0823w
    public final int V(N n4, G g4, int i4) {
        o oVar = this.f11305q;
        l.c("null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier", oVar);
        return ((InterfaceC0769s) oVar).e(new C0768q(n4, n4.getLayoutDirection()), new C0762k(g4, 1, 2, 1), p3.l.e(i4, 0, 13)).d();
    }

    @Override // p077u0.k0
    public final boolean X() {
        l.c("null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier", this.f11305q);
        throw new ClassCastException();
    }

    @Override // p001a0.c
    public final void Y(s sVar) {
        r.r("onFocusEvent called on wrong node");
        throw null;
    }

    @Override // Z.b
    public final P0.b a() {
        return AbstractC0807f.v(this).f11143t;
    }

    @Override // Z.b
    public final long b() {
        return p3.d.R(AbstractC0807f.t(this, 128).f10626f);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x006f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:64:0x007e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:66:0x002a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:68:0x002a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:71:0x0078 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [D2.a, E2.m] */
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
    @Override // p073t0.d, p073t0.f
    public final Object c(g gVar) {
        C0134t c0134t;
        this.f11307s.add(gVar);
        p pVar = this.f3689d;
        if (!pVar.f3701p) {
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

    @Override // p077u0.InterfaceC0816o
    public final void d(F f4) {
        o oVar = this.f11305q;
        l.c("null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier", oVar);
        ((Z.f) oVar).d(f4);
    }

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        o oVar = this.f11305q;
        l.c("null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier", oVar);
        return ((InterfaceC0769s) oVar).e(j4, g4, j5);
    }

    @Override // p077u0.k0
    public final void f0() {
        l.c("null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier", this.f11305q);
        throw new ClassCastException();
    }

    @Override // Z.b
    public final k getLayoutDirection() {
        return AbstractC0807f.v(this).f11144u;
    }

    @Override // p077u0.InterfaceC0817p
    public final void h(Z z3) {
        o oVar = this.f11305q;
        l.c("null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier", oVar);
        C0843d c0843d = (C0843d) oVar;
        if (c0843d.f11601a) {
            return;
        }
        c0843d.f11601a = true;
        p079u2.k kVar = c0843d.f11602b;
        if (kVar != null) {
            kVar.resumeWith(y.f10150a);
        }
        c0843d.f11602b = null;
    }

    @Override // p073t0.d
    public final r i() {
        a aVar = this.f11306r;
        return aVar != null ? aVar : p073t0.b.f10941a;
    }

    @Override // p077u0.InterfaceC0823w
    public final int k0(N n4, G g4, int i4) {
        o oVar = this.f11305q;
        l.c("null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier", oVar);
        return ((InterfaceC0769s) oVar).e(new C0768q(n4, n4.getLayoutDirection()), new C0762k(g4, 2, 1, 1), p3.l.e(0, i4, 7)).k();
    }

    @Override // p077u0.i0
    public final Object m0(Object obj) {
        o oVar = this.f11305q;
        l.c("null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier", oVar);
        return (H0) oVar;
    }

    @Override // p077u0.InterfaceC0816o
    public final void n0() {
        AbstractC0807f.n(this);
    }

    @Override // p077u0.k0
    public final boolean q0() {
        l.c("null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier", this.f11305q);
        throw new ClassCastException();
    }

    @Override // p077u0.k0
    public final void t0(p054o0.i iVar, j jVar, long j4) {
        l.c("null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier", this.f11305q);
        throw new ClassCastException();
    }

    public final String toString() {
        return this.f11305q.toString();
    }

    @Override // p077u0.InterfaceC0823w
    public final int u(N n4, G g4, int i4) {
        o oVar = this.f11305q;
        l.c("null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier", oVar);
        return ((InterfaceC0769s) oVar).e(new C0768q(n4, n4.getLayoutDirection()), new C0762k(g4, 1, 1, 1), p3.l.e(0, i4, 7)).k();
    }

    @Override // p077u0.InterfaceC0822v
    public final void v(long j4) {
    }

    @Override // p001a0.n
    public final void z(p001a0.k kVar) {
        r.r("applyFocusProperties called on wrong node");
        throw null;
    }
}
