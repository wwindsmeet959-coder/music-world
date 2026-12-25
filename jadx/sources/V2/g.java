package V2;

import Q2.A;
import Q2.AbstractC0174s;
import Q2.C;
import Q2.C0164h;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC0174s implements C {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5103l = AtomicIntegerFieldUpdater.newUpdater(g.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C f5104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC0174s f5105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5107i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f5108j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f5109k;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Q2.s */
    /* JADX WARN: Multi-variable type inference failed */
    public g(AbstractC0174s abstractC0174s, int i4, String str) {
        C c4 = abstractC0174s instanceof C ? (C) abstractC0174s : null;
        this.f5104f = c4 == null ? A.f2910a : c4;
        this.f5105g = abstractC0174s;
        this.f5106h = i4;
        this.f5107i = str;
        this.f5108j = new k();
        this.f5109k = new Object();
    }

    @Override // Q2.AbstractC0174s
    public final void R(p079u2.i iVar, Runnable runnable) {
        Runnable runnableV;
        this.f5108j.a(runnable);
        if (f5103l.get(this) >= this.f5106h || !W() || (runnableV = V()) == null) {
            return;
        }
        this.f5105g.R(this, new com.google.common.util.concurrent.u(this, runnableV));
    }

    @Override // Q2.AbstractC0174s
    public final void S(p079u2.i iVar, Runnable runnable) {
        Runnable runnableV;
        this.f5108j.a(runnable);
        if (f5103l.get(this) >= this.f5106h || !W() || (runnableV = V()) == null) {
            return;
        }
        this.f5105g.S(this, new com.google.common.util.concurrent.u(this, runnableV));
    }

    public final Runnable V() {
        while (true) {
            Runnable runnable = (Runnable) this.f5108j.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f5109k) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f5103l;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f5108j.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean W() {
        synchronized (this.f5109k) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f5103l;
            if (atomicIntegerFieldUpdater.get(this) >= this.f5106h) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // Q2.C
    public final void n(long j4, C0164h c0164h) {
        this.f5104f.n(j4, c0164h);
    }

    @Override // Q2.AbstractC0174s
    public final String toString() {
        String str = this.f5107i;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5105g);
        sb.append(".limitedParallelism(");
        return B.j.l(sb, this.f5106h, ')');
    }
}
