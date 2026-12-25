package p077u0;

import A.A;
import B0.i;
import B0.j;
import C.c0;
import E0.o;
import E2.l;
import E2.w;
import J.C0116j0;
import J.C0134t;
import J.C0138v;
import J.InterfaceC0115j;
import J.InterfaceC0140w;
import L.d;
import P0.b;
import P0.k;
import V.n;
import V.p;
import V.q;
import Z.c;
import androidx.media3.common.util.Log;
import java.util.List;
import p009c0.M;
import p013d1.r;
import p046m0.a;
import p053o.AbstractC0649j;
import p057p.K;
import p069s0.H;
import p081v0.C0897t;
import p081v0.N0;

/* JADX INFO: loaded from: classes.dex */
public final class D implements InterfaceC0115j, g0, InterfaceC0812k {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final A f11117J = new A("Undefined intrinsics block and it is required");

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final C0826z f11118K = new C0826z();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final o f11119L = new o(5);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public p069s0.D f11120A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Z f11121B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f11122C;
    public q D;
    public q E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f11123F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f11124G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f11125H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f11126I;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f11127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public D f11129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A f11131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f11132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public D f11134k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0897t f11135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11136m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11137n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public i f11138o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final d f11139p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f11140q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public H f11141r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public A f11142s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b f11143t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public k f11144u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public N0 f11145v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public InterfaceC0140w f11146w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f11147x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final C0134t f11148y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final K f11149z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public D(boolean z3, int i4, int i5) {
        this((i4 & 1) != 0 ? false : z3, j.f287a.addAndGet(1));
    }

