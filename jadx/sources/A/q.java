package A;

import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import Q2.X;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class q extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f97d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f98e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, p079u2.d dVar) {
        super(2, dVar);
        this.f98e = rVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        q qVar = new q(this.f98e, dVar);
        qVar.f97d = obj;
        return qVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((q) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        boolean z3;
        p064q2.a.e(obj);
        InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f97d;
        r rVar = this.f98e;
        X x3 = (X) rVar.f99a.getAndSet(null);
        AtomicReference atomicReference = rVar.f99a;
        Q2.B bQ = AbstractC0180y.q(interfaceC0178w, null, null, new p(x3, rVar, null), 3);
        while (!atomicReference.compareAndSet(null, bQ)) {
            if (atomicReference.get() != null) {
                z3 = false;
                return Boolean.valueOf(z3);
            }
        }
        z3 = true;
        return Boolean.valueOf(z3);
    }
}
