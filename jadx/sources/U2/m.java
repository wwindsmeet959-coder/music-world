package U2;

import J.V;
import Q2.AbstractC0180y;
import Q2.EnumC0179x;
import Q2.InterfaceC0178w;
import Q2.X;
import T2.InterfaceC0193g;
import p057p.C;
import p077u0.AbstractC0807f;
import p090y.C0914b0;

/* JADX INFO: loaded from: classes.dex */
public final class m implements InterfaceC0193g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3635h;

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f3631d = i4;
        this.f3632e = obj;
        this.f3633f = obj2;
        this.f3634g = obj3;
        this.f3635h = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00d6  */
    @Override // T2.InterfaceC0193g
    public final Object emit(Object obj, p079u2.d dVar) {
        l lVar;
        m mVar;
        switch (this.f3631d) {
            case 0:
                if (dVar instanceof l) {
                    lVar = (l) dVar;
                    int i4 = lVar.f3630h;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        lVar.f3630h = i4 - Integer.MIN_VALUE;
                    } else {
                        lVar = new l(this, dVar);
                    }
                } else {
                    lVar = new l(this, dVar);
                }
                Object obj2 = lVar.f3628f;
                p083v2.a aVar = p083v2.a.f12117d;
                int i5 = lVar.f3630h;
                if (i5 == 0) {
                    p064q2.a.e(obj2);
                    X x3 = (X) ((E2.w) this.f3632e).f881d;
                    if (x3 != null) {
                        x3.b(new V("Child of the scoped flow was cancelled", 1));
                        lVar.f3626d = this;
                        lVar.f3627e = obj;
                        lVar.f3630h = 1;
                        if (x3.B(lVar) == aVar) {
                            return aVar;
                        }
                    }
                    mVar = this;
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = lVar.f3627e;
                    mVar = lVar.f3626d;
                    p064q2.a.e(obj2);
                }
                ((E2.w) mVar.f3632e).f881d = AbstractC0180y.q((InterfaceC0178w) mVar.f3633f, null, EnumC0179x.f2999g, new k((o) mVar.f3634g, (InterfaceC0193g) mVar.f3635h, obj, null), 1);
                return p064q2.y.f10150a;
            case 1:
                p068s.h hVar = (p068s.h) obj;
                boolean z3 = hVar instanceof p068s.k;
                E2.u uVar = (E2.u) this.f3634g;
                E2.u uVar2 = (E2.u) this.f3633f;
                E2.u uVar3 = (E2.u) this.f3632e;
                boolean z4 = true;
                if (z3) {
                    uVar3.f879d++;
                } else if ((hVar instanceof p068s.l) || (hVar instanceof p068s.j)) {
                    uVar3.f879d--;
                } else if (hVar instanceof p068s.f) {
                    uVar2.f879d++;
                } else if (hVar instanceof p068s.g) {
                    uVar2.f879d--;
                } else if (hVar instanceof p068s.d) {
                    uVar.f879d++;
                } else if (hVar instanceof p068s.e) {
                    uVar.f879d--;
                }
                boolean z5 = false;
                boolean z6 = uVar3.f879d > 0;
                boolean z7 = uVar2.f879d > 0;
                boolean z8 = uVar.f879d > 0;
                C c4 = (C) this.f3635h;
                if (c4.f9739r != z6) {
                    c4.f9739r = z6;
                    z5 = true;
                }
                if (c4.f9740s != z7) {
                    c4.f9740s = z7;
                    z5 = true;
                }
                if (c4.f9741t != z8) {
                    c4.f9741t = z8;
                } else {
                    z4 = z5;
                }
                if (z4) {
                    AbstractC0807f.n(c4);
                }
                return p064q2.y.f10150a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C0914b0 c0914b0 = (C0914b0) this.f3632e;
                if (zBooleanValue && c0914b0.b()) {
                    C.X x4 = (C.X) this.f3634g;
                    p090y.X.m((J0.x) this.f3633f, c0914b0, x4.j(), (J0.m) this.f3635h, x4.f422b);
                } else {
                    p090y.X.i(c0914b0);
                }
                return p064q2.y.f10150a;
        }
    }
}
