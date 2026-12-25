package J;

import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class Q0 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f1940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D2.e f1941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f1942g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q0(D2.e eVar, InterfaceC0102c0 interfaceC0102c0, p079u2.d dVar) {
        super(2, dVar);
        this.f1941f = eVar;
        this.f1942g = interfaceC0102c0;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        Q0 q4 = new Q0(this.f1941f, this.f1942g, dVar);
        q4.f1940e = obj;
        return q4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((Q0) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f1939d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0126o0 c0126o0 = new C0126o0(this.f1942g, ((InterfaceC0178w) this.f1940e).n());
            this.f1939d = 1;
            if (this.f1941f.invoke(c0126o0, this) == aVar) {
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
