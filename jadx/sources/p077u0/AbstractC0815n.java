package p077u0;

import E2.l;
import J.C0134t;
import V.p;
import p013d1.r;
import p041l.x;

/* JADX INFO: renamed from: u0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0815n extends p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f11356q = a0.f(this);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public p f11357r;

    @Override // V.p
    public final void D0() {
        super.D0();
        for (p pVar = this.f11357r; pVar != null; pVar = pVar.f3694i) {
            pVar.D0();
        }
    }

    @Override // V.p
    public final void E0() {
        for (p pVar = this.f11357r; pVar != null; pVar = pVar.f3694i) {
            pVar.E0();
        }
        super.E0();
    }

    @Override // V.p
    public final void F0() {
        super.F0();
        for (p pVar = this.f11357r; pVar != null; pVar = pVar.f3694i) {
            pVar.F0();
        }
    }

    @Override // V.p
    public final void G0(p pVar) {
        this.f3689d = pVar;
        for (p pVar2 = this.f11357r; pVar2 != null; pVar2 = pVar2.f3694i) {
            pVar2.G0(pVar);
        }
    }

    @Override // V.p
    public final void H0(Z z3) {
        this.f3696k = z3;
        for (p pVar = this.f11357r; pVar != null; pVar = pVar.f3694i) {
            pVar.H0(z3);
        }
    }

    public final void I0(InterfaceC0814m interfaceC0814m) {
        p pVar = ((p) interfaceC0814m).f3689d;
        if (pVar != interfaceC0814m) {
            p pVar2 = interfaceC0814m instanceof p ? (p) interfaceC0814m : null;
            p pVar3 = pVar2 != null ? pVar2.f3693h : null;
            if (pVar != this.f3689d || !l.a(pVar3, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
            return;
        }
        if (pVar.f3701p) {
            r.r("Cannot delegate to an already attached node");
            throw null;
        }
        pVar.G0(this.f3689d);
        int i4 = this.f3691f;
        int iG = a0.g(pVar);
        pVar.f3691f = iG;
        int i5 = this.f3691f;
        int i6 = iG & 2;
        if (i6 != 0 && (i5 & 2) != 0 && !(this instanceof InterfaceC0823w)) {
            r.r("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + pVar);
            throw null;
        }
        pVar.f3694i = this.f11357r;
        this.f11357r = pVar;
        pVar.f3693h = this;
        K0(iG | i5, false);
        if (this.f3701p) {
            if (i6 == 0 || (i4 & 2) != 0) {
                H0(this.f3696k);
            } else {
                C0134t c0134t = AbstractC0807f.v(this).f11148y;
                this.f3689d.H0(null);
                c0134t.k();
            }
            pVar.y0();
            pVar.E0();
            a0.a(pVar);
        }
    }

    public final void J0(InterfaceC0814m interfaceC0814m) {
        p pVar = null;
        for (p pVar2 = this.f11357r; pVar2 != null; pVar2 = pVar2.f3694i) {
            if (pVar2 == interfaceC0814m) {
                boolean z3 = pVar2.f3701p;
                if (z3) {
                    x xVar = a0.f11302a;
                    if (!z3) {
                        r.r("autoInvalidateRemovedNode called on unattached node");
                        throw null;
                    }
                    a0.b(pVar2, -1, 2);
                    pVar2.F0();
                    pVar2.z0();
                }
                pVar2.G0(pVar2);
                pVar2.f3692g = 0;
                if (pVar == null) {
                    this.f11357r = pVar2.f3694i;
                } else {
                    pVar.f3694i = pVar2.f3694i;
                }
                pVar2.f3694i = null;
                pVar2.f3693h = null;
                int i4 = this.f3691f;
                int iG = a0.g(this);
                K0(iG, true);
                if (this.f3701p && (i4 & 2) != 0 && (iG & 2) == 0) {
                    C0134t c0134t = AbstractC0807f.v(this).f11148y;
                    this.f3689d.H0(null);
                    c0134t.k();
                    return;
                }
                return;
            }
            pVar = pVar2;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC0814m).toString());
    }

    public final void K0(int i4, boolean z3) {
        p pVar;
        int i5 = this.f3691f;
        this.f3691f = i4;
        if (i5 != i4) {
            p pVar2 = this.f3689d;
            if (pVar2 == this) {
                this.f3692g = i4;
            }
            if (this.f3701p) {
                p pVar3 = this;
                while (pVar3 != null) {
                    i4 |= pVar3.f3691f;
                    pVar3.f3691f = i4;
                    if (pVar3 == pVar2) {
                        break;
                    } else {
                        pVar3 = pVar3.f3693h;
                    }
                }
                if (z3 && pVar3 == pVar2) {
                    i4 = a0.g(pVar2);
                    pVar2.f3691f = i4;
                }
                int i6 = i4 | ((pVar3 == null || (pVar = pVar3.f3694i) == null) ? 0 : pVar.f3692g);
                while (pVar3 != null) {
                    i6 |= pVar3.f3691f;
                    pVar3.f3692g = i6;
                    pVar3 = pVar3.f3693h;
                }
            }
        }
    }

    @Override // V.p
    public final void y0() {
        super.y0();
        for (p pVar = this.f11357r; pVar != null; pVar = pVar.f3694i) {
            pVar.H0(this.f3696k);
            if (!pVar.f3701p) {
                pVar.y0();
            }
        }
    }

    @Override // V.p
    public final void z0() {
        for (p pVar = this.f11357r; pVar != null; pVar = pVar.f3694i) {
            pVar.z0();
        }
        super.z0();
    }
}
