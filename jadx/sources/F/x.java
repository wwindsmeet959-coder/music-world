package F;

import C.J;
import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class x extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f985f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, p079u2.d dVar) {
        super(2, dVar);
        this.f985f = yVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        x xVar = new x(this.f985f, dVar);
        xVar.f984e = obj;
        return xVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((x) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f983d;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
            return p064q2.y.f10150a;
        }
        p064q2.a.e(obj);
        InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f984e;
        y yVar = this.f985f;
        T2.E e4 = yVar.f986q.f10589a;
        J j4 = new J(yVar, interfaceC0178w, 2);
        this.f983d = 1;
        e4.getClass();
        T2.E.k(e4, j4, this);
        return aVar;
    }
}
