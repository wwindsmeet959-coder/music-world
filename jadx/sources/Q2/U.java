package Q2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class U extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ G1.j f2933e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(G1.j jVar, p079u2.d dVar) {
        super(2, dVar);
        this.f2933e = jVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        U u4 = new U(this.f2933e, dVar);
        u4.f2932d = obj;
        return u4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((U) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        p064q2.a.e(obj);
        p079u2.i iVarN = ((InterfaceC0178w) this.f2932d).n();
        G1.j jVar = this.f2933e;
        try {
            p0 p0Var = new p0();
            p0Var.f2984i = AbstractC0180y.m(AbstractC0180y.j(iVarN), true, p0Var);
            do {
                atomicIntegerFieldUpdater = p0.f2982j;
                i4 = atomicIntegerFieldUpdater.get(p0Var);
                if (i4 != 0) {
                    if (i4 == 2 || i4 == 3) {
                        break;
                        break;
                    }
                    p0.m(i4);
                    throw null;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(p0Var, i4, 0));
            try {
                return jVar.a();
            } finally {
                p0Var.l();
            }
        } catch (InterruptedException e4) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e4);
        }
    }
}
