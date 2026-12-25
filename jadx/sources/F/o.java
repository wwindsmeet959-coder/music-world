package F;

import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;

/* JADX INFO: loaded from: classes.dex */
public final class o extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f953e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, p079u2.d dVar) {
        super(2, dVar);
        this.f953e = pVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        o oVar = new o(this.f953e, dVar);
        oVar.f952d = obj;
        return oVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((o) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        return AbstractC0180y.q((InterfaceC0178w) this.f952d, null, null, new n(this.f953e, null), 3);
    }
}
