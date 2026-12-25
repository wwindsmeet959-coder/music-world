package D0;

import I0.AbstractC0095l;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.O;

/* JADX INFO: loaded from: classes.dex */
public final class y extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y f738f = new y(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y f739g = new y(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final y f740h = new y(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final y f741i = new y(1, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final y f742j = new y(1, 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final y f743k = new y(1, 5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final y f744l = new y(1, 6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final y f745m = new y(1, 7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final y f746n = new y(1, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final y f747o = new y(1, 9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final y f748p = new y(1, 10);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final y f749q = new y(1, 11);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final y f750r = new y(1, 12);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final y f751s = new y(1, 13);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final y f752t = new y(1, 14);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final y f753u = new y(1, 15);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final y f754v = new y(1, 16);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final y f755w = new y(1, 17);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final y f756x = new y(1, 18);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final y f757y = new y(1, 19);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final y f758z = new y(1, 20);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final y f737A = new y(1, 21);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(int i4, int i5) {
        super(i4);
        this.f759e = i5;
    }

    /* JADX WARN: Type inference failed for: r11v4, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r12v3, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r3v31, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r3v39, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r3v62, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r4v40, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r5v24, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r5v31, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r6v13, types: [D2.c, E2.m] */
    @Override // D2.c
    public final Object invoke(Object obj) {
        int i4 = 0;
        List list = null;
        b = null;
        B b4 = null;
        mVar = null;
        P0.m mVar = null;
        o = null;
        O o4 = null;
        nVar = null;
        O0.n nVar = null;
        h = null;
        H h4 = null;
        h = null;
        H h5 = null;
        c0051j = null;
        C0051j c0051j = null;
        c0052k = null;
        C0052k c0052k = null;
        k = null;
        K k4 = null;
        l = null;
        L l4 = null;
        b = null;
        B b5 = null;
        tVar = null;
        t tVar = null;
        list = null;
        switch (this.f759e) {
            case 0:
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list2 = (List) obj;
                Object obj2 = list2.get(1);
                A.A a3 = A.f563a;
                Boolean bool = Boolean.FALSE;
                List list3 = (E2.l.a(obj2, bool) || obj2 == null) ? null : (List) ((D2.c) a3.f2f).invoke(obj2);
                Object obj3 = list2.get(2);
                List list4 = (E2.l.a(obj3, bool) || obj3 == null) ? null : (List) ((D2.c) a3.f2f).invoke(obj3);
                Object obj4 = list2.get(0);
                String str = obj4 != null ? (String) obj4 : null;
                E2.l.b(str);
                if (list3 == null || list3.isEmpty()) {
                    list3 = null;
                }
                if (list4 == null || list4.isEmpty()) {
                    list4 = null;
                }
                Object obj5 = list2.get(3);
                if (!E2.l.a(obj5, bool) && obj5 != null) {
                    list = (List) ((D2.c) a3.f2f).invoke(obj5);
                }
                return new C0048g(str, list3, list4, list);
            case 1:
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list5 = (List) obj;
                ArrayList arrayList = new ArrayList(list5.size());
                int size = list5.size();
                while (i4 < size) {
                    Object obj6 = list5.get(i4);
                    C0046e c0046e = (E2.l.a(obj6, Boolean.FALSE) || obj6 == null) ? null : (C0046e) ((D2.c) A.f564b.f2f).invoke(obj6);
                    E2.l.b(c0046e);
                    arrayList.add(c0046e);
                    i4++;
                }
                return arrayList;
            case 2:
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list6 = (List) obj;
                Object obj7 = list6.get(0);
                EnumC0050i enumC0050i = obj7 != null ? (EnumC0050i) obj7 : null;
                E2.l.b(enumC0050i);
                Object obj8 = list6.get(2);
                Integer num = obj8 != null ? (Integer) obj8 : null;
                E2.l.b(num);
                int iIntValue = num.intValue();
                Object obj9 = list6.get(3);
                Integer num2 = obj9 != null ? (Integer) obj9 : null;
                E2.l.b(num2);
                int iIntValue2 = num2.intValue();
                Object obj10 = list6.get(4);
                String str2 = obj10 != null ? (String) obj10 : null;
                E2.l.b(str2);
                switch (enumC0050i.ordinal()) {
                    case 0:
                        Object obj11 = list6.get(1);
                        A.A a4 = A.f569g;
                        if (!E2.l.a(obj11, Boolean.FALSE) && obj11 != null) {
                            tVar = (t) ((D2.c) a4.f2f).invoke(obj11);
                        }
                        E2.l.b(tVar);
                        return new C0046e(tVar, iIntValue, iIntValue2, str2);
                    case 1:
                        Object obj12 = list6.get(1);
                        A.A a5 = A.f570h;
                        if (!E2.l.a(obj12, Boolean.FALSE) && obj12 != null) {
                            b5 = (B) ((D2.c) a5.f2f).invoke(obj12);
                        }
                        E2.l.b(b5);
                        return new C0046e(b5, iIntValue, iIntValue2, str2);
                    case 2:
                        Object obj13 = list6.get(1);
                        A.A a6 = A.f565c;
                        if (!E2.l.a(obj13, Boolean.FALSE) && obj13 != null) {
                            l4 = (L) ((D2.c) a6.f2f).invoke(obj13);
                        }
                        E2.l.b(l4);
                        return new C0046e(l4, iIntValue, iIntValue2, str2);
                    case 3:
                        Object obj14 = list6.get(1);
                        A.A a7 = A.f566d;
                        if (!E2.l.a(obj14, Boolean.FALSE) && obj14 != null) {
                            k4 = (K) ((D2.c) a7.f2f).invoke(obj14);
                        }
                        E2.l.b(k4);
                        return new C0046e(k4, iIntValue, iIntValue2, str2);
                    case 4:
                        Object obj15 = list6.get(1);
                        A.A a8 = A.f567e;
                        if (!E2.l.a(obj15, Boolean.FALSE) && obj15 != null) {
                            c0052k = (C0052k) ((D2.c) a8.f2f).invoke(obj15);
                        }
                        E2.l.b(c0052k);
                        return new C0046e(c0052k, iIntValue, iIntValue2, str2);
                    case 5:
                        Object obj16 = list6.get(1);
                        A.A a9 = A.f568f;
                        if (!E2.l.a(obj16, Boolean.FALSE) && obj16 != null) {
                            c0051j = (C0051j) ((D2.c) a9.f2f).invoke(obj16);
                        }
                        E2.l.b(c0051j);
                        return new C0046e(c0051j, iIntValue, iIntValue2, str2);
                    case 6:
                        Object obj17 = list6.get(1);
                        String str3 = obj17 != null ? (String) obj17 : null;
                        E2.l.b(str3);
                        return new C0046e(str3, iIntValue, iIntValue2, str2);
                    default:
                        throw new B1.c();
                }
            case 3:
                E2.l.c("null cannot be cast to non-null type kotlin.Float", obj);
                return new O0.a(((Float) obj).floatValue());
            case 4:
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list7 = (List) obj;
                Object obj18 = list7.get(0);
                String str4 = obj18 != null ? (String) obj18 : null;
                E2.l.b(str4);
                Object obj19 = list7.get(1);
                A.A a10 = A.f571i;
                if (!E2.l.a(obj19, Boolean.FALSE) && obj19 != null) {
                    h5 = (H) ((D2.c) a10.f2f).invoke(obj19);
                }
                return new C0051j(str4, h5);
            case 5:
                if (E2.l.a(obj, Boolean.FALSE)) {
                    return new C0518u(C0518u.f7299h);
                }
                E2.l.c("null cannot be cast to non-null type kotlin.Int", obj);
                return new C0518u(AbstractC0514p.c(((Integer) obj).intValue()));
            case 6:
                E2.l.c("null cannot be cast to non-null type kotlin.Int", obj);
                return new I0.y(((Integer) obj).intValue());
            case 7:
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list8 = (List) obj;
                Object obj20 = list8.get(0);
                String str5 = obj20 != null ? (String) obj20 : null;
                E2.l.b(str5);
                Object obj21 = list8.get(1);
                A.A a11 = A.f571i;
                if (!E2.l.a(obj21, Boolean.FALSE) && obj21 != null) {
                    h4 = (H) ((D2.c) a11.f2f).invoke(obj21);
                }
                return new C0052k(str5, h4);
            case 8:
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list9 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list9.size());
                int size2 = list9.size();
                while (i4 < size2) {
                    Object obj22 = list9.get(i4);
                    K0.a aVar = (E2.l.a(obj22, Boolean.FALSE) || obj22 == null) ? null : (K0.a) ((D2.c) A.f582t.f2f).invoke(obj22);
                    E2.l.b(aVar);
                    arrayList2.add(aVar);
                    i4++;
                }
                return new K0.b(arrayList2);
            case 9:
                E2.l.c("null cannot be cast to non-null type kotlin.String", obj);
                String str6 = (String) obj;
                K0.c.f2386a.getClass();
                Locale localeForLanguageTag = Locale.forLanguageTag(str6);
                if (E2.l.a(localeForLanguageTag.toLanguageTag(), androidx.media3.common.C.LANGUAGE_UNDETERMINED)) {
                    Log.e("Locale", "The language tag " + str6 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new K0.a(localeForLanguageTag);
            case 10:
                if (E2.l.a(obj, Boolean.FALSE)) {
                    return new p005b0.c(9205357640488583168L);
                }
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list10 = (List) obj;
                Object obj23 = list10.get(0);
                Float f4 = obj23 != null ? (Float) obj23 : null;
                E2.l.b(f4);
                float fFloatValue = f4.floatValue();
                Object obj24 = list10.get(1);
                Float f5 = obj24 != null ? (Float) obj24 : null;
                E2.l.b(f5);
                return new p005b0.c(p000a.a.P(fFloatValue, f5.floatValue()));
            case 11:
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list11 = (List) obj;
                Object obj25 = list11.get(0);
                O0.g gVar = obj25 != null ? (O0.g) obj25 : null;
                E2.l.b(gVar);
                Object obj26 = list11.get(1);
                O0.i iVar = obj26 != null ? (O0.i) obj26 : null;
                E2.l.b(iVar);
                Object obj27 = list11.get(2);
                P0.n[] nVarArr = P0.m.f2775b;
                z zVar = A.f579q;
                Boolean bool2 = Boolean.FALSE;
                P0.m mVar2 = ((E2.l.a(obj27, bool2) && zVar == null) || obj27 == null) ? null : (P0.m) zVar.f761e.invoke(obj27);
                E2.l.b(mVar2);
                Object obj28 = list11.get(3);
                O0.n nVar2 = O0.n.f2707c;
                A.A a12 = A.f574l;
                if (!E2.l.a(obj28, bool2) && obj28 != null) {
                    nVar = (O0.n) ((D2.c) a12.f2f).invoke(obj28);
                }
                return new t(gVar.f2695a, iVar.f2700a, mVar2.f2777a, nVar, null, null, 0, Integer.MIN_VALUE, null);
            case 12:
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list12 = (List) obj;
                Object obj29 = list12.get(0);
                int i5 = C0518u.f7300i;
                z zVar2 = A.f578p;
                Boolean bool3 = Boolean.FALSE;
                C0518u c0518u = ((E2.l.a(obj29, bool3) && zVar2 == null) || obj29 == null) ? null : (C0518u) zVar2.f761e.invoke(obj29);
                E2.l.b(c0518u);
                Object obj30 = list12.get(1);
                z zVar3 = A.f580r;
                p005b0.c cVar = ((E2.l.a(obj30, bool3) && zVar3 == null) || obj30 == null) ? null : (p005b0.c) zVar3.f761e.invoke(obj30);
                E2.l.b(cVar);
                Object obj31 = list12.get(2);
                Float f6 = obj31 != null ? (Float) obj31 : null;
                E2.l.b(f6);
                return new O(c0518u.f7301a, cVar.f7060a, f6.floatValue());
            case 13:
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list13 = (List) obj;
                Object obj32 = list13.get(0);
                int i6 = C0518u.f7300i;
                z zVar4 = A.f578p;
                Boolean bool4 = Boolean.FALSE;
                C0518u c0518u2 = ((E2.l.a(obj32, bool4) && zVar4 == null) || obj32 == null) ? null : (C0518u) zVar4.f761e.invoke(obj32);
                E2.l.b(c0518u2);
                Object obj33 = list13.get(1);
                P0.n[] nVarArr2 = P0.m.f2775b;
                z zVar5 = A.f579q;
                P0.m mVar3 = ((E2.l.a(obj33, bool4) && zVar5 == null) || obj33 == null) ? null : (P0.m) zVar5.f761e.invoke(obj33);
                E2.l.b(mVar3);
                Object obj34 = list13.get(2);
                I0.y yVar = I0.y.f1769e;
                I0.y yVar2 = (E2.l.a(obj34, bool4) || obj34 == null) ? null : (I0.y) ((D2.c) A.f575m.f2f).invoke(obj34);
                Object obj35 = list13.get(3);
                I0.s sVar = obj35 != null ? (I0.s) obj35 : null;
                Object obj36 = list13.get(4);
                I0.t tVar2 = obj36 != null ? (I0.t) obj36 : null;
                Object obj37 = list13.get(6);
                String str7 = obj37 != null ? (String) obj37 : null;
                Object obj38 = list13.get(7);
                P0.m mVar4 = ((E2.l.a(obj38, bool4) && zVar5 == null) || obj38 == null) ? null : (P0.m) zVar5.f761e.invoke(obj38);
                E2.l.b(mVar4);
                Object obj39 = list13.get(8);
                O0.a aVar2 = (E2.l.a(obj39, bool4) || obj39 == null) ? null : (O0.a) ((D2.c) A.f576n.f2f).invoke(obj39);
                Object obj40 = list13.get(9);
                O0.m mVar5 = (E2.l.a(obj40, bool4) || obj40 == null) ? null : (O0.m) ((D2.c) A.f573k.f2f).invoke(obj40);
                Object obj41 = list13.get(10);
                K0.b bVar = K0.b.f2383f;
                K0.b bVar2 = (E2.l.a(obj41, bool4) || obj41 == null) ? null : (K0.b) ((D2.c) A.f581s.f2f).invoke(obj41);
                Object obj42 = list13.get(11);
                C0518u c0518u3 = ((E2.l.a(obj42, bool4) && zVar4 == null) || obj42 == null) ? null : (C0518u) zVar4.f761e.invoke(obj42);
                E2.l.b(c0518u3);
                Object obj43 = list13.get(12);
                O0.h hVar = (E2.l.a(obj43, bool4) || obj43 == null) ? null : (O0.h) ((D2.c) A.f572j.f2f).invoke(obj43);
                Object obj44 = list13.get(13);
                O o5 = O.f7235d;
                A.A a13 = A.f577o;
                if (!E2.l.a(obj44, bool4) && obj44 != null) {
                    o4 = (O) ((D2.c) a13.f2f).invoke(obj44);
                }
                return new B(c0518u2.f7301a, mVar3.f2777a, yVar2, sVar, tVar2, (AbstractC0095l) null, str7, mVar4.f2777a, aVar2, mVar5, bVar2, c0518u3.f7301a, hVar, o4, 49184);
            case 14:
                E2.l.c("null cannot be cast to non-null type kotlin.Int", obj);
                return new O0.h(((Integer) obj).intValue());
            case 15:
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>", obj);
                List list14 = (List) obj;
                return new O0.m(((Number) list14.get(0)).floatValue(), ((Number) list14.get(1)).floatValue());
            case 16:
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list15 = (List) obj;
                Object obj45 = list15.get(0);
                P0.n[] nVarArr3 = P0.m.f2775b;
                z zVar6 = A.f579q;
                Boolean bool5 = Boolean.FALSE;
                P0.m mVar6 = ((E2.l.a(obj45, bool5) && zVar6 == null) || obj45 == null) ? null : (P0.m) zVar6.f761e.invoke(obj45);
                E2.l.b(mVar6);
                Object obj46 = list15.get(1);
                if ((!E2.l.a(obj46, bool5) || zVar6 != null) && obj46 != null) {
                    mVar = (P0.m) zVar6.f761e.invoke(obj46);
                }
                E2.l.b(mVar);
                return new O0.n(mVar6.f2777a, mVar.f2777a);
            case 17:
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                List list16 = (List) obj;
                Object obj47 = list16.get(0);
                A.A a14 = A.f570h;
                Boolean bool6 = Boolean.FALSE;
                B b6 = (E2.l.a(obj47, bool6) || obj47 == null) ? null : (B) ((D2.c) a14.f2f).invoke(obj47);
                Object obj48 = list16.get(1);
                B b7 = (E2.l.a(obj48, bool6) || obj48 == null) ? null : (B) ((D2.c) a14.f2f).invoke(obj48);
                Object obj49 = list16.get(2);
                B b8 = (E2.l.a(obj49, bool6) || obj49 == null) ? null : (B) ((D2.c) a14.f2f).invoke(obj49);
                Object obj50 = list16.get(3);
                if (!E2.l.a(obj50, bool6) && obj50 != null) {
                    b4 = (B) ((D2.c) a14.f2f).invoke(obj50);
                }
                return new H(b6, b7, b8, b4);
            case 18:
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list17 = (List) obj;
                Object obj51 = list17.get(0);
                Integer num3 = obj51 != null ? (Integer) obj51 : null;
                E2.l.b(num3);
                int iIntValue3 = num3.intValue();
                Object obj52 = list17.get(1);
                Integer num4 = obj52 != null ? (Integer) obj52 : null;
                E2.l.b(num4);
                return new I(p046m0.d.p(iIntValue3, num4.intValue()));
            case 19:
                if (E2.l.a(obj, Boolean.FALSE)) {
                    return new P0.m(P0.m.f2776c);
                }
                E2.l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>", obj);
                List list18 = (List) obj;
                Object obj53 = list18.get(0);
                Float f7 = obj53 != null ? (Float) obj53 : null;
                E2.l.b(f7);
                float fFloatValue2 = f7.floatValue();
                Object obj54 = list18.get(1);
                P0.n nVar3 = obj54 != null ? (P0.n) obj54 : null;
                E2.l.b(nVar3);
                return new P0.m(p3.l.W(fFloatValue2, nVar3.f2778a));
            case 20:
                String str8 = obj != null ? (String) obj : null;
                E2.l.b(str8);
                return new K(str8);
            default:
                String str9 = obj != null ? (String) obj : null;
                E2.l.b(str9);
                return new L(str9);
        }
    }
}
