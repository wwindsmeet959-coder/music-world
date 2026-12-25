package p028h1;

import A.G;
import D2.e;
import G1.q;
import I0.E;
import O2.a;
import O2.c;
import Q2.AbstractC0157a;
import Q2.AbstractC0180y;
import Q2.B;
import Q2.C0170n;
import Q2.C0172p;
import Q2.C0175t;
import Q2.EnumC0179x;
import Q2.InterfaceC0169m;
import Q2.InterfaceC0178w;
import Q2.X;
import Q2.g0;
import T2.C0188b;
import T2.F;
import T2.I;
import T2.InterfaceC0192f;
import T2.J;
import T2.N;
import T2.w;
import T2.z;
import V2.u;
import Y2.d;
import androidx.media3.common.util.Log;
import java.util.List;
import p035j1.f;
import p064q2.n;
import p064q2.y;
import p067r2.l;
import p079u2.i;
import p079u2.j;

/* JADX INFO: loaded from: classes.dex */
public final class P implements InterfaceC0598h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f8047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f8048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0178w f8049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f8050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f8051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0188b f8052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f8053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0603m f8054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f8055i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f8056j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0603m f8057k;

    public P(f fVar, List list, E e4, InterfaceC0178w interfaceC0178w) {
        int i4 = 0;
        int i5 = 1;
        char c4 = 1;
        char c5 = 1;
        this.f8047a = fVar;
        this.f8048b = e4;
        this.f8049c = interfaceC0178w;
        G g4 = new G(new J(this, null));
        int i6 = a.f2738g;
        int i7 = ((int) 0) & 1;
        N n4 = new N((i7 != 1 || a.d(0L)) ? a.f(0L, c.MILLISECONDS) : 0L, (i7 != 1 || a.d(0L)) ? a.f(0L, c.MILLISECONDS) : 0L);
        I iF = F.f(g4, 0);
        T2.E eA = F.a(0, iF.f3429a, (S2.a) iF.f3431c);
        u uVar = F.f3420a;
        InterfaceC0192f interfaceC0192f = (InterfaceC0192f) iF.f3430b;
        EnumC0179x enumC0179x = n4.equals(J.f3433a) ? EnumC0179x.f2996d : EnumC0179x.f2999g;
        w wVar = new w(n4, interfaceC0192f, eA, uVar, null);
        i iVarR = AbstractC0180y.r(interfaceC0178w, (i) iF.f3432d);
        AbstractC0157a g0Var = enumC0179x == EnumC0179x.f2997e ? new g0(iVarR, wVar) : new B(iVarR, c5 == true ? 1 : 0, c4 == true ? 1 : 0);
        g0Var.e0(enumC0179x, g0Var, wVar);
        this.f8050d = new z(eA);
        this.f8051e = new G(new C0614y(this, null));
        this.f8052f = new C0188b(new C0608s(this, null), j.f11434d, -2, S2.a.f3183d);
        this.f8053g = new q();
        C0603m c0603m = new C0603m();
        c0603m.f8136g = this;
        c0603m.f8133d = d.a();
        C0170n c0170n = new C0170n(true);
        c0170n.N(null);
        c0603m.f8134e = c0170n;
        c0603m.f8135f = l.Y(list);
        this.f8054h = c0603m;
        this.f8055i = p064q2.a.d(new C0604n(this, i5));
        this.f8056j = p064q2.a.d(new C0604n(this, i4));
        A.J j4 = new A.J(15, this);
        M m4 = new M(this, null);
        C0603m c0603m2 = new C0603m();
        c0603m2.f8133d = interfaceC0178w;
        c0603m2.f8134e = m4;
        c0603m2.f8135f = S2.l.a(Log.LOG_LEVEL_OFF, 6, null);
        c0603m2.f8136g = new G(27);
        X x3 = (X) interfaceC0178w.n().f(C0175t.f2992e);
        if (x3 != null) {
            x3.i(new A.w(j4, c0603m2, 16));
        }
        this.f8057k = c0603m2;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0036 */
    /* JADX WARN: Code duplicated, block: B:65:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [D2.e, w2.i] */
    /* JADX WARN: Type inference failed for: r2v9, types: [D2.e, w2.i] */
    /* JADX WARN: Type inference failed for: r9v0, types: [h1.P, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v9, types: [h1.P] */
    public static final Object c(P p4, S s3, w2.c cVar) {
        C0610u c0610u;
        InterfaceC0169m interfaceC0169m;
        C0170n c0170n;
        ?? r9;
        ?? r4;
        i iVar;
        Object objB;
        ?? r10;
        Throwable thA;
        C0170n c0170n2;
        p4.getClass();
        if (cVar instanceof C0610u) {
            c0610u = (C0610u) cVar;
            int i4 = c0610u.f8154i;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0610u.f8154i = i4 - Integer.MIN_VALUE;
            } else {
                c0610u = new C0610u(p4, cVar);
            }
        } else {
            c0610u = new C0610u(p4, cVar);
        }
        Object objB2 = c0610u.f8152g;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = c0610u.f8154i;
        boolean z3 = true;
        try {
            if (i5 != 0) {
                try {
                    if (i5 == 1) {
                        interfaceC0169m = (InterfaceC0169m) c0610u.f8149d;
                    } else if (i5 == 2) {
                        C0170n c0170n3 = c0610u.f8151f;
                        P p5 = c0610u.f8150e;
                        S s4 = (S) c0610u.f8149d;
                        p064q2.a.e(objB2);
                        c0170n = c0170n3;
                        r9 = p5;
                        s3 = s4;
                    } else {
                        if (i5 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC0169m = (InterfaceC0169m) c0610u.f8149d;
                    }
                    p064q2.a.e(objB2);
                    r10 = interfaceC0169m;
                } catch (Throwable th) {
                    th = th;
                    objB2 = p064q2.a.b(th);
                    r10 = p4;
                }
                thA = p064q2.l.a(objB2);
                c0170n2 = (C0170n) r10;
                if (thA == null) {
                    c0170n2.Q(objB2);
                } else {
                    c0170n2.getClass();
                    c0170n2.Q(new C0172p(thA, false));
                }
                return y.f10150a;
            }
            p064q2.a.e(objB2);
            c0170n = s3.f8060b;
            try {
                a0 a0VarA = p4.f8053g.a();
                if (a0VarA instanceof C0593c) {
                    ?? r5 = s3.f8059a;
                    i iVar2 = s3.f8062d;
                    c0610u.f8149d = c0170n;
                    c0610u.f8154i = 1;
                    try {
                        objB = p4.f().b(new I(p4, iVar2, r5, null), c0610u);
                        if (objB == aVar) {
                            return aVar;
                        }
                        C0170n c0170n4 = c0170n;
                        objB2 = objB;
                        r10 = c0170n4;
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        p4 = c0170n;
                        objB2 = p064q2.a.b(th);
                        r10 = p4;
                    }
                    thA = p064q2.l.a(objB2);
                    c0170n2 = (C0170n) r10;
                    if (thA == null) {
                        c0170n2.Q(objB2);
                    } else {
                        c0170n2.getClass();
                        c0170n2.Q(new C0172p(thA, false));
                    }
                    return y.f10150a;
                }
                if (!(a0VarA instanceof T)) {
                    z3 = a0VarA instanceof c0;
                }
                if (!z3) {
                    if (a0VarA instanceof Q) {
                        throw ((Q) a0VarA).f8058b;
                    }
                    throw new B1.c();
                }
                if (a0VarA != s3.f8061c) {
                    E2.l.c("null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$0>", a0VarA);
                    throw ((T) a0VarA).f8063b;
                }
                c0610u.f8149d = s3;
                c0610u.f8150e = p4;
                c0610u.f8151f = c0170n;
                c0610u.f8154i = 2;
                Object objG = p4.g(c0610u);
                r9 = p4;
                if (objG == aVar) {
                    return aVar;
                }
            } catch (Throwable th3) {
                th = th3;
                p4 = c0170n;
                objB2 = p064q2.a.b(th);
                r10 = p4;
            }
            objB = r9.f().b(new I(r9, iVar, r4, null), c0610u);
            if (objB == aVar) {
                return aVar;
            }
            C0170n c0170n5 = c0170n;
            objB2 = objB;
            r10 = c0170n5;
        } catch (Throwable th4) {
            th = th4;
            th = th;
            p4 = c0170n;
            objB2 = p064q2.a.b(th);
            r10 = p4;
        }
        r4 = s3.f8059a;
        iVar = s3.f8062d;
        c0610u.f8149d = c0170n;
        c0610u.f8150e = null;
        c0610u.f8151f = null;
        c0610u.f8154i = 3;
        thA = p064q2.l.a(objB2);
        c0170n2 = (C0170n) r10;
        if (thA == null) {
            c0170n2.Q(objB2);
        } else {
            c0170n2.getClass();
            c0170n2.Q(new C0172p(thA, false));
        }
        return y.f10150a;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object d(P p4, boolean z3, p079u2.d dVar) {
        A a3;
        P p5;
        a0 a0Var;
        P p6;
        p064q2.i iVar;
        a0 a0Var2;
        p4.getClass();
        if (dVar instanceof A) {
            a3 = (A) dVar;
            int i4 = a3.f7988i;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                a3.f7988i = i4 - Integer.MIN_VALUE;
            } else {
                a3 = new A(p4, dVar);
            }
        } else {
            a3 = new A(p4, dVar);
        }
        Object objC = a3.f7986g;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = a3.f7988i;
        if (i5 == 0) {
            p064q2.a.e(objC);
            a0 a0VarA = p4.f8053g.a();
            if (a0VarA instanceof c0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            Z zF = p4.f();
            a3.f7983d = p4;
            a3.f7984e = a0VarA;
            a3.f7985f = z3;
            a3.f7988i = 1;
            Integer numA = zF.a();
            if (numA == aVar) {
                return aVar;
            }
            p5 = p4;
            a0Var = a0VarA;
            objC = numA;
        } else {
            if (i5 != 1) {
                if (i5 == 2) {
                    p6 = a3.f7983d;
                    p064q2.a.e(objC);
                    iVar = (p064q2.i) objC;
                    a0Var2 = (a0) iVar.f10128d;
                    if (((Boolean) iVar.f10129e).booleanValue()) {
                        return a0Var2;
                    }
                    p6.f8053g.b(a0Var2);
                    return a0Var2;
                }
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p6 = a3.f7983d;
                p064q2.a.e(objC);
                iVar = (p064q2.i) objC;
                a0Var2 = (a0) iVar.f10128d;
                if (((Boolean) iVar.f10129e).booleanValue()) {
                    return a0Var2;
                }
                p6.f8053g.b(a0Var2);
                return a0Var2;
            }
            z3 = a3.f7985f;
            a0Var = a3.f7984e;
            p5 = a3.f7983d;
            p064q2.a.e(objC);
        }
        int iIntValue = ((Number) objC).intValue();
        boolean z4 = a0Var instanceof C0593c;
        int i6 = z4 ? a0Var.f8085a : -1;
        if (z4 && iIntValue == i6) {
            return a0Var;
        }
        if (z3) {
            Z zF2 = p5.f();
            B b4 = new B(p5, null);
            a3.f7983d = p5;
            a3.f7984e = null;
            a3.f7988i = 2;
            objC = zF2.b(b4, a3);
            if (objC == aVar) {
                return aVar;
            }
            p6 = p5;
            iVar = (p064q2.i) objC;
            a0Var2 = (a0) iVar.f10128d;
            if (((Boolean) iVar.f10129e).booleanValue()) {
                return a0Var2;
            }
            p6.f8053g.b(a0Var2);
            return a0Var2;
        }
        Z zF3 = p5.f();
        C c4 = new C(p5, i6, null);
        a3.f7983d = p5;
        a3.f7984e = null;
        a3.f7988i = 3;
        objC = zF3.c(c4, a3);
        if (objC == aVar) {
            return aVar;
        }
        p6 = p5;
        iVar = (p064q2.i) objC;
        a0Var2 = (a0) iVar.f10128d;
        if (((Boolean) iVar.f10129e).booleanValue()) {
            return a0Var2;
        }
        p6.f8053g.b(a0Var2);
        return a0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ea A[Catch: b -> 0x00ab, TryCatch #0 {b -> 0x00ab, blocks: (B:35:0x00a6, B:69:0x0144, B:40:0x00b4, B:66:0x0127, B:48:0x00d1, B:56:0x00ea, B:57:0x00ee, B:52:0x00da, B:63:0x0115), top: B:74:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x0143  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final Object e(P p4, boolean z3, w2.c cVar) {
        D d4;
        int iHashCode;
        Integer numA;
        Object obj;
        P p5;
        int i4;
        C0592b c0592b;
        Object objB;
        E2.u uVar;
        E2.w wVar;
        p4.getClass();
        if (cVar instanceof D) {
            d4 = (D) cVar;
            int i5 = d4.f8005l;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                d4.f8005l = i5 - Integer.MIN_VALUE;
            } else {
                d4 = new D(p4, cVar);
            }
        } else {
            d4 = new D(p4, cVar);
        }
        Object objA = d4.f8003j;
        p083v2.a aVar = p083v2.a.f12117d;
        try {
            switch (d4.f8005l) {
                case 0:
                    p064q2.a.e(objA);
                    if (!z3) {
                        Z zF = p4.f();
                        d4.f7997d = p4;
                        d4.f8001h = z3;
                        d4.f8005l = 3;
                        objA = zF.a();
                        if (objA == aVar) {
                            return aVar;
                        }
                        int iIntValue = ((Number) objA).intValue();
                        Z zF2 = p4.f();
                        E e4 = new E(p4, iIntValue, null);
                        d4.f7997d = p4;
                        d4.f8001h = z3;
                        d4.f8005l = 4;
                        objA = zF2.c(e4, d4);
                        if (objA == aVar) {
                            return aVar;
                        }
                        return (C0593c) objA;
                    }
                    d4.f7997d = p4;
                    d4.f8001h = z3;
                    d4.f8005l = 1;
                    objA = p4.h(d4);
                    if (objA == aVar) {
                        return aVar;
                    }
                    iHashCode = objA != null ? objA.hashCode() : 0;
                    Z zF3 = p4.f();
                    d4.f7997d = p4;
                    d4.f7998e = objA;
                    d4.f8001h = z3;
                    d4.f8002i = iHashCode;
                    d4.f8005l = 2;
                    numA = zF3.a();
                    if (numA == aVar) {
                        return aVar;
                    }
                    obj = objA;
                    objA = numA;
                    p5 = p4;
                    i4 = iHashCode;
                    return new C0593c(obj, i4, ((Number) objA).intValue());
                case 1:
                    z3 = d4.f8001h;
                    p4 = (P) d4.f7997d;
                    p064q2.a.e(objA);
                    if (objA != null) {
                    }
                    Z zF4 = p4.f();
                    d4.f7997d = p4;
                    d4.f7998e = objA;
                    d4.f8001h = z3;
                    d4.f8002i = iHashCode;
                    d4.f8005l = 2;
                    numA = zF4.a();
                    if (numA == aVar) {
                        return aVar;
                    }
                    obj = objA;
                    objA = numA;
                    p5 = p4;
                    i4 = iHashCode;
                    return new C0593c(obj, i4, ((Number) objA).intValue());
                case 2:
                    i4 = d4.f8002i;
                    z3 = d4.f8001h;
                    obj = d4.f7998e;
                    p5 = (P) d4.f7997d;
                    try {
                        p064q2.a.e(objA);
                        return new C0593c(obj, i4, ((Number) objA).intValue());
                    } catch (C0592b e5) {
                        e = e5;
                        p4 = p5;
                        E2.w wVar2 = new E2.w();
                        E e6 = p4.f8048b;
                        d4.f7997d = p4;
                        d4.f7998e = e;
                        d4.f7999f = wVar2;
                        d4.f8000g = wVar2;
                        d4.f8001h = z3;
                        d4.f8005l = 5;
                        throw e;
                    }
                case 3:
                    z3 = d4.f8001h;
                    p4 = (P) d4.f7997d;
                    p064q2.a.e(objA);
                    int iIntValue2 = ((Number) objA).intValue();
                    Z zF5 = p4.f();
                    E e7 = new E(p4, iIntValue2, null);
                    d4.f7997d = p4;
                    d4.f8001h = z3;
                    d4.f8005l = 4;
                    objA = zF5.c(e7, d4);
                    if (objA == aVar) {
                        return aVar;
                    }
                    return (C0593c) objA;
                case 4:
                    boolean z4 = d4.f8001h;
                    p064q2.a.e(objA);
                    return (C0593c) objA;
                case 5:
                    boolean z5 = d4.f8001h;
                    E2.w wVar3 = d4.f8000g;
                    E2.w wVar4 = (E2.w) d4.f7999f;
                    C0592b c0592b2 = (C0592b) d4.f7998e;
                    P p6 = (P) d4.f7997d;
                    p064q2.a.e(objA);
                    wVar3.f881d = objA;
                    E2.u uVar2 = new E2.u();
                    try {
                        F f4 = new F(wVar4, p6, uVar2, null);
                        d4.f7997d = c0592b2;
                        d4.f7998e = wVar4;
                        d4.f7999f = uVar2;
                        d4.f8000g = null;
                        d4.f8005l = 6;
                        if (z5) {
                            p6.getClass();
                            objB = f4.invoke(d4);
                        } else {
                            objB = p6.f().b(new C0609t(f4, null), d4);
                        }
                        if (objB == aVar) {
                            return aVar;
                        }
                        uVar = uVar2;
                        wVar = wVar4;
                        Object obj2 = wVar.f881d;
                        return new C0593c(obj2, obj2 != null ? obj2.hashCode() : 0, uVar.f879d);
                    } catch (Throwable th) {
                        th = th;
                        c0592b = c0592b2;
                        p064q2.a.a(c0592b, th);
                        throw c0592b;
                    }
                case 6:
                    uVar = (E2.u) d4.f7999f;
                    wVar = (E2.w) d4.f7998e;
                    c0592b = (C0592b) d4.f7997d;
                    try {
                        p064q2.a.e(objA);
                        Object obj3 = wVar.f881d;
                        return new C0593c(obj3, obj3 != null ? obj3.hashCode() : 0, uVar.f879d);
                    } catch (Throwable th2) {
                        th = th2;
                        p064q2.a.a(c0592b, th);
                        throw c0592b;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (C0592b e8) {
            e = e8;
        }
    }

    @Override // p028h1.InterfaceC0598h
    public final Object a(e eVar, p079u2.d dVar) {
        e0 e0Var = (e0) dVar.getContext().f(d0.f8094d);
        if (e0Var != null) {
            e0Var.a(this);
        }
        return AbstractC0180y.y(new e0(e0Var, this), new K(this, eVar, null), dVar);
    }

    @Override // p028h1.InterfaceC0598h
    public final InterfaceC0192f b() {
        return this.f8052f;
    }

    public final Z f() {
        return (Z) this.f8056j.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(w2.c cVar) throws Throwable {
        C0615z c0615z;
        P p4;
        int iIntValue;
        int i4;
        Throwable th;
        P p5;
        if (cVar instanceof C0615z) {
            c0615z = (C0615z) cVar;
            int i5 = c0615z.f8169h;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c0615z.f8169h = i5 - Integer.MIN_VALUE;
            } else {
                c0615z = new C0615z(this, cVar);
            }
        } else {
            c0615z = new C0615z(this, cVar);
        }
        Object objA = c0615z.f8167f;
        Object obj = p083v2.a.f12117d;
        int i6 = c0615z.f8169h;
        try {
            if (i6 == 0) {
                p064q2.a.e(objA);
                Z zF = f();
                c0615z.f8165d = this;
                c0615z.f8169h = 1;
                objA = zF.a();
                if (objA == obj) {
                    return obj;
                }
                p4 = this;
            } else {
                if (i6 != 1) {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = c0615z.f8166e;
                    p5 = c0615z.f8165d;
                    try {
                        p064q2.a.e(objA);
                        return y.f10150a;
                    } catch (Throwable th2) {
                        th = th2;
                        p5.f8053g.b(new T(th, i4));
                        throw th;
                    }
                }
                p4 = c0615z.f8165d;
                p064q2.a.e(objA);
            }
            C0603m c0603m = p4.f8054h;
            c0615z.f8165d = p4;
            c0615z.f8166e = iIntValue;
            c0615z.f8169h = 2;
            if (c0603m.k(c0615z) == obj) {
                return obj;
            }
            return y.f10150a;
        } catch (Throwable th3) {
            i4 = iIntValue;
            th = th3;
            p5 = p4;
            p5.f8053g.b(new T(th, i4));
            throw th;
        }
        iIntValue = ((Number) objA).intValue();
    }

    public final Object h(w2.c cVar) {
        return ((p035j1.i) this.f8055i.getValue()).a(new b0(3, null), cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(Object obj, boolean z3, w2.c cVar) {
        N n4;
        E2.u uVar;
        if (cVar instanceof N) {
            n4 = (N) cVar;
            int i4 = n4.f8039g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                n4.f8039g = i4 - Integer.MIN_VALUE;
            } else {
                n4 = new N(this, cVar);
            }
        } else {
            n4 = new N(this, cVar);
        }
        Object obj2 = n4.f8037e;
        p083v2.a aVar = p083v2.a.f12117d;
        int i5 = n4.f8039g;
        if (i5 == 0) {
            p064q2.a.e(obj2);
            E2.u uVar2 = new E2.u();
            p035j1.i iVar = (p035j1.i) this.f8055i.getValue();
            O o4 = new O(uVar2, this, obj, z3, null);
            n4.f8036d = uVar2;
            n4.f8039g = 1;
            if (iVar.b(o4, n4) == aVar) {
                return aVar;
            }
            uVar = uVar2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uVar = n4.f8036d;
            p064q2.a.e(obj2);
        }
        return new Integer(uVar.f879d);
    }
}
