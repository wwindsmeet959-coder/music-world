package androidx.lifecycle;

import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class F extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f6191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ N f6192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EnumC0421o f6193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p063q1.b f6194h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(N n4, EnumC0421o enumC0421o, p063q1.b bVar, p079u2.d dVar) {
        super(2, dVar);
        this.f6192f = n4;
        this.f6193g = enumC0421o;
        this.f6194h = bVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        F f4 = new F(this.f6192f, this.f6193g, this.f6194h, dVar);
        f4.f6191e = obj;
        return f4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((F) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f6190d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f6191e;
            X2.e eVar = Q2.F.f2914a;
            R2.d dVar = V2.n.f5124a.f3039i;
            E e4 = new E(this.f6192f, this.f6193g, interfaceC0178w, this.f6194h, null);
            this.f6190d = 1;
            if (AbstractC0180y.y(dVar, e4, this) == aVar) {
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
