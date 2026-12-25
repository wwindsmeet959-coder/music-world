package T2;

/* JADX INFO: loaded from: classes.dex */
public final class u extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f3523d;

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        u uVar = new u(2, dVar);
        uVar.f3523d = ((Number) obj).intValue();
        return uVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((u) create(Integer.valueOf(((Number) obj).intValue()), (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        return Boolean.valueOf(this.f3523d > 0);
    }
}
