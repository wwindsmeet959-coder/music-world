package J;

import I0.C0091h;
import K.C0153a;
import Q2.AbstractC0180y;
import Q2.C0175t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: J.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0103d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0104d0 f1990a = new C0104d0("provider");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0104d0 f1991b = new C0104d0("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0104d0 f1992c = new C0104d0("compositionLocalMap");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0104d0 f1993d = new C0104d0("providers");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0104d0 f1994e = new C0104d0("reference");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final E0.o f1995f = new E0.o(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f1996g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final J f1997h = new J();

    public static final int A(int i4) {
        switch (i4) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static final V2.c B(C0127p c0127p) {
        p079u2.j jVar = p079u2.j.f11434d;
        C0175t c0175t = C0175t.f2992e;
        p079u2.i iVarH = c0127p.f2061b.h();
        return AbstractC0180y.a(iVarH.z(new Q2.Z((Q2.X) iVarH.f(c0175t))).z(jVar));
    }

    public static final long C() {
        return Thread.currentThread().getId();
    }

    public static final void D(H0 h4, C0134t c0134t) {
        int i4;
        int iC;
        int iO;
        int i5 = h4.f1903t;
        int i6 = h4.f1904u;
        while (i5 < i6) {
            Object objW = h4.w(i5);
            if (objW instanceof InterfaceC0115j) {
                c0134t.h(h4.o() - h4.E(h4.f1885b, h4.p(i5)), -1, -1, (InterfaceC0115j) objW);
            }
            int iE = h4.E(h4.f1885b, h4.p(i5));
            int i7 = i5 + 1;
            int iF = h4.f(h4.f1885b, h4.p(i7));
            int i8 = iE;
            while (i8 < iF) {
                int i9 = i8 - iE;
                Object obj = h4.f1886c[h4.g(i8)];
                boolean z3 = obj instanceof B0;
                W w3 = C0119l.f2024a;
                if (z3) {
                    B0 b4 = (B0) obj;
                    A0 a3 = b4.f1831a;
                    if (a3 instanceof C0121m) {
                        i4 = i6;
                    } else {
                        int iG = h4.g(h4.F(i5, i9));
                        Object[] objArr = h4.f1886c;
                        i4 = i6;
                        Object obj2 = objArr[iG];
                        objArr[iG] = w3;
                        if (obj != obj2) {
                            y("Slot table is out of sync");
                            throw null;
                        }
                        int iO2 = h4.o() - i9;
                        C0101c c0101c = b4.f1832b;
                        if (c0101c == null || !c0101c.a()) {
                            iC = -1;
                            iO = -1;
                        } else {
                            iC = h4.c(c0101c);
                            iO = h4.o() - h4.f(h4.f1885b, h4.p(h4.q(iC) + iC));
                        }
                        c0134t.h(iO2, iC, iO, a3);
                    }
                } else {
                    i4 = i6;
                    if (obj instanceof C0133s0) {
                        int iG2 = h4.g(h4.F(i5, i9));
                        Object[] objArr2 = h4.f1886c;
                        Object obj3 = objArr2[iG2];
                        objArr2[iG2] = w3;
                        if (obj != obj3) {
                            y("Slot table is out of sync");
                            throw null;
                        }
                        ((C0133s0) obj).d();
                    } else {
                        continue;
                    }
                }
                i8++;
                i6 = i4;
            }
            i5 = i7;
        }
    }

    public static final L.d E() {
        C0091h c0091h = N0.f1923b;
        L.d dVar = (L.d) c0091h.i();
        if (dVar != null) {
            return dVar;
        }
        L.d dVar2 = new L.d(new C0125o[0]);
        c0091h.u(dVar2);
        return dVar2;
    }

    public static final G F(D2.a aVar) {
        C0091h c0091h = N0.f1922a;
        return new G(aVar, null);
    }

    public static final int G(int i4, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i5 = 0;
        while (i5 <= size) {
            int i6 = (i5 + size) >>> 1;
            int iF = E2.l.f(((P) arrayList.get(i6)).f1931b, i4);
            if (iF < 0) {
                i5 = i6 + 1;
            } else {
                if (iF <= 0) {
                    return i6;
                }
                size = i6 - 1;
            }
        }
        return -(i5 + 1);
    }

    public static final int H(C0127p c0127p) {
        return c0127p.f2059P;
    }

    public static final X I(p079u2.i iVar) {
        X x3 = (X) iVar.f(W.f1971e);
        if (x3 != null) {
            return x3;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final void J(C0127p c0127p, D2.e eVar) {
        E2.l.c("null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>", eVar);
        E2.A.d(2, eVar);
        eVar.invoke(c0127p, 1);
    }

    public static List K(H0 h4, int i4, H0 h5, boolean z3, boolean z4, boolean z5) {
        List list;
        boolean zB;
        int i5;
        int iQ = h4.q(i4);
        int i6 = i4 + iQ;
        int iF = h4.f(h4.f1885b, h4.p(i4));
        int iF2 = h4.f(h4.f1885b, h4.p(i6));
        int i7 = iF2 - iF;
        boolean z6 = i4 >= 0 && (h4.f1885b[(h4.p(i4) * 5) + 1] & 201326592) != 0;
        h5.r(iQ);
        h5.s(i7, h5.f1903t);
        if (h4.f1890g < i6) {
            h4.u(i6);
        }
        if (h4.f1894k < iF2) {
            h4.v(iF2, i6);
        }
        int[] iArr = h5.f1885b;
        int i8 = h5.f1903t;
        int i9 = i8 * 5;
        p067r2.k.x(i9, i4 * 5, i6 * 5, h4.f1885b, iArr);
        Object[] objArr = h5.f1886c;
        int i10 = h5.f1892i;
        p067r2.k.y(i10, iF, iF2, h4.f1886c, objArr);
        int i11 = h5.f1905v;
        iArr[i9 + 2] = i11;
        int i12 = i8 - i4;
        int i13 = i8 + iQ;
        int iF3 = i10 - h5.f(iArr, i8);
        int i14 = h5.f1896m;
        int i15 = h5.f1895l;
        int length = objArr.length;
        boolean z7 = z6;
        int i16 = i14;
        int i17 = i8;
        while (i17 < i13) {
            if (i17 != i8) {
                int i18 = (i17 * 5) + 2;
                iArr[i18] = iArr[i18] + i12;
            }
            int i19 = i13;
            iArr[(i17 * 5) + 4] = H0.h(h5.f(iArr, i17) + iF3, i16 < i17 ? 0 : h5.f1894k, i15, length);
            if (i17 == i16) {
                i16++;
            }
            i17++;
            i8 = i8;
            i13 = i19;
        }
        int i20 = i8;
        int i21 = i13;
        h5.f1896m = i16;
        int iQ2 = q(h4.f1887d, i4, h4.n());
        int iQ3 = q(h4.f1887d, i6, h4.n());
        if (iQ2 < iQ3) {
            ArrayList arrayList = h4.f1887d;
            ArrayList arrayList2 = new ArrayList(iQ3 - iQ2);
            for (int i22 = iQ2; i22 < iQ3; i22++) {
                C0101c c0101c = (C0101c) arrayList.get(i22);
                c0101c.f1989a += i12;
                arrayList2.add(c0101c);
            }
            h5.f1887d.addAll(q(h5.f1887d, h5.f1903t, h5.n()), arrayList2);
            arrayList.subList(iQ2, iQ3).clear();
            list = arrayList2;
        } else {
            list = p067r2.t.f10570d;
        }
        if (!list.isEmpty()) {
            HashMap map = h4.f1888e;
            HashMap map2 = h5.f1888e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i23 = 0; i23 < size; i23++) {
                }
            }
        }
        int i24 = h5.f1905v;
        h5.G(i11);
        int iX = h4.x(h4.f1885b, i4);
        if (!z5) {
            i5 = 1;
            zB = false;
        } else if (z3) {
            boolean z8 = iX >= 0;
            if (z8) {
                h4.H();
                h4.a(iX - h4.f1903t);
                h4.H();
            }
            h4.a(i4 - h4.f1903t);
            boolean zA = h4.A();
            if (z8) {
                h4.D();
                h4.i();
                h4.D();
                h4.i();
            }
            zB = zA;
            i5 = 1;
        } else {
            zB = h4.B(i4, iQ);
            i5 = 1;
            h4.C(iF, i7, i4 - 1);
        }
        if (zB) {
            y("Unexpectedly removed anchors");
            throw null;
        }
        h5.f1898o += p(iArr, i20) ? i5 : r(iArr, i20);
        if (z4) {
            h5.f1903t = i21;
            h5.f1892i = i10 + i7;
        }
        if (z7) {
            h5.L(i11);
        }
        return list;
    }

    public static final C0108f0 L(float f4) {
        int i4 = AbstractC0099b.f1987b;
        return new C0108f0(f4);
    }

    public static final C0110g0 M(int i4) {
        int i5 = AbstractC0099b.f1987b;
        return new C0110g0(i4);
    }

    public static final C0116j0 N(Object obj, M0 m4) {
        int i4 = AbstractC0099b.f1987b;
        return new C0116j0(obj, m4);
    }

    public static final Object P(InterfaceC0124n0 interfaceC0124n0, AbstractC0128p0 abstractC0128p0) {
        E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>", abstractC0128p0);
        R.d dVar = (R.d) interfaceC0124n0;
        Object objB = dVar.get(abstractC0128p0);
        if (objB == null) {
            objB = abstractC0128p0.b();
        }
        return ((a1) objB).a(dVar);
    }

    public static final C0123n Q(C0127p c0127p) {
        c0127p.T(206, f1994e);
        if (c0127p.f2058O) {
            H0 h4 = c0127p.f2051H;
            int i4 = h4.f1905v;
            int iP = h4.p(i4);
            int[] iArr = h4.f1885b;
            int i5 = (iP * 5) + 1;
            int i6 = iArr[i5];
            if ((i6 & androidx.media3.common.C.BUFFER_FLAG_FIRST_SAMPLE) == 0) {
                iArr[i5] = i6 | androidx.media3.common.C.BUFFER_FLAG_FIRST_SAMPLE;
                if (!k(iArr, iP)) {
                    h4.L(h4.x(h4.f1885b, i4));
                }
            }
        }
        Object objE = c0127p.E();
        C0121m c0121m = objE instanceof C0121m ? (C0121m) objE : null;
        if (c0121m == null) {
            c0121m = new C0121m(new C0123n(c0127p, c0127p.f2059P, c0127p.f2075p, c0127p.f2047B, c0127p.f2066g.f2136s));
            c0127p.g0(c0121m);
        }
        InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
        C0123n c0123n = c0121m.f2028d;
        c0123n.f2040f.setValue(interfaceC0124n0N);
        c0127p.q(false);
        return c0123n;
    }

    public static final InterfaceC0102c0 R(Object obj, C0127p c0127p) {
        Object objL = c0127p.L();
        if (objL == C0119l.f2024a) {
            objL = N(obj, W.f1975i);
            c0127p.f0(objL);
        }
        InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL;
        interfaceC0102c0.setValue(obj);
        return interfaceC0102c0;
    }

    public static final void S(H0 h4, C0134t c0134t) {
        int iO;
        int[] iArr = h4.f1885b;
        int i4 = h4.f1903t;
        int iF = h4.f(iArr, h4.p(h4.q(i4) + i4));
        for (int iF2 = h4.f(h4.f1885b, h4.p(h4.f1903t)); iF2 < iF; iF2++) {
            Object obj = h4.f1886c[h4.g(iF2)];
            int iC = -1;
            if (obj instanceof InterfaceC0115j) {
                int iO2 = h4.o() - iF2;
                InterfaceC0115j interfaceC0115j = (InterfaceC0115j) obj;
                p041l.D d4 = (p041l.D) c0134t.f2111g;
                if (d4 == null) {
                    int i5 = p041l.H.f8723a;
                    d4 = new p041l.D();
                    c0134t.f2111g = d4;
                }
                d4.f8716b[d4.d(interfaceC0115j)] = interfaceC0115j;
                c0134t.h(iO2, -1, -1, interfaceC0115j);
            }
            if (obj instanceof B0) {
                int iO3 = h4.o() - iF2;
                B0 b4 = (B0) obj;
                C0101c c0101c = b4.f1832b;
                if (c0101c == null || !c0101c.a()) {
                    iO = -1;
                } else {
                    iC = h4.c(c0101c);
                    iO = h4.o() - h4.f(h4.f1885b, h4.p(h4.q(iC) + iC));
                }
                c0134t.h(iO3, iC, iO, b4.f1831a);
            }
            if (obj instanceof C0133s0) {
                ((C0133s0) obj).d();
            }
        }
        h4.A();
    }

    public static final void T(boolean z3) {
        if (z3) {
            return;
        }
        y("Check failed");
        throw null;
    }

    public static final int U(ArrayList arrayList, int i4, int i5) {
        int size = arrayList.size() - 1;
        int i6 = 0;
        while (i6 <= size) {
            int i7 = (i6 + size) >>> 1;
            int i8 = ((C0101c) arrayList.get(i7)).f1989a;
            if (i8 < 0) {
                i8 += i5;
            }
            int iF = E2.l.f(i8, i4);
            if (iF < 0) {
                i6 = i7 + 1;
            } else {
                if (iF <= 0) {
                    return i7;
                }
                size = i7 - 1;
            }
        }
        return -(i6 + 1);
    }

    public static final void V(D2.e eVar, C0127p c0127p, Object obj) {
        if (c0127p.f2058O || !E2.l.a(c0127p.L(), obj)) {
            c0127p.f0(obj);
            c0127p.b(obj, eVar);
        }
    }

    public static final A.G W(D2.a aVar) {
        return new A.G(new V0(aVar, null));
    }

    public static final void X(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void Y(String str) {
        throw new IllegalStateException(str);
    }

    public static final int Z(int i4) {
        int i5 = 306783378 & i4;
        int i6 = 613566756 & i4;
        return (i4 & (-920350135)) | (i6 >> 1) | i5 | ((i5 << 1) & i6);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(C0130q0 c0130q0, R.a aVar, C0127p c0127p, int i4) {
        a1 a1Var;
        InterfaceC0124n0 dVar;
        boolean z3;
        InterfaceC0124n0 interfaceC0124n0;
        C0133s0 c0133s0U;
        InterfaceC0124n0 interfaceC0124n1;
        R.d dVar2;
        N1.h hVarU;
        InterfaceC0124n0 dVar3;
        c0127p.X(-1350970552);
        InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
        c0127p.T(201, f1991b);
        Object objL = c0127p.L();
        if (E2.l.a(objL, C0119l.f2024a)) {
            a1Var = null;
        } else {
            E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>", objL);
            a1Var = (a1) objL;
        }
        AbstractC0128p0 abstractC0128p0 = c0130q0.f2087a;
        Object objC = abstractC0128p0.c(c0130q0, a1Var);
        boolean zEquals = objC.equals(a1Var);
        if (!zEquals) {
            c0127p.f0(objC);
        }
        if (!c0127p.f2058O) {
            E0 e4 = c0127p.f2049F;
            Object objB = e4.b(e4.f1848b, e4.f1853g);
            E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap", objB);
            InterfaceC0124n0 interfaceC0124n2 = (InterfaceC0124n0) objB;
            if (!(c0127p.C() && zEquals) && (c0130q0.f2092f || !((R.d) interfaceC0124n0N).containsKey(abstractC0128p0))) {
                R.d dVar4 = (R.d) interfaceC0124n0N;
                dVar4.getClass();
                N1.h hVarU2 = dVar4.f2654d.u(abstractC0128p0.hashCode(), 0, abstractC0128p0, objC);
                dVar = dVar4;
                if (hVarU2 != null) {
                    dVar = new R.d((O.m) hVarU2.f2612f, dVar4.f2655e + hVarU2.f2611e);
                }
            } else {
                dVar = interfaceC0124n2;
            }
            interfaceC0124n1 = dVar;
            if (c0127p.f2083x || interfaceC0124n2 != dVar) {
                z3 = true;
                interfaceC0124n0 = dVar;
            }
            if (z3 && !c0127p.f2058O) {
                c0127p.J(interfaceC0124n0);
            }
            boolean z4 = c0127p.f2081v;
            O o4 = c0127p.f2082w;
            o4.b(z4 ? 1 : 0);
            c0127p.f2081v = z3;
            c0127p.f2053J = interfaceC0124n0;
            c0127p.R(202, 0, f1992c, interfaceC0124n0);
            aVar.invoke(c0127p, Integer.valueOf((i4 >> 3) & 14));
            c0127p.q(false);
            c0127p.q(false);
            c0127p.f2081v = o4.a() != 0;
            c0127p.f2053J = null;
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new C.Q(i4, 3, c0130q0, aVar);
            }
        }
        if (c0130q0.f2092f) {
            dVar2 = (R.d) interfaceC0124n0N;
            dVar2.getClass();
            hVarU = dVar2.f2654d.u(abstractC0128p0.hashCode(), 0, abstractC0128p0, objC);
            dVar3 = dVar2;
            if (hVarU != null) {
                dVar3 = new R.d((O.m) hVarU.f2612f, dVar2.f2655e + hVarU.f2611e);
            }
        } else {
            boolean zContainsKey = ((R.d) interfaceC0124n0N).containsKey(abstractC0128p0);
            dVar3 = interfaceC0124n0N;
            if (!zContainsKey) {
                dVar2 = (R.d) interfaceC0124n0N;
                dVar2.getClass();
                hVarU = dVar2.f2654d.u(abstractC0128p0.hashCode(), 0, abstractC0128p0, objC);
                dVar3 = dVar2;
                if (hVarU != null) {
                    dVar3 = new R.d((O.m) hVarU.f2612f, dVar2.f2655e + hVarU.f2611e);
                }
            }
        }
        c0127p.f2052I = true;
        interfaceC0124n1 = dVar3;
        z3 = false;
        interfaceC0124n0 = interfaceC0124n1;
        if (z3) {
            c0127p.J(interfaceC0124n0);
        }
        boolean z5 = c0127p.f2081v;
        O o5 = c0127p.f2082w;
        o5.b(z5 ? 1 : 0);
        c0127p.f2081v = z3;
        c0127p.f2053J = interfaceC0124n0;
        c0127p.R(202, 0, f1992c, interfaceC0124n0);
        aVar.invoke(c0127p, Integer.valueOf((i4 >> 3) & 14));
        c0127p.q(false);
        c0127p.q(false);
        c0127p.f2081v = o5.a() != 0;
        c0127p.f2053J = null;
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C.Q(i4, 3, c0130q0, aVar);
        }
    }

    public static final R.d a0(C0130q0[] c0130q0Arr, InterfaceC0124n0 interfaceC0124n0, InterfaceC0124n0 interfaceC0124n1) {
        R.c cVar = new R.c(R.d.f3025g);
        for (C0130q0 c0130q0 : c0130q0Arr) {
            AbstractC0128p0 abstractC0128p0 = c0130q0.f2087a;
            if (c0130q0.f2092f || !((R.d) interfaceC0124n0).containsKey(abstractC0128p0)) {
                cVar.put(abstractC0128p0, abstractC0128p0.c(c0130q0, (a1) ((R.d) interfaceC0124n1).get(abstractC0128p0)));
            }
        }
        return cVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(C0130q0[] c0130q0Arr, R.a aVar, C0127p c0127p, int i4) {
        InterfaceC0124n0 interfaceC0124n0E0;
        boolean z3;
        C0133s0 c0133s0U;
        c0127p.X(-1390796515);
        InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
        c0127p.T(201, f1991b);
        if (c0127p.f2058O) {
            interfaceC0124n0E0 = c0127p.e0(interfaceC0124n0N, a0(c0130q0Arr, interfaceC0124n0N, R.d.f3025g));
            c0127p.f2052I = true;
        } else {
            E0 e4 = c0127p.f2049F;
            Object objG = e4.g(e4.f1853g, 0);
            E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap", objG);
            InterfaceC0124n0 interfaceC0124n0 = (InterfaceC0124n0) objG;
            E0 e5 = c0127p.f2049F;
            Object objG2 = e5.g(e5.f1853g, 1);
            E2.l.c("null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap", objG2);
            InterfaceC0124n0 interfaceC0124n1 = (InterfaceC0124n0) objG2;
            R.d dVarA0 = a0(c0130q0Arr, interfaceC0124n0N, interfaceC0124n1);
            if (!c0127p.C() || c0127p.f2083x || !interfaceC0124n1.equals(dVarA0)) {
                interfaceC0124n0E0 = c0127p.e0(interfaceC0124n0N, dVarA0);
                if (c0127p.f2083x || !E2.l.a(interfaceC0124n0E0, interfaceC0124n0)) {
                    z3 = true;
                }
                if (z3 && !c0127p.f2058O) {
                    c0127p.J(interfaceC0124n0E0);
                }
                boolean z4 = c0127p.f2081v;
                O o4 = c0127p.f2082w;
                o4.b(z4 ? 1 : 0);
                c0127p.f2081v = z3;
                c0127p.f2053J = interfaceC0124n0E0;
                c0127p.R(202, 0, f1992c, interfaceC0124n0E0);
                aVar.invoke(c0127p, Integer.valueOf((i4 >> 3) & 14));
                c0127p.q(false);
                c0127p.q(false);
                c0127p.f2081v = o4.a() != 0;
                c0127p.f2053J = null;
                c0133s0U = c0127p.u();
                if (c0133s0U != null) {
                    c0133s0U.f2101d = new C.Q(i4, 2, c0130q0Arr, aVar);
                }
            }
            c0127p.f2070k = c0127p.f2049F.l() + c0127p.f2070k;
            interfaceC0124n0E0 = interfaceC0124n0;
        }
        z3 = false;
        if (z3) {
            c0127p.J(interfaceC0124n0E0);
        }
        boolean z5 = c0127p.f2081v;
        O o5 = c0127p.f2082w;
        o5.b(z5 ? 1 : 0);
        c0127p.f2081v = z3;
        c0127p.f2053J = interfaceC0124n0E0;
        c0127p.R(202, 0, f1992c, interfaceC0124n0E0);
        aVar.invoke(c0127p, Integer.valueOf((i4 >> 3) & 14));
        c0127p.q(false);
        c0127p.q(false);
        c0127p.f2081v = o5.a() != 0;
        c0127p.f2053J = null;
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C.Q(i4, 2, c0130q0Arr, aVar);
        }
    }

    public static final void c(Object obj, D2.c cVar, C0127p c0127p) {
        boolean zG = c0127p.g(obj);
        Object objL = c0127p.L();
        if (zG || objL == C0119l.f2024a) {
            objL = new H(cVar);
            c0127p.f0(objL);
        }
    }

    public static final void d(Object obj, Object obj2, D2.c cVar, C0127p c0127p) {
        boolean zG = c0127p.g(obj) | c0127p.g(obj2);
        Object objL = c0127p.L();
        if (zG || objL == C0119l.f2024a) {
            objL = new H(cVar);
            c0127p.f0(objL);
        }
    }

    public static final void e(Object obj, Object obj2, Object obj3, D2.c cVar, C0127p c0127p) {
        boolean zG = c0127p.g(obj) | c0127p.g(obj2) | c0127p.g(obj3);
        Object objL = c0127p.L();
        if (zG || objL == C0119l.f2024a) {
            objL = new H(cVar);
            c0127p.f0(objL);
        }
    }

    public static final void f(Object[] objArr, D2.c cVar, C0127p c0127p) {
        boolean zG = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zG |= c0127p.g(obj);
        }
        Object objL = c0127p.L();
        if (zG || objL == C0119l.f2024a) {
            c0127p.f0(new H(cVar));
        }
    }

    public static final void g(D2.e eVar, C0127p c0127p, Object obj) {
        p079u2.i iVarH = c0127p.f2061b.h();
        boolean zG = c0127p.g(obj);
        Object objL = c0127p.L();
        if (zG || objL == C0119l.f2024a) {
            objL = new T(iVarH, eVar);
            c0127p.f0(objL);
        }
    }

    public static final void h(Object obj, Object obj2, D2.e eVar, C0127p c0127p) {
        p079u2.i iVarH = c0127p.f2061b.h();
        boolean zG = c0127p.g(obj) | c0127p.g(obj2);
        Object objL = c0127p.L();
        if (zG || objL == C0119l.f2024a) {
            objL = new T(iVarH, eVar);
            c0127p.f0(objL);
        }
    }

    public static final void i(Object obj, Object obj2, Object obj3, D2.e eVar, C0127p c0127p) {
        p079u2.i iVarH = c0127p.f2061b.h();
        boolean zG = c0127p.g(obj) | c0127p.g(obj2) | c0127p.g(obj3);
        Object objL = c0127p.L();
        if (zG || objL == C0119l.f2024a) {
            objL = new T(iVarH, eVar);
            c0127p.f0(objL);
        }
    }

    public static final void j(D2.a aVar, C0127p c0127p) {
        C0153a c0153a = c0127p.f2055L.f2342b;
        c0153a.getClass();
        K.v vVar = K.v.f2377c;
        K.D d4 = c0153a.f2340p;
        d4.j0(vVar);
        p3.d.Q(d4, 0, aVar);
        int i4 = d4.f2338v;
        int i5 = vVar.f2330a;
        int iC0 = K.D.c0(d4, i5);
        int i6 = vVar.f2331b;
        if (i4 == iC0 && d4.f2339w == K.D.c0(d4, i6)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            if (((1 << i8) & d4.f2338v) != 0) {
                if (i7 > 0) {
                    sb.append(", ");
                }
                sb.append(vVar.b(i8));
                i7++;
            }
        }
        String string = sb.toString();
        StringBuilder sbO = B.j.o(string, "StringBuilder().apply(builderAction).toString()");
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            if (((1 << i10) & d4.f2339w) != 0) {
                if (i7 > 0) {
                    sbO.append(", ");
                }
                sbO.append(vVar.c(i10));
                i9++;
            }
        }
        String string2 = sbO.toString();
        E2.l.d("StringBuilder().apply(builderAction).toString()", string2);
        StringBuilder sb2 = new StringBuilder("Error while pushing ");
        sb2.append(vVar);
        sb2.append(". Not all arguments were provided. Missing ");
        B.j.x(sb2, i7, " int arguments (", string, ") and ");
        B.j.z(sb2, i9, " object arguments (", string2, ").");
        throw null;
    }

    public static final boolean k(int[] iArr, int i4) {
        return (iArr[(i4 * 5) + 1] & androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON) != 0;
    }

    public static final int l(int[] iArr, int i4) {
        return iArr[(i4 * 5) + 4];
    }

    public static final int m(int[] iArr, int i4) {
        return iArr[(i4 * 5) + 3];
    }

    public static final boolean n(int[] iArr, int i4) {
        return (iArr[(i4 * 5) + 1] & 268435456) != 0;
    }

    public static final boolean o(int[] iArr, int i4) {
        return (iArr[(i4 * 5) + 1] & androidx.media3.common.C.BUFFER_FLAG_LAST_SAMPLE) != 0;
    }

    public static final boolean p(int[] iArr, int i4) {
        return (iArr[(i4 * 5) + 1] & 1073741824) != 0;
    }

    public static final int q(ArrayList arrayList, int i4, int i5) {
        int iU = U(arrayList, i4, i5);
        return iU >= 0 ? iU : -(iU + 1);
    }

    public static final int r(int[] iArr, int i4) {
        return iArr[(i4 * 5) + 1] & 67108863;
    }

    public static final int s(int[] iArr, int i4) {
        return iArr[(i4 * 5) + 2];
    }

    public static final void t(ArrayList arrayList, int i4, int i5) {
        int iG = G(i4, arrayList);
        if (iG < 0) {
            iG = -(iG + 1);
        }
        while (iG < arrayList.size() && ((P) arrayList.get(iG)).f1931b < i5) {
            arrayList.remove(iG);
        }
    }

    public static final int u(int[] iArr, int i4) {
        int i5 = i4 * 5;
        return A(iArr[i5 + 1] >> 28) + iArr[i5 + 4];
    }

    public static final void v(int i4, int i5, int[] iArr) {
        T(i5 >= 0);
        iArr[(i4 * 5) + 3] = i5;
    }

    public static final void w(int i4, int i5, int[] iArr) {
        T(i5 >= 0 && i5 < 67108863);
        int i6 = (i4 * 5) + 1;
        iArr[i6] = i5 | (iArr[i6] & (-67108864));
    }

    public static final InterfaceC0102c0 x(T2.O o4, C0127p c0127p) {
        p079u2.j jVar = p079u2.j.f11434d;
        Object value = o4.getValue();
        boolean zI = c0127p.i(jVar) | c0127p.i(o4);
        Object objL = c0127p.L();
        Object obj = C0119l.f2024a;
        if (zI || objL == obj) {
            objL = new T0(jVar, o4, null);
            c0127p.f0(objL);
        }
        D2.e eVar = (D2.e) objL;
        Object objL2 = c0127p.L();
        if (objL2 == obj) {
            objL2 = N(value, W.f1975i);
            c0127p.f0(objL2);
        }
        InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL2;
        boolean zI2 = c0127p.i(eVar);
        Object objL3 = c0127p.L();
        if (zI2 || objL3 == obj) {
            objL3 = new P0(eVar, interfaceC0102c0, null);
            c0127p.f0(objL3);
        }
        h(o4, jVar, (D2.e) objL3, c0127p);
        return interfaceC0102c0;
    }

    public static final void y(String str) {
        throw new C0117k(B.j.k("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void z(String str) {
        throw new C0117k(B.j.k("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }
}
