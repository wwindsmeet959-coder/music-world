package Q2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 extends V2.j implements G, S {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f0 f2943g;

    @Override // Q2.G
    public final void a() {
        f0 f0VarI = i();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f0.f2958d;
            Object obj = atomicReferenceFieldUpdater.get(f0VarI);
            if (obj instanceof b0) {
                if (obj != this) {
                    return;
                }
                H h4 = AbstractC0180y.f3010j;
                while (!atomicReferenceFieldUpdater.compareAndSet(f0VarI, obj, h4)) {
                    if (atomicReferenceFieldUpdater.get(f0VarI) != obj) {
                    }
                }
                return;
            }
            if (!(obj instanceof S) || ((S) obj).c() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = V2.j.f5112d;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof V2.p) {
                    V2.j jVar = ((V2.p) obj2).f5128a;
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode", obj2);
                V2.j jVar2 = (V2.j) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = V2.j.f5114f;
                V2.p pVar = (V2.p) atomicReferenceFieldUpdater3.get(jVar2);
                if (pVar == null) {
                    pVar = new V2.p(jVar2);
                    atomicReferenceFieldUpdater3.set(jVar2, pVar);
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, pVar)) {
                        jVar2.e();
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj2);
            }
        }
    }

    @Override // Q2.S
    public final h0 c() {
        return null;
    }

    public X getParent() {
        return i();
    }

    public final f0 i() {
        f0 f0Var = this.f2943g;
        if (f0Var != null) {
            return f0Var;
        }
        E2.l.i("job");
        throw null;
    }

    @Override // Q2.S
    public final boolean isActive() {
        return true;
    }

    public abstract boolean j();

    public abstract void k(Throwable th);

    @Override // V2.j
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0180y.i(this) + "[job@" + AbstractC0180y.i(i()) + ']';
    }
}
