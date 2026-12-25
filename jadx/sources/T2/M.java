package T2;

/* JADX INFO: loaded from: classes.dex */
public final class M extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f3440d;

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        M m4 = new M(2, dVar);
        m4.f3440d = obj;
        return m4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((M) create((H) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        return Boolean.valueOf(((H) this.f3440d) != H.f3425d);
    }
}
