package Q2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Q2.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0166j extends b0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0164h f2971i;

    public /* synthetic */ C0166j(C0164h c0164h, int i4) {
        this.f2970h = i4;
        this.f2971i = c0164h;
    }

    @Override // Q2.b0
    public final boolean j() {
        switch (this.f2970h) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // Q2.b0
    public final void k(Throwable th) {
        switch (this.f2970h) {
            case 0:
                f0 f0VarI = i();
                C0164h c0164h = this.f2971i;
                Throwable thP = c0164h.p(f0VarI);
                if (c0164h.w()) {
                    V2.f fVar = (V2.f) c0164h.f2966g;
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V2.f.f5098k;
                        Object obj = atomicReferenceFieldUpdater.get(fVar);
                        V2.u uVar = V2.a.f5088c;
                        if (E2.l.a(obj, uVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(fVar, uVar, thP)) {
                                if (atomicReferenceFieldUpdater.get(fVar) != uVar) {
                                }
                            }
                            break;
                        } else if (obj instanceof Throwable) {
                            break;
                        } else {
                            while (true) {
                                if (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, null)) {
                                    if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                                    }
                                }
                            }
                        }
                    }
                }
                c0164h.h(thP);
                if (!c0164h.w()) {
                    c0164h.n();
                }
                break;
            default:
                this.f2971i.resumeWith(p064q2.y.f10150a);
                break;
        }
    }
}
