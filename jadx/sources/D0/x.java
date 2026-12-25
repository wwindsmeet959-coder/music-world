package D0;

import java.util.ArrayList;
import java.util.List;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.O;

/* JADX INFO: loaded from: classes.dex */
public final class x extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final x f715f = new x(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f716g = new x(2, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f717h = new x(2, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f718i = new x(2, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x f719j = new x(2, 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x f720k = new x(2, 5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final x f721l = new x(2, 6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final x f722m = new x(2, 7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final x f723n = new x(2, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final x f724o = new x(2, 9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final x f725p = new x(2, 10);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final x f726q = new x(2, 11);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final x f727r = new x(2, 12);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final x f728s = new x(2, 13);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final x f729t = new x(2, 14);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final x f730u = new x(2, 15);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final x f731v = new x(2, 16);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final x f732w = new x(2, 17);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final x f733x = new x(2, 18);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final x f734y = new x(2, 19);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final x f735z = new x(2, 20);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final x f714A = new x(2, 21);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(int i4, int i5) {
        super(i4);
        this.f736e = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        EnumC0050i enumC0050i;
        int i4 = 0;
        switch (this.f736e) {
            case 0:
                S.b bVar = (S.b) obj;
                C0048g c0048g = (C0048g) obj2;
                String str = c0048g.f655a;
                A.A a3 = A.f563a;
                List listB = c0048g.b();
                A.A a4 = A.f563a;
                Object objA = A.a(listB, a4, bVar);
                Object obj3 = c0048g.f657c;
                if (obj3 == null) {
                    obj3 = p067r2.t.f10570d;
                }
                return p067r2.m.r(str, objA, A.a(obj3, a4, bVar), A.a(c0048g.f658d, a4, bVar));
            case 1:
                S.b bVar2 = (S.b) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                while (i4 < size) {
                    arrayList.add(A.a((C0046e) list.get(i4), A.f564b, bVar2));
                    i4++;
                }
                return arrayList;
            case 2:
                S.b bVar3 = (S.b) obj;
                C0046e c0046e = (C0046e) obj2;
                Object obj4 = c0046e.f651a;
                if (obj4 instanceof t) {
                    enumC0050i = EnumC0050i.f660d;
                } else if (obj4 instanceof B) {
                    enumC0050i = EnumC0050i.f661e;
                } else if (obj4 instanceof L) {
                    enumC0050i = EnumC0050i.f662f;
                } else if (obj4 instanceof K) {
                    enumC0050i = EnumC0050i.f663g;
                } else if (obj4 instanceof C0052k) {
                    enumC0050i = EnumC0050i.f664h;
                } else {
                    enumC0050i = obj4 instanceof C0051j ? EnumC0050i.f665i : EnumC0050i.f666j;
                }
                int iOrdinal = enumC0050i.ordinal();
                Object objA2 = c0046e.f651a;
                switch (iOrdinal) {
                    case 0:
                        E2.l.c("null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle", objA2);
                        objA2 = A.a((t) objA2, A.f569g, bVar3);
                        break;
                    case 1:
                        E2.l.c("null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle", objA2);
                        objA2 = A.a((B) objA2, A.f570h, bVar3);
                        break;
                    case 2:
                        E2.l.c("null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation", objA2);
                        objA2 = A.a((L) objA2, A.f565c, bVar3);
                        break;
                    case 3:
                        E2.l.c("null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation", objA2);
                        objA2 = A.a((K) objA2, A.f566d, bVar3);
                        break;
                    case 4:
                        E2.l.c("null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url", objA2);
                        objA2 = A.a((C0052k) objA2, A.f567e, bVar3);
                        break;
                    case 5:
                        E2.l.c("null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable", objA2);
                        objA2 = A.a((C0051j) objA2, A.f568f, bVar3);
                        break;
                    case 6:
                        A.A a5 = A.f563a;
                        break;
                    default:
                        throw new B1.c();
                }
                return p067r2.m.r(enumC0050i, objA2, Integer.valueOf(c0046e.f652b), Integer.valueOf(c0046e.f653c), c0046e.f654d);
            case 3:
                return Float.valueOf(((O0.a) obj2).f2682a);
            case 4:
                C0051j c0051j = (C0051j) obj2;
                return p067r2.m.r(c0051j.f668a, A.a(c0051j.f669b, A.f571i, (S.b) obj));
            case 5:
                long j4 = ((C0518u) obj2).f7301a;
                return j4 == 16 ? Boolean.FALSE : Integer.valueOf(AbstractC0514p.F(j4));
            case 6:
                return Integer.valueOf(((I0.y) obj2).f1776d);
            case 7:
                C0052k c0052k = (C0052k) obj2;
                return p067r2.m.r(c0052k.f670a, A.a(c0052k.f671b, A.f571i, (S.b) obj));
            case 8:
                S.b bVar4 = (S.b) obj;
                List list2 = ((K0.b) obj2).f2384d;
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                while (i4 < size2) {
                    arrayList2.add(A.a((K0.a) list2.get(i4), A.f582t, bVar4));
                    i4++;
                }
                return arrayList2;
            case 9:
                return ((K0.a) obj2).f2382a.toLanguageTag();
            case 10:
                long j5 = ((p005b0.c) obj2).f7060a;
                if (p005b0.c.b(j5, 9205357640488583168L)) {
                    return Boolean.FALSE;
                }
                Float fValueOf = Float.valueOf(p005b0.c.d(j5));
                A.A a6 = A.f563a;
                return p067r2.m.r(fValueOf, Float.valueOf(p005b0.c.e(j5)));
            case 11:
                S.b bVar5 = (S.b) obj;
                t tVar = (t) obj2;
                O0.g gVar = new O0.g(tVar.f702a);
                A.A a7 = A.f563a;
                O0.i iVar = new O0.i(tVar.f703b);
                Object objA3 = A.a(new P0.m(tVar.f704c), A.f579q, bVar5);
                O0.n nVar = O0.n.f2707c;
                return p067r2.m.r(gVar, iVar, objA3, A.a(tVar.f705d, A.f574l, bVar5));
            case 12:
                S.b bVar6 = (S.b) obj;
                O o4 = (O) obj2;
                return p067r2.m.r(A.a(new C0518u(o4.f7236a), A.f578p, bVar6), A.a(new p005b0.c(o4.f7237b), A.f580r, bVar6), Float.valueOf(o4.f7238c));
            case 13:
                S.b bVar7 = (S.b) obj;
                B b4 = (B) obj2;
                C0518u c0518u = new C0518u(b4.f583a.b());
                z zVar = A.f578p;
                Object objA4 = A.a(c0518u, zVar, bVar7);
                P0.m mVar = new P0.m(b4.f584b);
                z zVar2 = A.f579q;
                Object objA5 = A.a(mVar, zVar2, bVar7);
                I0.y yVar = I0.y.f1769e;
                Object objA6 = A.a(b4.f585c, A.f575m, bVar7);
                Object objA7 = A.a(new P0.m(b4.f590h), zVar2, bVar7);
                Object objA8 = A.a(b4.f591i, A.f576n, bVar7);
                Object objA9 = A.a(b4.f592j, A.f573k, bVar7);
                K0.b bVar8 = K0.b.f2383f;
                Object objA10 = A.a(b4.f593k, A.f581s, bVar7);
                Object objA11 = A.a(new C0518u(b4.f594l), zVar, bVar7);
                Object objA12 = A.a(b4.f595m, A.f572j, bVar7);
                O o5 = O.f7235d;
                return p067r2.m.r(objA4, objA5, objA6, b4.f586d, b4.f587e, -1, b4.f589g, objA7, objA8, objA9, objA10, objA11, objA12, A.a(b4.f596n, A.f577o, bVar7));
            case 14:
                return Integer.valueOf(((O0.h) obj2).f2699a);
            case 15:
                O0.m mVar2 = (O0.m) obj2;
                return p067r2.m.r(Float.valueOf(mVar2.f2705a), Float.valueOf(mVar2.f2706b));
            case 16:
                S.b bVar9 = (S.b) obj;
                O0.n nVar2 = (O0.n) obj2;
                P0.m mVar3 = new P0.m(nVar2.f2708a);
                z zVar3 = A.f579q;
                return p067r2.m.r(A.a(mVar3, zVar3, bVar9), A.a(new P0.m(nVar2.f2709b), zVar3, bVar9));
            case 17:
                S.b bVar10 = (S.b) obj;
                H h4 = (H) obj2;
                B b5 = h4.f621a;
                A.A a8 = A.f570h;
                return p067r2.m.r(A.a(b5, a8, bVar10), A.a(h4.f622b, a8, bVar10), A.a(h4.f623c, a8, bVar10), A.a(h4.f624d, a8, bVar10));
            case 18:
                long j6 = ((I) obj2).f627a;
                int i5 = I.f626c;
                Integer numValueOf = Integer.valueOf((int) (j6 >> 32));
                A.A a9 = A.f563a;
                return p067r2.m.r(numValueOf, Integer.valueOf((int) (j6 & 4294967295L)));
            case 19:
                long j7 = ((P0.m) obj2).f2777a;
                if (P0.m.a(j7, P0.m.f2776c)) {
                    return Boolean.FALSE;
                }
                Float fValueOf2 = Float.valueOf(P0.m.c(j7));
                A.A a10 = A.f563a;
                return p067r2.m.r(fValueOf2, new P0.n(P0.m.b(j7)));
            case 20:
                String str2 = ((K) obj2).f632a;
                A.A a11 = A.f563a;
                return str2;
            default:
                String str3 = ((L) obj2).f633a;
                A.A a12 = A.f563a;
                return str3;
        }
    }
}
