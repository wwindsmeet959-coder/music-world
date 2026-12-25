package J;

/* JADX INFO: renamed from: J.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0137u0 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2139d;

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0137u0 c0137u0 = new C0137u0(2, dVar);
        c0137u0.f2139d = obj;
        return c0137u0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0137u0) create((EnumC0135t0) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        return Boolean.valueOf(((EnumC0135t0) this.f2139d) == EnumC0135t0.f2114d);
    }
}
