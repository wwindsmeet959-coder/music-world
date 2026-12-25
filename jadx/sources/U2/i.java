package U2;

import Q2.AbstractC0180y;
import Q2.C0173q;
import T2.C0190d;
import T2.InterfaceC0192f;
import T2.InterfaceC0193g;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InterfaceC0192f f3621g;

    public i(int i4, S2.a aVar, InterfaceC0192f interfaceC0192f, p079u2.i iVar) {
        super(iVar, i4, aVar);
        this.f3621g = interfaceC0192f;
    }

    @Override // U2.g
    public final Object a(S2.r rVar, f fVar) {
        Object objD = d(new x(rVar), fVar);
        return objD == p083v2.a.f12117d ? objD : p064q2.y.f10150a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // U2.g, T2.InterfaceC0192f
    public final Object collect(InterfaceC0193g interfaceC0193g, p079u2.d dVar) {
        Object objCollect;
        p064q2.y yVar = p064q2.y.f10150a;
        int i4 = this.f3616e;
        p083v2.a aVar = p083v2.a.f12117d;
        if (i4 == -3) {
            p079u2.i context = dVar.getContext();
            Boolean bool = Boolean.FALSE;
            C0173q c0173q = new C0173q(0);
            p079u2.i iVar = this.f3615d;
            p079u2.i iVarZ = !((Boolean) iVar.A(bool, c0173q)).booleanValue() ? context.z(iVar) : AbstractC0180y.h(context, iVar, false);
            if (E2.l.a(iVarZ, context)) {
                objCollect = d(interfaceC0193g, dVar);
                if (objCollect != aVar) {
                    return yVar;
                }
            } else {
                p079u2.e eVar = p079u2.e.f11433d;
                if (E2.l.a(iVarZ.f(eVar), context.f(eVar))) {
                    p079u2.i context2 = dVar.getContext();
                    if (!(interfaceC0193g instanceof x) && !(interfaceC0193g instanceof s)) {
                        interfaceC0193g = new C0190d(interfaceC0193g, context2);
                    }
                    objCollect = c.a(iVarZ, interfaceC0193g, V2.a.m(iVarZ), new h(this, null), dVar);
                    if (objCollect != aVar) {
                        return yVar;
                    }
                } else {
                    objCollect = super.collect(interfaceC0193g, dVar);
                    if (objCollect != aVar) {
                        return yVar;
                    }
                }
            }
        } else {
            objCollect = super.collect(interfaceC0193g, dVar);
            if (objCollect != aVar) {
                return yVar;
            }
        }
        return objCollect;
    }

    public abstract Object d(InterfaceC0193g interfaceC0193g, p079u2.d dVar);

    @Override // U2.g
    public final String toString() {
        return this.f3621g + " -> " + super.toString();
    }
}
