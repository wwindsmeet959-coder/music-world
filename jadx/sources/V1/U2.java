package V1;

import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class U2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f4296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j4 f4297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p001a0.p f4298f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U2(j4 j4Var, p001a0.p pVar, p079u2.d dVar) {
        super(2, dVar);
        this.f4297e = j4Var;
        this.f4298f = pVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        U2 u4 = new U2(this.f4297e, this.f4298f, dVar);
        u4.f4296d = obj;
        return u4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        U2 u4 = (U2) create((InterfaceC0178w) obj, (p079u2.d) obj2);
        p064q2.y yVar = p064q2.y.f10150a;
        u4.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        if (this.f4297e.f4718w) {
            try {
                this.f4298f.b();
            } catch (Throwable th) {
                p064q2.a.b(th);
            }
        }
        return p064q2.y.f10150a;
    }
}