    public static void P(D d4, boolean z3, int i4) {
        D dS;
        if ((i4 & 1) != 0) {
            z3 = false;
        }
        boolean z4 = (i4 & 2) != 0;
        boolean z5 = (i4 & 4) != 0;
        if (d4.f11129f == null) {
            r.r("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
            throw null;
        }
        C0897t c0897t = d4.f11135l;
        if (c0897t == null || d4.f11137n || d4.f11127d) {
            return;
        }
        c0897t.z(d4, true, z3, z4);
        if (z5) {
            I i5 = d4.f11149z.f11224s;
            l.b(i5);
            K k4 = i5.f11181z;
            D dS2 = k4.f11206a.s();
            int i6 = k4.f11206a.f11125H;
            if (dS2 == null || i6 == 3) {
                return;
            }
            while (dS2.f11125H == i6 && (dS = dS2.s()) != null) {
                dS2 = dS;
            }
            int iB = AbstractC0649j.b(i6);
            if (iB == 0) {
                if (dS2.f11129f != null) {
                    P(dS2, z3, 6);
                    return;
                } else {
                    R(dS2, z3, 6);
                    return;
                }
            }
            if (iB != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            if (dS2.f11129f != null) {
                dS2.O(z3);
            } else {
                dS2.Q(z3);
            }
        }
    }

    public static void R(D d4, boolean z3, int i4) {
        C0897t c0897t;
        D dS;
        if ((i4 & 1) != 0) {
            z3 = false;
        }
        boolean z4 = (i4 & 2) != 0;
        boolean z5 = (i4 & 4) != 0;
        if (d4.f11137n || d4.f11127d || (c0897t = d4.f11135l) == null) {
            return;
        }
        c0897t.z(d4, false, z3, z4);
        if (z5) {
            K k4 = d4.f11149z.f11223r.f11187H;
            D dS2 = k4.f11206a.s();
            int i5 = k4.f11206a.f11125H;
            if (dS2 == null || i5 == 3) {
                return;
            }
            while (dS2.f11125H == i5 && (dS = dS2.s()) != null) {
                dS2 = dS;
            }
            int iB = AbstractC0649j.b(i5);
            if (iB == 0) {
                R(dS2, z3, 6);
            } else {
                if (iB != 1) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent");
                }
                dS2.Q(z3);
            }
        }
    }

    public static void S(D d4) {
        int i4 = C.f11116a[AbstractC0649j.b(d4.f11149z.f11208c)];
        K k4 = d4.f11149z;
        if (i4 != 1) {
            throw new IllegalStateException("Unexpected state ".concat(a.m(k4.f11208c)));
        }
        if (k4.f11212g) {
            P(d4, true, 6);
            return;
        }
        if (k4.f11213h) {
            d4.O(true);
        }
        if (k4.f11209d) {
            R(d4, true, 6);
        } else if (k4.f11210e) {
            d4.Q(true);
        }
    }

    public final void A() {
        if (this.f11129f != null) {
            P(this, false, 7);
        } else {
            R(this, false, 7);
        }
    }

    public final void B() {
        this.f11138o = null;
        ((C0897t) G.a(this)).B();
    }

    public final void C() {
        D d4;
        if (this.f11130g > 0) {
            this.f11133j = true;
        }
        if (!this.f11127d || (d4 = this.f11134k) == null) {
            return;
        }
        d4.C();
    }

    public final boolean D() {
        return this.f11135l != null;
    }

    public final boolean E() {
        return this.f11149z.f11223r.f11199t;
    }

    @Override // p077u0.g0
    public final boolean F() {
        return D();
    }

    public final Boolean G() {
        I i4 = this.f11149z.f11224s;
        if (i4 != null) {
            return Boolean.valueOf(i4.f11173r);
        }
        return null;
    }

    public final void H() {
        D dS;
        if (this.f11125H == 3) {
            g();
        }
        I i4 = this.f11149z.f11224s;
        l.b(i4);
        try {
            i4.f11164i = true;
            if (!i4.f11168m) {
                r.r("replace() called on item that was not placed");
                throw null;
            }
            i4.f11180y = false;
            boolean z3 = i4.f11173r;
            i4.C0(i4.f11171p, i4.f11172q);
            if (z3 && !i4.f11180y && (dS = i4.f11181z.f11206a.s()) != null) {
                dS.O(false);
            }
            i4.f11164i = false;
        } catch (Throwable th) {
            i4.f11164i = false;
            throw th;
        }
    }

    public final void I(int i4, int i5, int i6) {
        if (i4 == i5) {
            return;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = i4 > i5 ? i4 + i7 : i4;
            int i9 = i4 > i5 ? i5 + i7 : (i5 + i6) - 2;
            A a3 = this.f11131h;
            Object objO = ((d) a3.f1e).o(i8);
            K k4 = (K) a3.f2f;
            k4.a();
            ((d) a3.f1e).a(i9, (D) objO);
            k4.a();
        }
        K();
        C();
        A();
    }

    public final void J(D d4) {
        if (d4.f11149z.f11219n > 0) {
            K k4 = this.f11149z;
            k4.b(k4.f11219n - 1);
        }
        if (this.f11135l != null) {
            d4.i();
        }
        d4.f11134k = null;
        ((Z) d4.f11148y.f2108d).f11292q = null;
        if (d4.f11127d) {
            this.f11130g--;
            d dVar = (d) d4.f11131h.f1e;
            int i4 = dVar.f2478f;
            if (i4 > 0) {
                Object[] objArr = dVar.f2476d;
                int i5 = 0;
                do {
                    ((Z) ((D) objArr[i5]).f11148y.f2108d).f11292q = null;
                    i5++;
                } while (i5 < i4);
            }
        }
        C();
        K();
    }

    public final void K() {
        if (!this.f11127d) {
            this.f11140q = true;
            return;
        }
        D dS = s();
        if (dS != null) {
            dS.K();
        }
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x000a */
    public final void L() {
        A a3 = this.f11131h;
        int i4 = ((d) a3.f1e).f2478f;
        while (true) {
            i4--;
            d dVar = (d) a3.f1e;
            if (-1 >= i4) {
                dVar.h();
                ((K) a3.f2f).a();
                return;
            }
            J((D) dVar.f2476d[i4]);
        }
    }

    public final void M(int i4, int i5) {
        if (i5 < 0) {
            r.q("count (" + i5 + ") must be greater than 0");
            throw null;
        }
        int i6 = (i5 + i4) - 1;
        if (i4 > i6) {
            return;
        }
        while (true) {
            A a3 = this.f11131h;
            J((D) ((d) a3.f1e).f2476d[i6]);
            Object objO = ((d) a3.f1e).o(i6);
            ((K) a3.f2f).a();
            if (i6 == i4) {
                return;
            } else {
                i6--;
            }
        }
    }

    public final void N() {
        D dS;
        if (this.f11125H == 3) {
            g();
        }
        J j4 = this.f11149z.f11223r;
        j4.getClass();
        try {
            j4.f11188i = true;
            if (!j4.f11192m) {
                r.r("replace called on unplaced item");
                throw null;
            }
            boolean z3 = j4.f11199t;
            j4.D0(j4.f11194o, j4.f11196q, j4.f11195p);
            if (z3 && !j4.f11183B && (dS = j4.f11187H.f11206a.s()) != null) {
                dS.Q(false);
            }
            j4.f11188i = false;
        } catch (Throwable th) {
            j4.f11188i = false;
            throw th;
        }
    }

    public final void O(boolean z3) {
        C0897t c0897t;
        if (this.f11127d || (c0897t = this.f11135l) == null) {
            return;
        }
        c0897t.A(this, true, z3);
    }

    public final void Q(boolean z3) {
        C0897t c0897t;
        if (this.f11127d || (c0897t = this.f11135l) == null) {
            return;
        }
        c0897t.A(this, false, z3);
    }

    public final void T() {
        d dVarV = v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                D d4 = (D) objArr[i5];
                int i6 = d4.f11126I;
                d4.f11125H = i6;
                if (i6 != 3) {
                    d4.T();
                }
                i5++;
            } while (i5 < i4);
        }
    }

