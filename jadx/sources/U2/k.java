package U2;

import Q2.InterfaceC0178w;
import T2.InterfaceC0193g;

/* JADX INFO: loaded from: classes.dex */
public final class k extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f3623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0193g f3624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3625g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar, InterfaceC0193g interfaceC0193g, Object obj, p079u2.d dVar) {
        super(2, dVar);
        this.f3623e = oVar;
        this.f3624f = interfaceC0193g;
        this.f3625g = obj;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new k(this.f3623e, this.f3624f, this.f3625g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((k) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [D2.f, w2.i] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3622d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            ?? r4 = this.f3623e.f3640h;
            this.f3622d = 1;
            if (r4.b(this.f3624f, this.f3625g, this) == aVar) {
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
