package V1;

import J.InterfaceC0102c0;
import p065r.C0708e;

/* JADX INFO: loaded from: classes.dex */
public final class B0 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f3736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f3737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ D2.c f3738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ K2.a f3739i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f3740j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(boolean z3, float f4, D2.c cVar, K2.a aVar, InterfaceC0102c0 interfaceC0102c0, p079u2.d dVar) {
        super(2, dVar);
        this.f3736f = z3;
        this.f3737g = f4;
        this.f3738h = cVar;
        this.f3739i = aVar;
        this.f3740j = interfaceC0102c0;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        B0 b4 = new B0(this.f3736f, this.f3737g, this.f3738h, this.f3739i, this.f3740j, dVar);
        b4.f3735e = obj;
        return b4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((B0) create((p054o0.C) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3734d;
        p064q2.y yVar = p064q2.y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p054o0.C c4 = (p054o0.C) this.f3735e;
            final K2.a aVar2 = this.f3739i;
            final InterfaceC0102c0 interfaceC0102c0 = this.f3740j;
            final boolean z3 = this.f3736f;
            final float f4 = this.f3737g;
            final D2.c cVar = this.f3738h;
            D2.e eVar = new D2.e() { // from class: V1.A0
                @Override // D2.e
                public final Object invoke(Object obj2, Object obj3) {
                    p054o0.s sVar = (p054o0.s) obj2;
                    ((Float) obj3).getClass();
                    sVar.a();
                    float fD = p005b0.c.d(sVar.f9490c);
                    C0.v(z3, f4, cVar, aVar2, interfaceC0102c0, fD);
                    return p064q2.y.f10150a;
                }
            };
            this.f3734d = 1;
            float f5 = p065r.F.f10224a;
            Object objD = p018f.b.d(c4, new p065r.C(C0708e.f10379g, eVar, p065r.A.f10172g, p065r.A.f10173h, null), this);
            if (objD != aVar) {
                objD = yVar;
            }
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return yVar;
    }
}