    public final void U(b bVar) {
        if (l.a(this.f11143t, bVar)) {
            return;
        }
        this.f11143t = bVar;
        A();
        D dS = s();
        if (dS != null) {
            dS.y();
        }
        z();
        for (p pVar = (p) this.f11148y.f2110f; pVar != null; pVar = pVar.f3694i) {
            if ((pVar.f3691f & 16) != 0) {
                ((k0) pVar).j();
            } else if (pVar instanceof c) {
                ((c) pVar).I0();
            }
        }
    }

    public final void V(D d4) {
        if (l.a(d4, this.f11129f)) {
            return;
        }
        this.f11129f = d4;
        if (d4 != null) {
            K k4 = this.f11149z;
            if (k4.f11224s == null) {
                k4.f11224s = new I(k4);
            }
            C0134t c0134t = this.f11148y;
            Z z3 = ((C0820t) c0134t.f2107c).f11291p;
            for (Z z4 = (Z) c0134t.f2108d; !l.a(z4, z3) && z4 != null; z4 = z4.f11291p) {
                z4.Q0();
            }
        }
        A();
    }

    public final void W(H h4) {
        if (l.a(this.f11141r, h4)) {
            return;
        }
        this.f11141r = h4;
        A a3 = this.f11142s;
        if (a3 != null) {
            ((C0116j0) a3.f2f).setValue(h4);
        }
        A();
    }

    public final void X(q qVar) {
        if (!(!this.f11127d || this.D == n.f3688a)) {
            r.q("Modifiers are not supported on virtual LayoutNodes");
            throw null;
        }
        if (this.f11124G) {
            r.q("modifier is updated when deactivated");
            throw null;
        }
        if (D()) {
            d(qVar);
        } else {
            this.E = qVar;
        }
    }

    public final void Y() {
        if (this.f11130g <= 0 || !this.f11133j) {
            return;
        }
        int i4 = 0;
        this.f11133j = false;
        d dVar = this.f11132i;
        if (dVar == null) {
            dVar = new d(new D[16]);
            this.f11132i = dVar;
        }
        dVar.h();
        d dVar2 = (d) this.f11131h.f1e;
        int i5 = dVar2.f2478f;
        if (i5 > 0) {
            Object[] objArr = dVar2.f2476d;
            do {
                D d4 = (D) objArr[i4];
                if (d4.f11127d) {
                    dVar.d(dVar.f2478f, d4.v());
                } else {
                    dVar.c(d4);
                }
                i4++;
            } while (i4 < i5);
        }
        K k4 = this.f11149z;
        k4.f11223r.f11203x = true;
        I i6 = k4.f11224s;
        if (i6 != null) {
            i6.f11176u = true;
        }
    }

