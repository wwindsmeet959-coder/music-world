package V1;

import J.InterfaceC0102c0;

/* JADX INFO: renamed from: V1.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0332z0 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f5069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f5070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f5071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ D2.c f5072h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ K2.a f5073i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f5074j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0332z0(boolean z3, float f4, D2.c cVar, K2.a aVar, InterfaceC0102c0 interfaceC0102c0, p079u2.d dVar) {
        super(2, dVar);
        this.f5070f = z3;
        this.f5071g = f4;
        this.f5072h = cVar;
        this.f5073i = aVar;
        this.f5074j = interfaceC0102c0;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0332z0 c0332z0 = new C0332z0(this.f5070f, this.f5071g, this.f5072h, this.f5073i, this.f5074j, dVar);
        c0332z0.f5069e = obj;
        return c0332z0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0332z0) create((p054o0.C) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f5068d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p054o0.C c4 = (p054o0.C) this.f5069e;
            final K2.a aVar2 = this.f5073i;
            final InterfaceC0102c0 interfaceC0102c0 = this.f5074j;
            final boolean z3 = this.f5070f;
            final float f4 = this.f5071g;
            final D2.c cVar = this.f5072h;
            D2.c cVar2 = new D2.c() { // from class: V1.y0
                @Override // D2.c
                public final Object invoke(Object obj2) {
                    float fD = p005b0.c.d(((p005b0.c) obj2).f7060a);
                    C0.v(z3, f4, cVar, aVar2, interfaceC0102c0, fD);
                    return p064q2.y.f10150a;
                }
            };
            this.f5068d = 1;
            if (p065r.V0.d(c4, cVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return p064q2.y.f10150a;
    }
}
