package C;

import I0.AbstractC0095l;
import I0.C0096m;
import I0.InterfaceC0094k;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0102c0;
import J.X0;
import p053o.C0654o;
import p072t.C0777a;
import p081v0.AbstractC0871f0;
import p090y.C0;
import p090y.q0;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends E2.m implements D2.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f486f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(int i4, Object obj) {
        super(3);
        this.f485e = i4;
        this.f486f = obj;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01d9  */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        long jF;
        p067r2.u uVar = p067r2.u.f10571d;
        int i4 = 4;
        int i5 = 1;
        J.W w3 = C0119l.f2024a;
        Object obj4 = this.f486f;
        switch (this.f485e) {
            case 0:
                V.q qVar = (V.q) obj;
                C0127p c0127p = (C0127p) obj2;
                ((Number) obj3).intValue();
                c0127p.V(1980580247);
                P0.b bVar = (P0.b) c0127p.l(AbstractC0871f0.f11906f);
                Object objL = c0127p.L();
                if (objL == w3) {
                    objL = C0103d.N(new P0.j(0L), J.W.f1975i);
                    c0127p.f0(objL);
                }
                InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL;
                X x3 = (X) obj4;
                boolean zI = c0127p.i(x3);
                Object objL2 = c0127p.L();
                if (zI || objL2 == w3) {
                    objL2 = new c0(x3, interfaceC0102c0, 0);
                    c0127p.f0(objL2);
                }
                D2.a aVar = (D2.a) objL2;
                boolean zG = c0127p.g(bVar);
                Object objL3 = c0127p.L();
                if (zG || objL3 == w3) {
                    objL3 = new e0(bVar, interfaceC0102c0, i5);
                    c0127p.f0(objL3);
                }
                C0654o c0654o = L.f387a;
                V.q qVarB = V.a.b(qVar, new H(aVar, (D2.c) objL3, 0));
                c0127p.q(false);
                return qVarB;
            case 1:
                p069s0.J j4 = (p069s0.J) obj;
                p069s0.Q qC = ((p069s0.G) obj2).c(((P0.a) obj3).f2755a);
                if (j4.w()) {
                    Boolean bool = (Boolean) ((p053o.h0) obj4).f9349d.getValue();
                    bool.booleanValue();
                    jF = bool.booleanValue() ? p3.d.f(qC.f10624d, qC.f10625e) : 0L;
                }
                return j4.R((int) (jF >> 32), (int) (jF & 4294967295L), uVar, new B.h(qC, 4));
            case 2:
                long j5 = ((p005b0.c) obj3).f7060a;
                ((D2.c) obj4).invoke(new p005b0.c(((p054o0.s) obj2).f9490c));
                return p064q2.y.f10150a;
            case 3:
                C0127p c0127p2 = (C0127p) obj2;
                ((Number) obj3).intValue();
                c0127p2.V(-1415685722);
                C0777a c0777a = (C0777a) obj4;
                boolean zG2 = c0127p2.g(c0777a);
                Object objL4 = c0127p2.L();
                if (zG2 || objL4 == w3) {
                    objL4 = new p072t.T(c0777a);
                    c0127p2.f0(objL4);
                }
                p072t.T t4 = (p072t.T) objL4;
                c0127p2.q(false);
                return t4;
            case 4:
                long j6 = ((P0.a) obj3).f2755a;
                long j7 = ((C0) obj4).f12281f;
                p069s0.Q qC2 = ((p069s0.G) obj2).c(P0.a.a(j6, E1.b.C((int) (j7 >> 32), P0.a.j(j6), P0.a.h(j6)), 0, E1.b.C((int) (4294967295L & j7), P0.a.i(j6), P0.a.g(j6)), 0, 10));
                return ((p069s0.J) obj).R(qC2.f10624d, qC2.f10625e, uVar, new B.h(qC2, 13));
            default:
                C0127p c0127p3 = (C0127p) obj2;
                ((Number) obj3).intValue();
                c0127p3.V(1582736677);
                P0.b bVar2 = (P0.b) c0127p3.l(AbstractC0871f0.f11906f);
                InterfaceC0094k interfaceC0094k = (InterfaceC0094k) c0127p3.l(AbstractC0871f0.f11909i);
                P0.k kVar = (P0.k) c0127p3.l(AbstractC0871f0.f11912l);
                D0.J j8 = (D0.J) obj4;
                boolean zG3 = c0127p3.g(j8) | c0127p3.g(kVar);
                Object objL5 = c0127p3.L();
                if (zG3 || objL5 == w3) {
                    objL5 = p3.d.O(j8, kVar);
                    c0127p3.f0(objL5);
                }
                D0.J j9 = (D0.J) objL5;
                boolean zG4 = c0127p3.g(interfaceC0094k) | c0127p3.g(j9);
                Object objL6 = c0127p3.L();
                if (zG4 || objL6 == w3) {
                    D0.B b4 = j9.f629a;
                    AbstractC0095l abstractC0095l = b4.f588f;
                    I0.y yVar = b4.f585c;
                    if (yVar == null) {
                        yVar = I0.y.f1772h;
                    }
                    I0.s sVar = b4.f586d;
                    int i6 = sVar != null ? sVar.f1763a : 0;
                    I0.t tVar = b4.f587e;
                    objL6 = ((C0096m) interfaceC0094k).b(abstractC0095l, yVar, i6, tVar != null ? tVar.f1764a : 1);
                    c0127p3.f0(objL6);
                }
                X0 x4 = (X0) objL6;
                Object objL7 = c0127p3.L();
                Object obj5 = objL7;
                if (objL7 == w3) {
                    Object value = x4.getValue();
                    C0 c4 = new C0();
                    c4.f12276a = kVar;
                    c4.f12277b = bVar2;
                    c4.f12278c = interfaceC0094k;
                    c4.f12279d = j8;
                    c4.f12280e = value;
                    c4.f12281f = q0.a(j8, bVar2, interfaceC0094k, q0.f12569a, 1);
                    c0127p3.f0(c4);
                    obj5 = c4;
                }
                C0 c5 = (C0) obj5;
                Object value2 = x4.getValue();
                if (kVar != c5.f12276a || !E2.l.a(bVar2, c5.f12277b) || !E2.l.a(interfaceC0094k, c5.f12278c) || !E2.l.a(j9, c5.f12279d) || !E2.l.a(value2, c5.f12280e)) {
                    c5.f12276a = kVar;
                    c5.f12277b = bVar2;
                    c5.f12278c = interfaceC0094k;
                    c5.f12279d = j9;
                    c5.f12280e = value2;
                    c5.f12281f = q0.a(j9, bVar2, interfaceC0094k, q0.f12569a, 1);
                }
                V.n nVar = V.n.f3688a;
                boolean zI2 = c0127p3.i(c5);
                Object objL8 = c0127p3.L();
                if (zI2 || objL8 == w3) {
                    objL8 = new f0(i4, c5);
                    c0127p3.f0(objL8);
                }
                V.q qVarA = androidx.compose.ui.layout.a.a(nVar, (D2.f) objL8);
                c0127p3.q(false);
                return qVarA;
        }
    }
}
