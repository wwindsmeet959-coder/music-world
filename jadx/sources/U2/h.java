package U2;

import T2.InterfaceC0193g;

/* JADX INFO: loaded from: classes.dex */
public final class h extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f3620f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, p079u2.d dVar) {
        super(2, dVar);
        this.f3620f = iVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        h hVar = new h(this.f3620f, dVar);
        hVar.f3619e = obj;
        return hVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((InterfaceC0193g) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3618d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            InterfaceC0193g interfaceC0193g = (InterfaceC0193g) this.f3619e;
            this.f3618d = 1;
            if (this.f3620f.d(interfaceC0193g, this) == aVar) {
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
