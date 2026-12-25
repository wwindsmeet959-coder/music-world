package Q2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends b0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2982j = AtomicIntegerFieldUpdater.newUpdater(p0.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Thread f2983h = Thread.currentThread();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public G f2984i;

    public static void m(int i4) {
        throw new IllegalStateException(("Illegal state " + i4).toString());
    }

    @Override // Q2.b0
    public final boolean j() {
        return true;
    }

    @Override // Q2.b0
    public final void k(Throwable th) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        do {
            atomicIntegerFieldUpdater = f2982j;
            i4 = atomicIntegerFieldUpdater.get(this);
            if (i4 != 0) {
                if (i4 == 1 || i4 == 2 || i4 == 3) {
                    return;
                }
                m(i4);
                throw null;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 2));
        this.f2983h.interrupt();
        atomicIntegerFieldUpdater.set(this, 3);
    }

    public final void l() {
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f2982j;
            int i4 = atomicIntegerFieldUpdater.get(this);
            if (i4 != 0) {
                if (i4 != 2) {
                    if (i4 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m(i4);
                        throw null;
                    }
                }
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i4, 1)) {
                G g4 = this.f2984i;
                if (g4 != null) {
                    g4.a();
                    return;
                }
                return;
            }
        }
    }
}
