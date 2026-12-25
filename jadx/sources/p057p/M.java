package p057p;

import B0.a;
import B0.h;
import C.c0;
import E2.l;
import E2.w;
import L2.e;
import Q2.AbstractC0180y;
import p001a0.c;
import p001a0.q;
import p001a0.s;
import p001a0.t;
import p068s.d;
import p068s.i;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.InterfaceC0817p;
import p077u0.Z;
import p077u0.m0;
import p080v.A;

/* JADX INFO: loaded from: classes.dex */
public final class M extends AbstractC0815n implements c, m0, InterfaceC0817p, q {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public s f9784s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final J f9785t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final N f9786u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final O f9787v;

    public M(i iVar) {
        J j4 = new J();
        j4.f9778q = iVar;
        I0(j4);
        this.f9785t = j4;
        N n4 = new N();
        I0(n4);
        this.f9786u = n4;
        O o4 = new O();
        I0(o4);
        this.f9787v = o4;
        I0(new t());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000d  */
    @Override // p077u0.m0
    public final void B(B0.i iVar) {
        boolean z3;
        s sVar = this.f9784s;
        int i4 = 0;
        if (sVar != null) {
            z3 = sVar.a();
        }
        e[] eVarArr = B0.s.f344a;
        B0.t tVar = B0.q.f327k;
        e eVar = B0.s.f344a[4];
        tVar.a(iVar, Boolean.valueOf(z3));
        iVar.g(h.f278u, new a(null, new K(i4, this)));
    }

    public final void L0(i iVar) {
        d dVar;
        J j4 = this.f9785t;
        if (l.a(j4.f9778q, iVar)) {
            return;
        }
        i iVar2 = j4.f9778q;
        if (iVar2 != null && (dVar = j4.f9779r) != null) {
            iVar2.b(new p068s.e(dVar));
        }
        j4.f9779r = null;
        j4.f9778q = iVar;
    }

    @Override // p001a0.c
    public final void Y(s sVar) {
        P pI0;
        if (l.a(this.f9784s, sVar)) {
            return;
        }
        boolean zA = sVar.a();
        A a3 = null;
        if (zA) {
            AbstractC0180y.q(w0(), null, null, new L(this, null), 3);
        }
        if (this.f3701p) {
            AbstractC0807f.p(this);
        }
        J j4 = this.f9785t;
        i iVar = j4.f9778q;
        if (iVar != null) {
            if (zA) {
                d dVar = j4.f9779r;
                if (dVar != null) {
                    j4.I0(iVar, new p068s.e(dVar));
                    j4.f9779r = null;
                }
                d dVar2 = new d();
                j4.I0(iVar, dVar2);
                j4.f9779r = dVar2;
            } else {
                d dVar3 = j4.f9779r;
                if (dVar3 != null) {
                    j4.I0(iVar, new p068s.e(dVar3));
                    j4.f9779r = null;
                }
            }
        }
        O o4 = this.f9787v;
        if (zA != o4.f9791q) {
            if (zA) {
                Z z3 = o4.f9792r;
                if (z3 != null && z3.V0().f3701p && (pI0 = o4.I0()) != null) {
                    pI0.I0(o4.f9792r);
                }
            } else {
                P pI1 = o4.I0();
                if (pI1 != null) {
                    pI1.I0(null);
                }
            }
            o4.f9791q = zA;
        }
        N n4 = this.f9786u;
        if (zA) {
            n4.getClass();
            w wVar = new w();
            AbstractC0807f.s(n4, new c0(wVar, n4, 6));
            A a4 = (A) wVar.f881d;
            if (a4 != null) {
                a4.a();
                a3 = a4;
            }
            n4.f9788q = a3;
        } else {
            A a5 = n4.f9788q;
            if (a5 != null) {
                a5.b();
            }
            n4.f9788q = null;
        }
        n4.f9789r = zA;
        this.f9784s = sVar;
    }

    @Override // p077u0.InterfaceC0817p
    public final void h(Z z3) {
        this.f9787v.h(z3);
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