    @Override // J.InterfaceC0115j
    public final void a() {
        if (!D()) {
            r.q("onReuse is only expected on attached node");
            throw null;
        }
        p069s0.D d4 = this.f11120A;
        if (d4 != null) {
            d4.f(false);
        }
        boolean z3 = this.f11124G;
        C0134t c0134t = this.f11148y;
        if (z3) {
            this.f11124G = false;
            B();
        } else {
            for (p pVar = (n0) c0134t.f2109e; pVar != null; pVar = pVar.f3693h) {
                if (pVar.f3701p) {
                    pVar.D0();
                }
            }
            p pVar2 = (n0) c0134t.f2109e;
            for (p pVar3 = pVar2; pVar3 != null; pVar3 = pVar3.f3693h) {
                if (pVar3.f3701p) {
                    pVar3.F0();
                }
            }
            while (pVar2 != null) {
                if (pVar2.f3701p) {
                    pVar2.z0();
                }
                pVar2 = pVar2.f3693h;
            }
        }
        this.f11128e = j.f287a.addAndGet(1);
        for (p pVar4 = (p) c0134t.f2110f; pVar4 != null; pVar4 = pVar4.f3694i) {
            pVar4.y0();
        }
        c0134t.i();
        S(this);
    }

    @Override // J.InterfaceC0115j
    public final void b() {
        p069s0.D d4 = this.f11120A;
        if (d4 != null) {
            d4.b();
        }
        C0134t c0134t = this.f11148y;
        Z z3 = ((C0820t) c0134t.f2107c).f11291p;
        for (Z z4 = (Z) c0134t.f2108d; !l.a(z4, z3) && z4 != null; z4 = z4.f11291p) {
            z4.f11293r = true;
            z4.E.a();
            if (z4.f11289G != null) {
                z4.q1(null, false);
                z4.f11290o.Q(false);
            }
        }
    }

