package U2;

import T2.InterfaceC0193g;

/* JADX INFO: loaded from: classes.dex */
public final class A extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0193g f3600f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(InterfaceC0193g interfaceC0193g, p079u2.d dVar) {
        super(2, dVar);
        this.f3600f = interfaceC0193g;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        A a3 = new A(this.f3600f, dVar);
        a3.f3599e = obj;
        return a3;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((A) create(obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3598d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            Object obj2 = this.f3599e;
            this.f3598d = 1;
            if (this.f3600f.emit(obj2, this) == aVar) {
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
