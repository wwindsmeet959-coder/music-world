package U2;

import Q2.InterfaceC0178w;
import T2.InterfaceC0192f;
import T2.InterfaceC0193g;

/* JADX INFO: loaded from: classes.dex */
public final class n extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f3637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f3638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0193g f3639g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, InterfaceC0193g interfaceC0193g, p079u2.d dVar) {
        super(2, dVar);
        this.f3638f = oVar;
        this.f3639g = interfaceC0193g;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        n nVar = new n(this.f3638f, this.f3639g, dVar);
        nVar.f3637e = obj;
        return nVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f3636d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f3637e;
            E2.w wVar = new E2.w();
            o oVar = this.f3638f;
            InterfaceC0192f interfaceC0192f = oVar.f3621g;
            m mVar = new m(wVar, interfaceC0178w, oVar, this.f3639g, 0);
            this.f3636d = 1;
            if (interfaceC0192f.collect(mVar, this) == aVar) {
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