    @Override // J.InterfaceC0115j
    public final void c() {
        p069s0.D d4 = this.f11120A;
        if (d4 != null) {
            d4.f(true);
        }
        this.f11124G = true;
        C0134t c0134t = this.f11148y;
        for (p pVar = (n0) c0134t.f2109e; pVar != null; pVar = pVar.f3693h) {
            if (pVar.f3701p) {
                pVar.D0();
            }
        }
        p pVar2 = (n0) c0134t.f2109e;
        for (p pVar3 = pVar2; pVar3 != null; pVar3 = pVar3.f3693h) {
            if (pVar3.f3701p) {
                pVar3.F0();
            }
        }
        while (pVar2 != null) {
            if (pVar2.f3701p) {
                pVar2.z0();
            }
            pVar2 = pVar2.f3693h;
        }
        if (D()) {
            B();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void d(q qVar) {
        this.D = qVar;
        C0134t c0134t = this.f11148y;
        p pVar = (p) c0134t.f2110f;
        p pVarB = W.f11263a;
        if (pVar == pVarB) {
            r.r("padChain called on already padded chain");
            throw null;
        }
        pVar.f3693h = pVarB;
        pVarB.f3694i = pVar;
        d dVar = (d) c0134t.f2111g;
        int i4 = 0;
        int i5 = dVar != null ? dVar.f2478f : 0;
        d dVar2 = (d) c0134t.f2112h;
        if (dVar2 == null) {
            dVar2 = new d(new V.o[16]);
        }
        d dVar3 = dVar2;
        int i6 = dVar3.f2478f;
        if (i6 < 16) {
            i6 = 16;
        }
        d dVar4 = new d(new q[i6]);
        dVar4.c(qVar);
        p072t.H h4 = null;
        while (dVar4.m()) {
            q qVar2 = (q) dVar4.o(dVar4.f2478f - 1);
            if (qVar2 instanceof V.k) {
                V.k kVar = (V.k) qVar2;
                dVar4.c(kVar.f3685b);
                dVar4.c(kVar.f3684a);
            } else if (qVar2 instanceof V.o) {
                dVar3.c(qVar2);
            } else {
                if (h4 == null) {
                    h4 = new p072t.H(1, dVar3);
                }
                qVar2.b(h4);
                h4 = h4;
            }
        }
        int i7 = dVar3.f2478f;
        p pVar2 = (n0) c0134t.f2109e;
        D d4 = (D) c0134t.f2106b;
        if (i7 == i5) {
            p pVar3 = pVarB.f3694i;
            int i8 = 0;
            while (pVar3 != null && i8 < i5) {
                if (dVar == null) {
                    r.s("expected prior modifier list to be non-empty");
                    throw null;
                }
                V.o oVar = (V.o) dVar.f2476d[i8];
                V.o oVar2 = (V.o) dVar3.f2476d[i8];
                char c4 = l.a(oVar, oVar2) ? (char) 2 : V.a.a(oVar, oVar2) ? (char) 1 : (char) 0;
                if (c4 == 0) {
                    pVar3 = pVar3.f3693h;
                    break;
                }
                if (c4 == 1) {
                    C0134t.l(oVar, oVar2, pVar3);
                }
                pVar3 = pVar3.f3694i;
                i8++;
            }
            p pVar4 = pVar3;
            if (i8 < i5) {
                if (dVar == null) {
                    r.s("expected prior modifier list to be non-empty");
                    throw null;
                }
                if (pVar4 == null) {
                    r.s("structuralUpdate requires a non-null tail");
                    throw null;
                }
                c0134t.j(i8, dVar, dVar3, pVar4, (d4.E != null ? 1 : 0) ^ 1);
                i4 = 1;
            }
        } else {
            q qVar3 = d4.E;
            if (qVar3 != null && i5 == 0) {
                for (int i9 = 0; i9 < dVar3.f2478f; i9++) {
                    pVarB = C0134t.b((V.o) dVar3.f2476d[i9], pVarB);
                }
                for (p pVar5 = pVar2.f3693h; pVar5 != null && pVar5 != W.f11263a; pVar5 = pVar5.f3693h) {
                    i4 |= pVar5.f3691f;
                    pVar5.f3692g = i4;
                }
            } else if (i7 != 0) {
                if (dVar == null) {
                    dVar = new d(new V.o[16]);
                }
                c0134t.j(0, dVar, dVar3, pVarB, (qVar3 != null ? 1 : 0) ^ 1);
            } else {
                if (dVar == null) {
                    r.s("expected prior modifier list to be non-empty");
                    throw null;
                }
                p pVar6 = pVarB.f3694i;
                for (int i10 = 0; pVar6 != null && i10 < dVar.f2478f; i10++) {
                    pVar6 = C0134t.c(pVar6).f3694i;
                }
                D dS = d4.s();
                C0820t c0820t = dS != null ? (C0820t) dS.f11148y.f2107c : null;
                C0820t c0820t2 = (C0820t) c0134t.f2107c;
                c0820t2.f11292q = c0820t;
                c0134t.f2108d = c0820t2;
            }
            i4 = 1;
        }
        c0134t.f2111g = dVar3;
        if (dVar != null) {
            dVar.h();
        } else {
            dVar = null;
        }
        c0134t.f2112h = dVar;
        V v4 = W.f11263a;
        p pVar7 = v4.f3694i;
        if (pVar7 != null) {
            pVar2 = pVar7;
        }
        pVar2.f3693h = null;
        v4.f3694i = null;
        v4.f3692g = -1;
        v4.f3696k = null;
        if (pVar2 == v4) {
            r.r("trimChain did not update the head");
            throw null;
        }
        c0134t.f2110f = pVar2;
        if (i4 != 0) {
            c0134t.k();
        }
        this.f11149z.h();
        if (this.f11129f == null && c0134t.f(512)) {
            V(this);
        }
    }

    public final void e(C0897t c0897t) {
        D d4;
        if (!(this.f11135l == null)) {
            r.r("Cannot attach " + this + " as it already is attached.  Tree: " + h(0));
            throw null;
        }
        D d5 = this.f11134k;
        if (d5 != null && !l.a(d5.f11135l, c0897t)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(c0897t);
            sb.append(") than the parent's owner(");
            D dS = s();
            sb.append(dS != null ? dS.f11135l : null);
            sb.append("). This tree: ");
            sb.append(h(0));
            sb.append(" Parent tree: ");
            D d6 = this.f11134k;
            sb.append(d6 != null ? d6.h(0) : null);
            r.r(sb.toString());
            throw null;
        }
        D dS2 = s();
        K k4 = this.f11149z;
        if (dS2 == null) {
            k4.f11223r.f11199t = true;
            I i4 = k4.f11224s;
            if (i4 != null) {
                i4.f11173r = true;
            }
        }
        C0134t c0134t = this.f11148y;
        ((Z) c0134t.f2108d).f11292q = dS2 != null ? (C0820t) dS2.f11148y.f2107c : null;
        this.f11135l = c0897t;
        this.f11136m = (dS2 != null ? dS2.f11136m : -1) + 1;
        q qVar = this.E;
        if (qVar != null) {
            d(qVar);
        }
        this.E = null;
        if (c0134t.f(8)) {
            B();
        }
        c0897t.getClass();
        D d7 = this.f11134k;
        if (d7 == null || (d4 = d7.f11129f) == null) {
            d4 = this.f11129f;
        }
        V(d4);
        if (this.f11129f == null && c0134t.f(512)) {
            V(this);
        }
        if (!this.f11124G) {
            for (p pVar = (p) c0134t.f2110f; pVar != null; pVar = pVar.f3694i) {
                pVar.y0();
            }
        }
        d dVar = (d) this.f11131h.f1e;
        int i5 = dVar.f2478f;
        if (i5 > 0) {
            Object[] objArr = dVar.f2476d;
            int i6 = 0;
            do {
                ((D) objArr[i6]).e(c0897t);
                i6++;
            } while (i6 < i5);
        }
        if (!this.f11124G) {
            c0134t.i();
        }
        A();
        if (dS2 != null) {
            dS2.A();
        }
        Z z3 = ((C0820t) c0134t.f2107c).f11291p;
        for (Z z4 = (Z) c0134t.f2108d; !l.a(z4, z3) && z4 != null; z4 = z4.f11291p) {
            z4.q1(z4.f11295t, true);
            e0 e0Var = z4.f11289G;
            if (e0Var != null) {
                e0Var.invalidate();
            }
        }
        k4.h();
        if (this.f11124G) {
            return;
        }
        p pVar2 = (p) c0134t.f2110f;
        if ((pVar2.f3692g & 7168) != 0) {
            while (pVar2 != null) {
                int i7 = pVar2.f3691f;
                if (((i7 & 4096) != 0) | ((i7 & 1024) != 0) | ((i7 & 2048) != 0)) {
                    a0.a(pVar2);
                }
                pVar2 = pVar2.f3694i;
            }
        }
    }

    public final void f() {
        this.f11126I = this.f11125H;
        this.f11125H = 3;
        d dVarV = v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                D d4 = (D) objArr[i5];
                if (d4.f11125H != 3) {
                    d4.f();
                }
                i5++;
            } while (i5 < i4);
        }
    }

