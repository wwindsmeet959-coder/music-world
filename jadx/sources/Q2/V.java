package Q2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class V extends b0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2934i = AtomicIntegerFieldUpdater.newUpdater(V.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a0 f2935h;

    public V(a0 a0Var) {
        this.f2935h = a0Var;
    }

    @Override // Q2.b0
    public final boolean j() {
        return true;
    }

    @Override // Q2.b0
    public final void k(Throwable th) {
        if (f2934i.compareAndSet(this, 0, 1)) {
            this.f2935h.invoke(th);
        }
    }
}
