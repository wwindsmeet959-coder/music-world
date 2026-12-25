package p077u0;

import A.A;
import B1.c;
import E2.l;
import J.C0134t;
import L.d;
import P0.a;
import V.p;
import p009c0.M;
import p013d1.r;
import p053o.AbstractC0649j;
import p069s0.P;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f11248a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11251d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f11256i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f11249b = new A(21);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A f11252e = new A(24);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f11253f = new d(new D[16]);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f11254g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f11255h = new d(new P[16]);

    public Q(D d4) {
        this.f11248a = d4;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public static boolean b(D d4, a aVar) {
        boolean zD0;
        D d5 = d4.f11129f;
        if (d5 == null) {
            return false;
        }
        K k4 = d4.f11149z;
        if (aVar == null) {
            I i4 = k4.f11224s;
            a aVar2 = i4 != null ? i4.f11170o : null;
            if (aVar2 == null || d5 == null) {
                zD0 = false;
            } else {
                l.b(i4);
                zD0 = i4.D0(aVar2.f2755a);
            }
        } else if (d5 != null) {
            I i5 = k4.f11224s;
            l.b(i5);
            zD0 = i5.D0(aVar.f2755a);
        } else {
            zD0 = false;
        }
        D dS = d4.s();
        if (zD0 && dS != null) {
            if (dS.f11129f == null) {
                D.R(dS, false, 3);
            } else if (d4.q() == 1) {
                D.P(dS, false, 3);
            } else if (d4.q() == 2) {
                dS.O(false);
            }
        }
        return zD0;
    }

    public static boolean c(D d4, a aVar) {
        boolean zE0;
        if (aVar != null) {
            if (d4.f11125H == 3) {
                d4.f();
            }
            zE0 = d4.f11149z.f11223r.E0(aVar.f2755a);
        } else {
            J j4 = d4.f11149z.f11223r;
            a aVar2 = j4.f11191l ? new a(j4.f10627g) : null;
            if (aVar2 != null) {
                if (d4.f11125H == 3) {
                    d4.f();
                }
                zE0 = d4.f11149z.f11223r.E0(aVar2.f2755a);
            } else {
                d4.getClass();
                zE0 = false;
            }
        }
        D dS = d4.s();
        if (zE0 && dS != null) {
            int i4 = d4.f11149z.f11223r.f11193n;
            if (i4 == 1) {
                D.R(dS, false, 3);
            } else if (i4 == 2) {
                dS.Q(false);
            }
        }
        return zE0;
    }

    public static boolean h(D d4) {
        return d4.f11149z.f11209d && i(d4);
    }

    public static boolean i(D d4) {
        J j4 = d4.f11149z.f11223r;
        return j4.f11193n == 1 || j4.f11201v.e();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: u0.D */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: java.lang.Object[] */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z3) {
        Object[] objArr;
        A a3 = this.f11252e;
        if (z3) {
            d dVar = (d) a3.f1e;
            dVar.h();
            D d4 = this.f11248a;
            dVar.c(d4);
            d4.f11123F = true;
        }
        d0 d0Var = d0.f11310e;
        d dVar2 = (d) a3.f1e;
        dVar2.q(d0Var);
        int i4 = dVar2.f2478f;
        D[] dArr = (D[]) a3.f2f;
        if (dArr != null) {
            int length = dArr.length;
            objArr = dArr;
            if (length < i4) {
                objArr = new D[Math.max(16, i4)];
            }
        } else {
            objArr = new D[Math.max(16, i4)];
        }
        a3.f2f = null;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = dVar2.f2476d[i5];
        }
        dVar2.h();
        for (int i6 = i4 - 1; -1 < i6; i6--) {
            D d5 = objArr[i6];
            l.b(d5);
            if (d5.f11123F) {
                A.v(d5);
            }
        }
        a3.f2f = objArr;
    }

    public final void d() {
        d dVar = this.f11255h;
        if (dVar.m()) {
            int i4 = dVar.f2478f;
            if (i4 > 0) {
                Object[] objArr = dVar.f2476d;
                int i5 = 0;
                do {
                    P p4 = (P) objArr[i5];
                    if (p4.f11245a.D()) {
                        boolean z3 = p4.f11246b;
                        boolean z4 = p4.f11247c;
                        D d4 = p4.f11245a;
                        if (z3) {
                            D.P(d4, z4, 2);
                        } else {
                            D.R(d4, z4, 2);
                        }
                    }
                    i5++;
                } while (i5 < i4);
            }
            dVar.h();
        }
    }

    public final void e(D d4) {
        d dVarV = d4.v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                D d5 = (D) objArr[i5];
                if (l.a(d5.G(), Boolean.TRUE) && !d5.f11124G) {
                    if (this.f11249b.t(d5, true)) {
                        d5.H();
                    }
                    e(d5);
                }
                i5++;
            } while (i5 < i4);
        }
    }

    public final void f(D d4, boolean z3) {
        A a3 = this.f11249b;
        if (((q0) ((A) (z3 ? a3.f1e : a3.f2f)).f1e).isEmpty()) {
            return;
        }
        if (!this.f11250c) {
            r.r("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
            throw null;
        }
        if (z3 ? d4.f11149z.f11212g : d4.f11149z.f11209d) {
            r.q("node not yet measured");
            throw null;
        }
        g(d4, z3);
    }

    public final void g(D d4, boolean z3) {
        I i4;
        E e4;
        d dVarV = d4.v();
        int i5 = dVarV.f2478f;
        A a3 = this.f11249b;
        if (i5 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i6 = 0;
            do {
                D d5 = (D) objArr[i6];
                if ((!z3 && i(d5)) || (z3 && (d5.q() == 1 || ((i4 = d5.f11149z.f11224s) != null && (e4 = i4.f11174s) != null && e4.e())))) {
                    boolean zR = AbstractC0807f.r(d5);
                    K k4 = d5.f11149z;
                    if (zR && !z3) {
                        if (k4.f11212g && a3.t(d5, true)) {
                            m(d5, true, false);
                        } else {
                            f(d5, true);
                        }
                    }
                    if ((z3 ? k4.f11212g : k4.f11209d) && a3.t(d5, z3)) {
                        m(d5, z3, false);
                    }
                    if (!(z3 ? k4.f11212g : k4.f11209d)) {
                        g(d5, z3);
                    }
                }
                i6++;
            } while (i6 < i5);
        }
        K k5 = d4.f11149z;
        if ((z3 ? k5.f11212g : k5.f11209d) && a3.t(d4, z3)) {
            m(d4, z3, false);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:103:0x00f8 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:107:0x00f3 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:68:0x00ea */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:80:0x0109 A[LOOP:1: B:38:0x0084->B:80:0x0109, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x010c A[EDGE_INSN: B:98:0x010c->B:81:0x010c BREAK  A[LOOP:1: B:38:0x0084->B:80:0x0109], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [V.p] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [V.p] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [L.d] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [L.d] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v4 */
    public final boolean j(p081v0.r rVar) {
        boolean z3;
        p pVar;
        ?? F3;
        D d4;
        A a3 = this.f11249b;
        D d5 = this.f11248a;
        if (!d5.D()) {
            r.q("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!d5.E()) {
            r.q("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (this.f11250c) {
            r.q("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i4 = 0;
        if (this.f11256i != null) {
            this.f11250c = true;
            this.f11251d = true;
            try {
                if (a3.z()) {
                    z3 = false;
                    while (true) {
                        boolean z4 = a3.z();
                        A a4 = (A) a3.f1e;
                        if (!z4) {
                            break;
                        }
                        boolean zIsEmpty = ((q0) a4.f1e).isEmpty();
                        boolean z5 = !zIsEmpty;
                        if (zIsEmpty) {
                            A a5 = (A) a3.f2f;
                            D d6 = (D) ((q0) a5.f1e).first();
                            a5.B(d6);
                            d4 = d6;
                        } else {
                            d4 = (D) ((q0) a4.f1e).first();
                            a4.B(d4);
                        }
                        boolean zM = m(d4, z5, true);
                        if (d4 == d5 && zM) {
                            z3 = true;
                        }
                    }
                    if (rVar != null) {
                        rVar.a();
                    }
                } else {
                    z3 = false;
                }
                this.f11250c = false;
                this.f11251d = false;
            } catch (Throwable th) {
                this.f11250c = false;
                this.f11251d = false;
                throw th;
            }
        } else {
            z3 = false;
        }
        d dVar = this.f11253f;
        int i5 = dVar.f2478f;
        if (i5 > 0) {
            Object[] objArr = dVar.f2476d;
            int i6 = 0;
            while (true) {
                C0134t c0134t = ((D) objArr[i6]).f11148y;
                C0820t c0820t = (C0820t) c0134t.f2107c;
                boolean zH = a0.h(128);
                if (zH) {
                    pVar = c0820t.f11372M;
                } else {
                    pVar = c0820t.f11372M.f3693h;
                    if (pVar != null) {
                    }
                    i6++;
                    if (i6 >= i5) {
                        break;
                    }
                    i4 = 0;
                }
                M m4 = Z.f11280H;
                p pVarX0 = c0820t.X0(zH);
                while (pVarX0 != null && (pVarX0.f3692g & 128) != 0) {
                    if ((pVarX0.f3691f & 128) != 0) {
                        ?? r12 = pVarX0;
                        ?? dVar2 = 0;
                        while (r12 != 0) {
                            if (r12 instanceof InterfaceC0822v) {
                                ((InterfaceC0822v) r12).K((C0820t) c0134t.f2107c);
                            } else {
                                if ((r12.f3691f & 128) != 0 && (r12 instanceof AbstractC0815n)) {
                                    p pVar2 = ((AbstractC0815n) r12).f11357r;
                                    F3 = r12;
                                    dVar2 = dVar2;
                                    while (pVar2 != null) {
                                        if ((pVar2.f3691f & 128) != 0) {
                                            i4++;
                                            dVar2 = dVar2;
                                            if (i4 == 1) {
                                                F3 = pVar2;
                                            } else {
                                                if (dVar2 == 0) {
                                                    dVar2 = new d(new p[16]);
                                                }
                                                if (F3 != 0) {
                                                    dVar2.c(F3);
                                                    F3 = 0;
                                                }
                                                dVar2.c(pVar2);
                                            }
                                        }
                                        pVar2 = pVar2.f3694i;
                                        F3 = F3;
                                        dVar2 = dVar2;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                i4 = 0;
                                r12 = F3;
                                dVar2 = dVar2;
                            }
                            F3 = AbstractC0807f.f(dVar2);
                            i4 = 0;
                            r12 = F3;
                            dVar2 = dVar2;
                        }
                    }
                    if (pVarX0 == pVar) {
                        break;
                    }
                    pVarX0 = pVarX0.f3694i;
                    i4 = 0;
                }
                i6++;
                if (i6 >= i5) {
                    break;
                    break;
                }
                i4 = 0;
            }
        }
        dVar.h();
        return z3;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:110:0x012e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:114:0x0128 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:80:0x011f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:84:0x012c */
    /* JADX WARN: Code duplicated, block: B:105:0x0142 A[EDGE_INSN: B:105:0x0142->B:93:0x0142 BREAK  A[LOOP:0: B:50:0x00b8->B:92:0x013f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x013f A[LOOP:0: B:50:0x00b8->B:92:0x013f, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [V.p] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [V.p] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [L.d] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [L.d] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Object, u0.D] */
    public final void k(D d4, long j4) {
        p pVar;
        ?? F3;
        if (d4.f11124G) {
            return;
        }
        D d5 = this.f11248a;
        if (d4.equals(d5)) {
            r.q("measureAndLayout called on root");
            throw null;
        }
        if (!d5.D()) {
            r.q("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!d5.E()) {
            r.q("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (this.f11250c) {
            r.q("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i4 = 0;
        if (this.f11256i != null) {
            this.f11250c = true;
            this.f11251d = false;
            try {
                A a3 = this.f11249b;
                ((A) a3.f1e).B(d4);
                ((A) a3.f2f).B(d4);
                boolean zB = b(d4, new a(j4));
                K k4 = d4.f11149z;
                if ((zB || k4.f11213h) && l.a(d4.G(), Boolean.TRUE)) {
                    d4.H();
                }
                e(d4);
                if (d4.f11125H == 3) {
                    d4.f();
                }
                boolean zE0 = k4.f11223r.E0(j4);
                D dS = d4.s();
                if (zE0 && dS != null) {
                    int i5 = k4.f11223r.f11193n;
                    if (i5 == 1) {
                        D.R(dS, false, 3);
                    } else if (i5 == 2) {
                        dS.Q(false);
                    }
                }
                if (k4.f11210e && d4.E()) {
                    d4.N();
                    ((d) this.f11252e.f1e).c(d4);
                    d4.f11123F = true;
                }
                d();
                this.f11250c = false;
                this.f11251d = false;
            } catch (Throwable th) {
                this.f11250c = false;
                this.f11251d = false;
                throw th;
            }
        }
        d dVar = this.f11253f;
        int i6 = dVar.f2478f;
        if (i6 > 0) {
            Object[] objArr = dVar.f2476d;
            int i7 = 0;
            while (true) {
                C0134t c0134t = ((D) objArr[i7]).f11148y;
                C0820t c0820t = (C0820t) c0134t.f2107c;
                boolean zH = a0.h(128);
                if (zH) {
                    pVar = c0820t.f11372M;
                } else {
                    pVar = c0820t.f11372M.f3693h;
                    if (pVar != null) {
                    }
                    i7++;
                    if (i7 >= i6) {
                        break;
                    } else {
                        i4 = 0;
                    }
                }
                M m4 = Z.f11280H;
                p pVarX0 = c0820t.X0(zH);
                while (pVarX0 != null && (pVarX0.f3692g & 128) != 0) {
                    if ((pVarX0.f3691f & 128) != 0) {
                        ?? dVar2 = 0;
                        ?? r11 = pVarX0;
                        while (r11 != 0) {
                            if (r11 instanceof InterfaceC0822v) {
                                ((InterfaceC0822v) r11).K((C0820t) c0134t.f2107c);
                            } else {
                                if ((r11.f3691f & 128) != 0 && (r11 instanceof AbstractC0815n)) {
                                    p pVar2 = ((AbstractC0815n) r11).f11357r;
                                    int i8 = i4;
                                    F3 = r11;
                                    dVar2 = dVar2;
                                    while (pVar2 != null) {
                                        if ((pVar2.f3691f & 128) != 0) {
                                            i8++;
                                            dVar2 = dVar2;
                                            if (i8 == 1) {
                                                F3 = pVar2;
                                            } else {
                                                if (dVar2 == 0) {
                                                    dVar2 = new d(new p[16]);
                                                }
                                                if (F3 != 0) {
                                                    dVar2.c(F3);
                                                    F3 = 0;
                                                }
                                                dVar2.c(pVar2);
                                            }
                                        }
                                        pVar2 = pVar2.f3694i;
                                        F3 = F3;
                                        dVar2 = dVar2;
                                    }
                                    if (i8 == 1) {
                                    }
                                }
                                i4 = 0;
                                r11 = F3;
                                dVar2 = dVar2;
                            }
                            F3 = AbstractC0807f.f(dVar2);
                            i4 = 0;
                            r11 = F3;
                            dVar2 = dVar2;
                        }
                    }
                    if (pVarX0 == pVar) {
                        break;
                    }
                    pVarX0 = pVarX0.f3694i;
                    i4 = 0;
                }
                i7++;
                if (i7 >= i6) {
                    break;
                    break;
                }
                i4 = 0;
            }
        }
        dVar.h();
    }

    public final void l() {
        A a3 = this.f11249b;
        if (a3.z()) {
            D d4 = this.f11248a;
            if (!d4.D()) {
                r.q("performMeasureAndLayout called with unattached root");
                throw null;
            }
            if (!d4.E()) {
                r.q("performMeasureAndLayout called with unplaced root");
                throw null;
            }
            if (this.f11250c) {
                r.q("performMeasureAndLayout called during measure layout");
                throw null;
            }
            if (this.f11256i != null) {
                this.f11250c = true;
                this.f11251d = false;
                try {
                    if (!((q0) ((A) a3.f1e).f1e).isEmpty()) {
                        if (d4.f11129f != null) {
                            o(d4, true);
                        } else {
                            n(d4);
                        }
                    }
                    o(d4, false);
                } finally {
                    this.f11250c = false;
                    this.f11251d = false;
                }
            }
        }
    }

    public final boolean m(D d4, boolean z3, boolean z4) {
        a aVar;
        P placementScope;
        C0820t c0820t;
        D dS;
        I i4;
        E e4;
        I i5;
        E e5;
        boolean zB = false;
        if (d4.f11124G) {
            return false;
        }
        boolean zE = d4.E();
        K k4 = d4.f11149z;
        if (zE || k4.f11223r.f11200u || h(d4) || l.a(d4.G(), Boolean.TRUE) || ((k4.f11212g && (d4.q() == 1 || ((i5 = k4.f11224s) != null && (e5 = i5.f11174s) != null && e5.e()))) || k4.f11223r.f11201v.e() || ((i4 = k4.f11224s) != null && (e4 = i4.f11174s) != null && e4.e()))) {
            D d5 = this.f11248a;
            if (d4 == d5) {
                aVar = this.f11256i;
                l.b(aVar);
            } else {
                aVar = null;
            }
            if (z3) {
                zB = k4.f11212g ? b(d4, aVar) : false;
                if (z4 && ((zB || k4.f11213h) && l.a(d4.G(), Boolean.TRUE))) {
                    d4.H();
                }
            } else {
                boolean zC = k4.f11209d ? c(d4, aVar) : false;
                if (z4 && k4.f11210e && (d4 == d5 || ((dS = d4.s()) != null && dS.E() && k4.f11223r.f11200u))) {
                    if (d4 == d5) {
                        if (d4.f11125H == 3) {
                            d4.g();
                        }
                        D dS2 = d4.s();
                        if (dS2 == null || (c0820t = (C0820t) dS2.f11148y.f2107c) == null || (placementScope = c0820t.f11236l) == null) {
                            placementScope = ((C0897t) G.a(d4)).getPlacementScope();
                        }
                        P.f(placementScope, k4.f11223r, 0, 0);
                    } else {
                        d4.N();
                    }
                    ((d) this.f11252e.f1e).c(d4);
                    d4.f11123F = true;
                }
                zB = zC;
            }
            d();
        }
        return zB;
    }

    public final void n(D d4) {
        d dVarV = d4.v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                D d5 = (D) objArr[i5];
                if (i(d5)) {
                    if (AbstractC0807f.r(d5)) {
                        o(d5, true);
                    } else {
                        n(d5);
                    }
                }
                i5++;
            } while (i5 < i4);
        }
    }

    public final void o(D d4, boolean z3) {
        a aVar;
        if (d4.f11124G) {
            return;
        }
        if (d4 == this.f11248a) {
            aVar = this.f11256i;
            l.b(aVar);
        } else {
            aVar = null;
        }
        if (z3) {
            b(d4, aVar);
        } else {
            c(d4, aVar);
        }
    }

    public final boolean p(D d4, boolean z3) {
        int iB = AbstractC0649j.b(d4.f11149z.f11208c);
        if (iB == 0 || iB == 1) {
            return false;
        }
        if (iB == 2 || iB == 3) {
            this.f11255h.c(new P(d4, false, z3));
            return false;
        }
        if (iB != 4) {
            throw new c();
        }
        K k4 = d4.f11149z;
        if (k4.f11209d && !z3) {
            return false;
        }
        k4.f11209d = true;
        if (d4.f11124G) {
            return false;
        }
        if (!d4.E() && !h(d4)) {
            return false;
        }
        D dS = d4.s();
        if (dS == null || !dS.f11149z.f11209d) {
            this.f11249b.r(d4, false);
        }
        return !this.f11251d;
    }

    public final void q(long j4) {
        a aVar = this.f11256i;
        if (aVar == null ? false : a.b(aVar.f2755a, j4)) {
            return;
        }
        if (this.f11250c) {
            r.q("updateRootConstraints called while measuring");
            throw null;
        }
        this.f11256i = new a(j4);
        D d4 = this.f11248a;
        D d5 = d4.f11129f;
        K k4 = d4.f11149z;
        if (d5 != null) {
            k4.f11212g = true;
        }
        k4.f11209d = true;
        this.f11249b.r(d4, d5 != null);
    }
}
