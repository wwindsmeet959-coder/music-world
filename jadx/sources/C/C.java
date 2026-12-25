package C;

/* JADX INFO: loaded from: classes.dex */
public final class C extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D2.c f360f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(D2.c cVar, p079u2.d dVar) {
        super(2, dVar);
        this.f360f = cVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C c4 = new C(this.f360f, dVar);
        c4.f359e = obj;
        return c4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C) create((p054o0.C) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f358d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            p054o0.C c4 = (p054o0.C) this.f359e;
            B b4 = new B(this.f360f, null);
            this.f358d = 1;
            if (c4.I0(b4, this) == aVar) {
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
