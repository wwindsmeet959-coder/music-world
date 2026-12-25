package J;

import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class P0 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f1934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D2.e f1935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f1936g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P0(D2.e eVar, InterfaceC0102c0 interfaceC0102c0, p079u2.d dVar) {
        super(2, dVar);
        this.f1935f = eVar;
        this.f1936g = interfaceC0102c0;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        P0 p4 = new P0(this.f1935f, this.f1936g, dVar);
        p4.f1934e = obj;
        return p4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((P0) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f1933d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C0126o0 c0126o0 = new C0126o0(this.f1936g, ((InterfaceC0178w) this.f1934e).n());
            this.f1933d = 1;
            if (this.f1935f.invoke(c0126o0, this) == aVar) {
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
