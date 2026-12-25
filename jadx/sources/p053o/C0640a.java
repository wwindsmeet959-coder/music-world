package p053o;

import D2.c;
import E2.l;
import E2.m;
import E2.s;
import E2.t;
import E2.w;
import I0.C0091h;
import J.C0116j0;
import J.InterfaceC0102c0;
import J.X0;
import J0.C;
import J0.r;
import J0.x;
import L.d;
import Q2.InterfaceC0178w;
import S.h;
import S0.b;
import p064q2.y;
import p065r.C0724m;
import p065r.C0734r0;
import p069s0.Z;
import p080v.E;
import p080v.S;
import p080v.v;
import p090y.C0914b0;
import p090y.C0941u;

/* JADX INFO: renamed from: o.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0640a extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f9273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f9274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f9275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f9276i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0640a(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        super(1);
        this.f9272e = i4;
        this.f9273f = obj;
        this.f9274g = obj2;
        this.f9275h = obj3;
        this.f9276i = obj4;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        boolean z3;
        switch (this.f9272e) {
            case 0:
                C0650k c0650k = (C0650k) obj;
                C0643d c0643d = (C0643d) this.f9273f;
                AbstractC0644e.n(c0650k, c0643d.f9298c);
                C0116j0 c0116j0 = c0650k.f9365e;
                Object objA = C0643d.a(c0643d, c0116j0.getValue());
                boolean zA = l.a(objA, c0116j0.getValue());
                c cVar = (c) this.f9275h;
                if (!zA) {
                    c0643d.f9298c.f9374e.setValue(objA);
                    ((C0652m) this.f9274g).f9374e.setValue(objA);
                    if (cVar != null) {
                        cVar.invoke(c0643d);
                    }
                    c0650k.a();
                    ((s) this.f9276i).f877d = true;
                } else if (cVar != null) {
                    cVar.invoke(c0643d);
                }
                return y.f10150a;
            case 1:
                long jLongValue = ((Number) obj).longValue();
                X0 x3 = (X0) ((InterfaceC0102c0) this.f9273f).getValue();
                long jLongValue2 = x3 != null ? ((Number) x3.getValue()).longValue() : jLongValue;
                H h4 = (H) this.f9274g;
                long j4 = h4.f9181c;
                d dVar = h4.f9179a;
                InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f9276i;
                int i4 = 0;
                t tVar = (t) this.f9275h;
                if (j4 == Long.MIN_VALUE || tVar.f878d != AbstractC0644e.i(interfaceC0178w.n())) {
                    h4.f9181c = jLongValue;
                    int i5 = dVar.f2478f;
                    if (i5 > 0) {
                        Object[] objArr = dVar.f2476d;
                        int i6 = 0;
                        do {
                            ((E) objArr[i6]).f9170i = true;
                            i6++;
                        } while (i6 < i5);
                    }
                    tVar.f878d = AbstractC0644e.i(interfaceC0178w.n());
                }
                float f4 = tVar.f878d;
                if (f4 == 0.0f) {
                    int i7 = dVar.f2478f;
                    if (i7 > 0) {
                        Object[] objArr2 = dVar.f2476d;
                        do {
                            E e4 = (E) objArr2[i4];
                            e4.f9167f.setValue(e4.f9168g.f9265c);
                            e4.f9170i = true;
                            i4++;
                        } while (i4 < i7);
                    }
                } else {
                    long j5 = (long) ((jLongValue2 - h4.f9181c) / f4);
                    int i8 = dVar.f2478f;
                    if (i8 > 0) {
                        Object[] objArr3 = dVar.f2476d;
                        z3 = true;
                        int i9 = 0;
                        do {
                            E e5 = (E) objArr3[i9];
                            if (!e5.f9169h) {
                                e5.f9172k.f9180b.setValue(Boolean.FALSE);
                                if (e5.f9170i) {
                                    e5.f9170i = false;
                                    e5.f9171j = j5;
                                }
                                long j6 = j5 - e5.f9171j;
                                e5.f9167f.setValue(e5.f9168g.b(j6));
                                e5.f9169h = e5.f9168g.g(j6);
                            }
                            if (!e5.f9169h) {
                                z3 = false;
                            }
                            i9++;
                        } while (i9 < i8);
                    } else {
                        z3 = true;
                    }
                    h4.f9182d.setValue(Boolean.valueOf(!z3));
                }
                return y.f10150a;
            case 2:
                C0650k c0650k2 = (C0650k) obj;
                float fFloatValue = ((Number) c0650k2.f9365e.getValue()).floatValue();
                t tVar2 = (t) this.f9273f;
                float f5 = fFloatValue - tVar2.f878d;
                float fA = ((C0734r0) this.f9274g).a(f5);
                tVar2.f878d = ((Number) c0650k2.f9365e.getValue()).floatValue();
                ((t) this.f9275h).f878d = ((Number) c0650k2.f9361a.f9384b.invoke(c0650k2.f9366f)).floatValue();
                if (Math.abs(f5 - fA) > 0.5f) {
                    c0650k2.a();
                }
                ((C0724m) this.f9276i).getClass();
                return y.f10150a;
            case 3:
                C0091h c0091h = new C0091h((v) this.f9274g, (Z) this.f9275h, (S) this.f9276i, 18);
                E e6 = (E) this.f9273f;
                e6.f11542c = c0091h;
                return new b(5, e6);
            default:
                C0914b0 c0914b0 = (C0914b0) this.f9273f;
                if (c0914b0.b()) {
                    w wVar = new w();
                    h hVar = new h(c0914b0.f12397d, c0914b0.f12413t, wVar, 12);
                    x xVar = (x) this.f9274g;
                    r rVar = xVar.f2274a;
                    rVar.g((J0.w) this.f9275h, (J0.m) this.f9276i, hVar, c0914b0.f12414u);
                    C c4 = new C(xVar, rVar);
                    xVar.f2275b.set(c4);
                    wVar.f881d = c4;
                    c0914b0.f12398e = c4;
                }
                return new C0941u();
        }
    }
}
