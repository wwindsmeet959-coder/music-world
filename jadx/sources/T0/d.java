package T0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class d extends l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3352p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3353q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3354r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3355s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3356t;

    public d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f3352p = atomicReferenceFieldUpdater;
        this.f3353q = atomicReferenceFieldUpdater2;
        this.f3354r = atomicReferenceFieldUpdater3;
        this.f3355s = atomicReferenceFieldUpdater4;
        this.f3356t = atomicReferenceFieldUpdater5;
    }

    @Override // p3.l
    public final void X(f fVar, f fVar2) {
        this.f3353q.lazySet(fVar, fVar2);
    }

    @Override // p3.l
    public final void Y(f fVar, Thread thread) {
        this.f3352p.lazySet(fVar, thread);
    }

    @Override // p3.l
    public final boolean s(g gVar, c cVar, c cVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f3355s;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, cVar, cVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == cVar);
        return false;
    }

    @Override // p3.l
    public final boolean t(g gVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f3356t;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == obj);
        return false;
    }

    @Override // p3.l
    public final boolean u(g gVar, f fVar, f fVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f3354r;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, fVar, fVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == fVar);
        return false;
    }
}
