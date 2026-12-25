package p057p;

import A.z;
import B0.h;
import B0.i;
import B0.s;
import D2.a;
import L2.e;
import Q2.AbstractC0180y;
import p054o0.C;
import p064q2.y;
import p065r.O;
import p065r.T0;
import p065r.V0;

/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC0684j {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public String f9730K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public a f9731L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public a f9732M;

    @Override // p057p.AbstractC0684j
    public final void L0(i iVar) {
        if (this.f9731L != null) {
            String str = this.f9730K;
            z zVar = new z(29, this);
            e[] eVarArr = s.f344a;
            iVar.g(h.f260c, new B0.a(str, zVar));
        }
    }

    @Override // p057p.AbstractC0684j
    public final Object M0(C c4, C0683i c0683i) {
        boolean z3 = this.f9888w;
        C0699z c0699z = (!z3 || this.f9732M == null) ? null : new C0699z(this, 0);
        C0699z c0699z2 = (!z3 || this.f9731L == null) ? null : new C0699z(this, 1);
        C0695v c0695v = new C0695v(this, null, 1);
        C0699z c0699z3 = new C0699z(this, 2);
        O o4 = V0.f10340a;
        Object objE = AbstractC0180y.e(new T0(c4, c0695v, c0699z2, c0699z, c0699z3, null), c0683i);
        p083v2.a aVar = p083v2.a.f12117d;
        y yVar = y.f10150a;
        if (objE != aVar) {
            objE = yVar;
        }
        return objE == aVar ? objE : yVar;
    }
}
