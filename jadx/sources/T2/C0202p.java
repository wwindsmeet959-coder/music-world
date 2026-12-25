package T2;

/* JADX INFO: renamed from: T2.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0202p extends w2.i implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ InterfaceC0193g f3505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f3506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w2.i f3507g;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: D2.e */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0202p(D2.e eVar, p079u2.d dVar) {
        super(3, dVar);
        this.f3507g = (w2.i) eVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [D2.e, w2.i] */
    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        C0202p c0202p = new C0202p(this.f3507g, (p079u2.d) obj3);
        c0202p.f3505e = (InterfaceC0193g) obj;
        c0202p.f3506f = obj2;
        return c0202p.invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [D2.e, w2.i] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0193g interfaceC0193g;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3504d;
        if (i4 != 0) {
            if (i4 == 1) {
                interfaceC0193g = this.f3505e;
                p064q2.a.e(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            return p064q2.y.f10150a;
        }
        p064q2.a.e(obj);
        interfaceC0193g = this.f3505e;
        Object obj2 = this.f3506f;
        this.f3505e = interfaceC0193g;
        this.f3504d = 1;
        obj = this.f3507g.invoke(obj2, this);
        if (obj == aVar) {
            return aVar;
        }
        this.f3505e = null;
        this.f3504d = 2;
        if (interfaceC0193g.emit(obj, this) == aVar) {
            return aVar;
        }
        return p064q2.y.f10150a;
    }
}