    public final void g() {
        this.f11126I = this.f11125H;
        this.f11125H = 3;
        d dVarV = v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                D d4 = (D) objArr[i5];
                if (d4.f11125H == 2) {
                    d4.g();
                }
                i5++;
            } while (i5 < i4);
        }
    }

    public final String h(int i4) {
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < i4; i5++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        d dVarV = v();
        int i6 = dVarV.f2478f;
        if (i6 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i7 = 0;
            do {
                sb.append(((D) objArr[i7]).h(i4 + 1));
                i7++;
            } while (i7 < i6);
        }
        String string = sb.toString();
        if (i4 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }

    public final void i() {
        E e4;
        C0897t c0897t = this.f11135l;
        if (c0897t == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            D dS = s();
            sb.append(dS != null ? dS.h(0) : null);
            r.s(sb.toString());
            throw null;
        }
        D dS2 = s();
        K k4 = this.f11149z;
        if (dS2 != null) {
            dS2.y();
            dS2.A();
            k4.f11223r.f11193n = 3;
            I i4 = k4.f11224s;
            if (i4 != null) {
                i4.f11167l = 3;
            }
        }
        E e5 = k4.f11223r.f11201v;
        e5.f11151b = true;
        e5.f11152c = false;
        e5.f11153d = false;
        e5.f11154e = false;
        e5.f11155f = null;
        I i5 = k4.f11224s;
        if (i5 != null && (e4 = i5.f11174s) != null) {
            e4.f11151b = true;
            e4.f11152c = false;
            e4.f11153d = false;
            e4.f11154e = false;
            e4.f11155f = null;
        }
        C0134t c0134t = this.f11148y;
        if (c0134t.f(8)) {
            B();
        }
        p pVar = (n0) c0134t.f2109e;
        for (p pVar2 = pVar; pVar2 != null; pVar2 = pVar2.f3693h) {
            if (pVar2.f3701p) {
                pVar2.F0();
            }
        }
        this.f11137n = true;
        d dVar = (d) this.f11131h.f1e;
        int i6 = dVar.f2478f;
        if (i6 > 0) {
            Object[] objArr = dVar.f2476d;
            int i7 = 0;
            do {
                ((D) objArr[i7]).i();
                i7++;
            } while (i7 < i6);
        }
        this.f11137n = false;
        while (pVar != null) {
            if (pVar.f3701p) {
                pVar.z0();
            }
            pVar = pVar.f3693h;
        }
        Q q4 = c0897t.f12021J;
        A a3 = q4.f11249b;
        ((A) a3.f1e).B(this);
        ((A) a3.f2f).B(this);
        ((d) q4.f11252e.f1e).n(this);
        c0897t.f12015B = true;
        this.f11135l = null;
        V(null);
        this.f11136m = 0;
        J j4 = k4.f11223r;
        j4.f11190k = Log.LOG_LEVEL_OFF;
        j4.f11189j = Log.LOG_LEVEL_OFF;
        j4.f11199t = false;
        I i8 = k4.f11224s;
        if (i8 != null) {
            i8.f11166k = Log.LOG_LEVEL_OFF;
            i8.f11165j = Log.LOG_LEVEL_OFF;
            i8.f11173r = false;
        }
    }

    public final void j(p009c0.r rVar, p019f0.b bVar) {
        ((Z) this.f11148y.f2108d).N0(rVar, bVar);
    }

    public final void k() {
        if (this.f11129f != null) {
            P(this, false, 5);
        } else {
            R(this, false, 5);
        }
        J j4 = this.f11149z.f11223r;
        P0.a aVar = j4.f11191l ? new P0.a(j4.f10627g) : null;
        if (aVar != null) {
            C0897t c0897t = this.f11135l;
            if (c0897t != null) {
                c0897t.u(this, aVar.f2755a);
                return;
            }
            return;
        }
        C0897t c0897t2 = this.f11135l;
        if (c0897t2 != null) {
            c0897t2.t(true);
        }
    }

    public final List l() {
        I i4 = this.f11149z.f11224s;
        l.b(i4);
        K k4 = i4.f11181z;
        k4.f11206a.n();
        boolean z3 = i4.f11176u;
        d dVar = i4.f11175t;
        if (!z3) {
            return dVar.g();
        }
        D d4 = k4.f11206a;
        d dVarV = d4.v();
        int i5 = dVarV.f2478f;
        if (i5 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i6 = 0;
            do {
                D d5 = (D) objArr[i6];
                if (dVar.f2478f <= i6) {
                    I i7 = d5.f11149z.f11224s;
                    l.b(i7);
                    dVar.c(i7);
                } else {
                    I i8 = d5.f11149z.f11224s;
                    l.b(i8);
                    Object[] objArr2 = dVar.f2476d;
                    Object obj = objArr2[i6];
                    objArr2[i6] = i8;
                }
                i6++;
            } while (i6 < i5);
        }
        dVar.p(((L.a) d4.n()).f2470d.f2478f, dVar.f2478f);
        i4.f11176u = false;
        return dVar.g();
    }

    public final List m() {
        return this.f11149z.f11223r.x0();
    }

    public final List n() {
        return v().g();
    }

    public final i o() {
        if (!D() || this.f11124G) {
            return null;
        }
        if (!this.f11148y.f(8) || this.f11138o != null) {
            return this.f11138o;
        }
        w wVar = new w();
        wVar.f881d = new i();
        h0 snapshotObserver = ((C0897t) G.a(this)).getSnapshotObserver();
        snapshotObserver.a(this, snapshotObserver.f11337d, new c0(this, wVar, 7));
        i iVar = (i) wVar.f881d;
        this.f11138o = iVar;
        return iVar;
    }

    public final List p() {
        return ((d) this.f11131h.f1e).g();
    }

    public final int q() {
        int i4;
        I i5 = this.f11149z.f11224s;
        if (i5 == null || (i4 = i5.f11167l) == 0) {
            return 3;
        }
        return i4;
    }

    public final A r() {
        A a3 = this.f11142s;
        if (a3 != null) {
            return a3;
        }
        A a4 = new A(this, this.f11141r);
        this.f11142s = a4;
        return a4;
    }

    public final D s() {
        D d4 = this.f11134k;
        while (d4 != null && d4.f11127d) {
            d4 = d4.f11134k;
        }
        return d4;
    }

    public final int t() {
        return this.f11149z.f11223r.f11190k;
    }

    public final String toString() {
        return p081v0.K.u(this) + " children: " + ((L.a) n()).f2470d.f2478f + " measurePolicy: " + this.f11141r;
    }

    public final d u() {
        boolean z3 = this.f11140q;
        d dVar = this.f11139p;
        if (z3) {
            dVar.h();
            dVar.d(dVar.f2478f, v());
            dVar.q(f11119L);
            this.f11140q = false;
        }
        return dVar;
    }

    public final d v() {
        Y();
        if (this.f11130g == 0) {
            return (d) this.f11131h.f1e;
        }
        d dVar = this.f11132i;
        l.b(dVar);
        return dVar;
    }

    public final void w(long j4, r rVar, boolean z3, boolean z4) {
        C0134t c0134t = this.f11148y;
        Z z5 = (Z) c0134t.f2108d;
        M m4 = Z.f11280H;
        ((Z) c0134t.f2108d).Z0(Z.f11283K, z5.S0(j4, true), rVar, z3, z4);
    }

    public final void x(int i4, D d4) {
        if (!(d4.f11134k == null)) {
            StringBuilder sb = new StringBuilder("Cannot insert ");
            sb.append(d4);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(h(0));
            sb.append(" Other tree: ");
            D d5 = d4.f11134k;
            sb.append(d5 != null ? d5.h(0) : null);
            r.r(sb.toString());
            throw null;
        }
        if (d4.f11135l != null) {
            r.r("Cannot insert " + d4 + " because it already has an owner. This tree: " + h(0) + " Other tree: " + d4.h(0));
            throw null;
        }
        d4.f11134k = this;
        A a3 = this.f11131h;
        ((d) a3.f1e).a(i4, d4);
        ((K) a3.f2f).a();
        K();
        if (d4.f11127d) {
            this.f11130g++;
        }
        C();
        C0897t c0897t = this.f11135l;
        if (c0897t != null) {
            d4.e(c0897t);
        }
        if (d4.f11149z.f11219n > 0) {
            K k4 = this.f11149z;
            k4.b(k4.f11219n + 1);
        }
    }

    public final void y() {
        if (this.f11122C) {
            C0134t c0134t = this.f11148y;
            Z z3 = (C0820t) c0134t.f2107c;
            Z z4 = ((Z) c0134t.f2108d).f11292q;
            this.f11121B = null;
            while (!l.a(z3, z4)) {
                if ((z3 != null ? z3.f11289G : null) != null) {
                    this.f11121B = z3;
                    break;
                }
                z3 = z3 != null ? z3.f11292q : null;
            }
        }
        Z z5 = this.f11121B;
        if (z5 != null && z5.f11289G == null) {
            r.s("layer was not set");
            throw null;
        }
        if (z5 != null) {
            z5.b1();
            return;
        }
        D dS = s();
        if (dS != null) {
            dS.y();
        }
    }

    public final void z() {
        C0134t c0134t = this.f11148y;
        Z z3 = (Z) c0134t.f2108d;
        C0820t c0820t = (C0820t) c0134t.f2107c;
        while (z3 != c0820t) {
            l.c("null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator", z3);
            C0825y c0825y = (C0825y) z3;
            e0 e0Var = c0825y.f11289G;
            if (e0Var != null) {
                e0Var.invalidate();
            }
            z3 = c0825y.f11291p;
        }
        e0 e0Var2 = ((C0820t) c0134t.f2107c).f11289G;
        if (e0Var2 != null) {
            e0Var2.invalidate();
        }
    }

    public D(boolean z3, int i4) {
        this.f11127d = z3;
        this.f11128e = i4;
        this.f11131h = new A(new d(new D[16]), new K(4, this), 23);
        this.f11139p = new d(new D[16]);
        this.f11140q = true;
        this.f11141r = f11117J;
        this.f11143t = G.f11160a;
        this.f11144u = k.f2771d;
        this.f11145v = f11118K;
        InterfaceC0140w.f2146a.getClass();
        this.f11146w = C0138v.f2141b;
        this.f11125H = 3;
        this.f11126I = 3;
        this.f11148y = new C0134t(this);
        this.f11149z = new K(this);
        this.f11122C = true;
        this.D = n.f3688a;
    }
}
