package G;

/* JADX INFO: loaded from: classes.dex */
public final class H extends w2.i implements D2.e {
    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new H(2, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        H h4 = (H) create((p054o0.C) obj, (p079u2.d) obj2);
        p064q2.y yVar = p064q2.y.f10150a;
        h4.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        return p064q2.y.f10150a;
    }
}
