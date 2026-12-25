package A;

import J.InterfaceC0102c0;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import p009c0.AbstractC0514p;
import p009c0.C0510l;
import p013d1.S;
import p077u0.AbstractC0807f;
import p081v0.AbstractC0871f0;
import p081v0.N0;
import p090y.C0914b0;
import p090y.D0;
import p090y.J0;
import p090y.p0;

/* JADX INFO: renamed from: A.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0004a extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f58e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f59f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f60g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f61h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f62i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f63j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0004a(r rVar, J0 j4, J0.w wVar, C0914b0 c0914b0, AbstractC0514p abstractC0514p) {
        super(1);
        this.f58e = 3;
        this.f60g = rVar;
        this.f61h = j4;
        this.f59f = wVar;
        this.f62i = c0914b0;
        this.f63j = abstractC0514p;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        Object objA;
        Number number;
        int iIntValue;
        LinkedHashMap linkedHashMap;
        p064q2.y yVar = p064q2.y.f10150a;
        int i4 = 0;
        int i5 = 2;
        Object obj2 = this.f63j;
        Object obj3 = this.f62i;
        Object obj4 = this.f61h;
        Object obj5 = this.f59f;
        Object obj6 = this.f60g;
        switch (this.f58e) {
            case 0:
                H h4 = (H) obj;
                C c4 = ((C0011h) obj6).f85a;
                h4.f38h = (J0.w) obj5;
                h4.f39i = (J0.m) obj4;
                h4.f33c = (S.h) obj3;
                h4.f34d = (p090y.A) obj2;
                h4.f35e = c4 != null ? c4.f7r : null;
                h4.f36f = c4 != null ? c4.f8s : null;
                h4.f37g = c4 != null ? (N0) AbstractC0807f.i(c4, AbstractC0871f0.f11917q) : null;
                return yVar;
            case 1:
                S0.t tVar = (S0.t) obj5;
                tVar.f3138q.addView(tVar, tVar.f3139r);
                tVar.i((D2.a) obj6, (S0.x) obj4, (String) obj3, (P0.k) obj2);
                return new S0.b(i4, tVar);
            case 2:
                T.h hVar = new T.h(9, (InterfaceC0102c0) obj2);
                p008c.k kVar = (p008c.k) obj6;
                kVar.getClass();
                String str = (String) obj4;
                E2.l.e("key", str);
                S s3 = (S) obj3;
                LinkedHashMap linkedHashMap2 = kVar.f7138b;
                if (((Integer) linkedHashMap2.get(str)) == null) {
                    Iterator it = new M2.a(new M2.i(p018f.d.f7773e, new M2.o(1, 1))).iterator();
                    do {
                        if (!it.hasNext()) {
                            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                        }
                        number = (Number) it.next();
                        iIntValue = number.intValue();
                        linkedHashMap = kVar.f7137a;
                    } while (linkedHashMap.containsKey(Integer.valueOf(iIntValue)));
                    int iIntValue2 = number.intValue();
                    linkedHashMap.put(Integer.valueOf(iIntValue2), str);
                    linkedHashMap2.put(str, Integer.valueOf(iIntValue2));
                }
                kVar.f7141e.put(str, new p018f.c(hVar, s3));
                LinkedHashMap linkedHashMap3 = kVar.f7142f;
                boolean zContainsKey = linkedHashMap3.containsKey(str);
                InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) hVar.f3274e;
                if (zContainsKey) {
                    Object obj7 = linkedHashMap3.get(str);
                    linkedHashMap3.remove(str);
                    ((D2.c) interfaceC0102c0.getValue()).invoke(obj7);
                }
                int i6 = Build.VERSION.SDK_INT;
                Bundle bundle = kVar.f7143g;
                if (i6 >= 34) {
                    objA = Z0.b.a(str, bundle);
                } else {
                    Parcelable parcelable = bundle.getParcelable(str);
                    objA = p018f.a.class.isInstance(parcelable) ? parcelable : null;
                }
                p018f.a aVar = (p018f.a) objA;
                if (aVar != null) {
                    bundle.remove(str);
                    ((D2.c) interfaceC0102c0.getValue()).invoke(s3.n(aVar.f7770e, aVar.f7769d));
                }
                d.a aVar2 = (d.a) obj5;
                aVar2.f7388a = new p018f.e(kVar, str, s3);
                return new S0.b(i5, aVar2);
            default:
                p077u0.F f4 = (p077u0.F) obj;
                f4.c();
                float f5 = ((r) obj6).f100b.f();
                if (f5 != 0.0f) {
                    int i7 = D0.I.f626c;
                    int i8 = (int) (((J0.w) obj5).f2272b >> 32);
                    ((J0) obj4).a(i8);
                    D0 d0D = ((C0914b0) obj3).d();
                    p005b0.d dVarC = d0D != null ? d0D.f12288a.c(i8) : new p005b0.d(0.0f, 0.0f, 0.0f, 0.0f);
                    float fE = f4.E(p0.f12567a);
                    float f6 = fE / 2;
                    float f7 = dVarC.f7062a + f6;
                    p015e0.b bVar = f4.f11158d;
                    float fY = E1.b.y(E1.b.z(f7, p005b0.f.e(bVar.b()) - f6), f6);
                    long jP = p000a.a.P(fY, dVarC.f7063b);
                    long jP2 = p000a.a.P(fY, dVarC.f7065d);
                    p009c0.r rVar = bVar.f7679d.f7677c;
                    T2.I iG = bVar.f7682g;
                    if (iG == null) {
                        iG = AbstractC0514p.g();
                        iG.l(1);
                        bVar.f7682g = iG;
                    }
                    AbstractC0514p abstractC0514p = (AbstractC0514p) obj2;
                    if (abstractC0514p != null) {
                        abstractC0514p.l(f5, bVar.b(), iG);
                    } else if (((Paint) iG.f3430b).getAlpha() / 255.0f != f5) {
                        iG.c(f5);
                    }
                    if (!E2.l.a((C0510l) iG.f3432d, null)) {
                        iG.f(null);
                    }
                    if (!AbstractC0514p.o(iG.f3429a, 3)) {
                        iG.d(3);
                    }
                    Paint paint = (Paint) iG.f3430b;
                    if (paint.getStrokeWidth() != fE) {
                        iG.k(fE);
                    }
                    if (paint.getStrokeMiter() != 4.0f) {
                        ((Paint) iG.f3430b).setStrokeMiter(4.0f);
                    }
                    if (!AbstractC0514p.r(iG.a(), 0)) {
                        iG.i(0);
                    }
                    if (!AbstractC0514p.s(iG.b(), 0)) {
                        iG.j(0);
                    }
                    if (!E2.l.a(null, null)) {
                        ((Paint) iG.f3430b).setPathEffect(null);
                    }
                    if (!AbstractC0514p.q(paint.isFilterBitmap() ? 1 : 0, 1)) {
                        iG.g(1);
                    }
                    rVar.v(jP, jP2, iG);
                }
                return yVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0004a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i4) {
        super(1);
        this.f58e = i4;
        this.f59f = obj;
        this.f60g = obj2;
        this.f61h = obj3;
        this.f62i = obj4;
        this.f63j = obj5;
    }
}
