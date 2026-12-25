package G;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.E0;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import K.C0153a;
import K.C0154b;
import p065r.C0727n0;
import p065r.C0735s;
import p069s0.C0771u;
import p069s0.a0;
import p072t.C0795t;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p080v.C0859u;

/* JADX INFO: renamed from: G.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0079o extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1234g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0079o(R.a aVar, C0795t c0795t) {
        super(2);
        this.f1232e = 4;
        this.f1234g = aVar;
        this.f1233f = c0795t;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1232e) {
            case 0:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    M.a(((N) this.f1233f).f1125j, (R.a) this.f1234g, c0127p, 0);
                }
                return p064q2.y.f10150a;
            case 1:
                C0127p c0127p2 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    V.q qVarA = B0.j.a(V.n.f3688a, S0.e.f3095h);
                    S0.t tVar = (S0.t) this.f1233f;
                    boolean zI = c0127p2.i(tVar);
                    Object objL = c0127p2.L();
                    if (zI || objL == C0119l.f2024a) {
                        objL = new S0.g(tVar, 1);
                        c0127p2.f0(objL);
                    }
                    V.q qVarP = p3.l.p(androidx.compose.ui.layout.a.c(qVarA, (D2.c) objL), tVar.getCanCalculatePosition() ? 1.0f : 0.0f);
                    R.a aVarB = R.f.b(606497925, new C0067c((InterfaceC0102c0) this.f1234g, 1), c0127p2);
                    S0.j jVar = S0.j.f3113a;
                    int i4 = c0127p2.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p2.n();
                    V.q qVarD = V.a.d(c0127p2, qVarP);
                    InterfaceC0812k.f11355c.getClass();
                    C0810i c0810i = C0811j.f11347b;
                    c0127p2.Z();
                    if (c0127p2.f2058O) {
                        c0127p2.m(c0810i);
                    } else {
                        c0127p2.i0();
                    }
                    C0103d.V(C0811j.f11351f, c0127p2, jVar);
                    C0103d.V(C0811j.f11350e, c0127p2, interfaceC0124n0N);
                    C0809h c0809h = C0811j.f11352g;
                    if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i4))) {
                        p046m0.a.h(i4, c0127p2, i4, c0809h);
                    }
                    C0103d.V(C0811j.f11349d, c0127p2, qVarD);
                    aVarB.invoke(c0127p2, 6);
                    c0127p2.q(true);
                }
                return p064q2.y.f10150a;
            case 2:
                long j4 = ((p005b0.c) obj2).f7060a;
                p013d1.L.b((p058p0.c) this.f1233f, (p054o0.s) obj);
                S2.e eVar = ((C0727n0) this.f1234g).f10461w;
                if (eVar != null) {
                    eVar.l(new C0735s(j4));
                }
                return p064q2.y.f10150a;
            case 3:
                C0127p c0127p3 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    Boolean bool = (Boolean) ((C0771u) this.f1233f).f10677f.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    c0127p3.Y(bool);
                    boolean zH = c0127p3.h(zBooleanValue);
                    c0127p3.V(-869707859);
                    if (zBooleanValue) {
                        ((D2.e) this.f1234g).invoke(c0127p3, 0);
                    } else {
                        if (!(c0127p3.f2070k == 0)) {
                            C0103d.y("No nodes can be emitted before calling dactivateToEndGroup");
                            throw null;
                        }
                        if (!c0127p3.f2058O) {
                            if (zH) {
                                E0 e4 = c0127p3.f2049F;
                                int i5 = e4.f1853g;
                                int i6 = e4.f1854h;
                                C0154b c0154b = c0127p3.f2055L;
                                c0154b.getClass();
                                c0154b.d(false);
                                C0153a c0153a = c0154b.f2342b;
                                c0153a.getClass();
                                c0153a.f2340p.i0(K.f.f2357c);
                                C0103d.t(c0127p3.f2077r, i5, i6);
                                c0127p3.f2049F.m();
                            } else {
                                c0127p3.P();
                            }
                        }
                    }
                    c0127p3.q(false);
                    if (c0127p3.f2083x && c0127p3.f2049F.f1855i == c0127p3.f2084y) {
                        c0127p3.f2084y = -1;
                        c0127p3.f2083x = false;
                    }
                    c0127p3.q(false);
                }
                return p064q2.y.f10150a;
            case 4:
                C0127p c0127p4 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p4.C()) {
                    c0127p4.Q();
                } else {
                    ((R.a) this.f1234g).b((C0795t) this.f1233f, c0127p4, 0);
                }
                return p064q2.y.f10150a;
            case 5:
                a0 a0Var = (a0) obj;
                long j5 = ((P0.a) obj2).f2755a;
                return ((p069s0.H) this.f1233f).e(a0Var, a0Var.m(p064q2.y.f10150a, new R.a(-1945019079, true, new C0079o((R.a) this.f1234g, new C0795t(a0Var, j5)))), j5);
            case 6:
                C0127p c0127p5 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p5.C()) {
                    c0127p5.Q();
                } else {
                    p080v.v vVar = (p080v.v) this.f1233f;
                    p076u.i iVar = (p076u.i) vVar.f11660b.a();
                    C0859u c0859u = (C0859u) this.f1234g;
                    int iB = c0859u.f11656c;
                    int iC = iVar.c();
                    Object obj3 = c0859u.f11654a;
                    if ((iB >= iC || !iVar.d(iB).equals(obj3)) && (iB = iVar.f10986d.b(obj3)) != -1) {
                        c0859u.f11656c = iB;
                    }
                    int i7 = iB;
                    if (i7 != -1) {
                        c0127p5.V(-660479623);
                        p067r2.x.b(iVar, vVar.f11659a, i7, obj3, c0127p5, 0);
                        c0127p5.q(false);
                    } else {
                        c0127p5.V(-660272047);
                        c0127p5.q(false);
                    }
                    boolean zI2 = c0127p5.i(c0859u);
                    Object objL2 = c0127p5.L();
                    if (zI2 || objL2 == C0119l.f2024a) {
                        objL2 = new p069s0.A(3, c0859u);
                        c0127p5.f0(objL2);
                    }
                    C0103d.c(obj3, (D2.c) objL2, c0127p5);
                }
                return p064q2.y.f10150a;
            case 7:
                return (p069s0.I) ((D2.e) this.f1234g).invoke(new p080v.y((p080v.v) this.f1233f, (a0) obj), new P0.a(((P0.a) obj2).f2755a));
            default:
                C0127p c0127p6 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p6.C()) {
                    c0127p6.Q();
                } else {
                    c0127p6.V(-796080049);
                    S.i iVar2 = (S.i) p3.l.Z(new Object[0], S.i.f3071d, S.j.f3075f, c0127p6, 3072, 4);
                    iVar2.f3074c = (S.k) c0127p6.l(S.m.f3081a);
                    c0127p6.q(false);
                    p080v.N n4 = (p080v.N) this.f1233f;
                    n4.f11567b.setValue(iVar2);
                    ((R.a) this.f1234g).b(n4, c0127p6, 0);
                }
                return p064q2.y.f10150a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0079o(Object obj, Object obj2, int i4) {
        super(2);
        this.f1232e = i4;
        this.f1233f = obj;
        this.f1234g = obj2;
    }
}
