package F;

import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class m extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f949e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, p079u2.d dVar) {
        super(2, dVar);
        this.f949e = pVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        m mVar = new m(this.f949e, dVar);
        mVar.f948d = obj;
        return mVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f948d;
        p pVar = this.f949e;
        AbstractC0180y.q(interfaceC0178w, null, null, new j(pVar, null), 3);
        AbstractC0180y.q(interfaceC0178w, null, null, new k(pVar, null), 3);
        return AbstractC0180y.q(interfaceC0178w, null, null, new l(pVar, null), 3);
    }
}
