package Q2;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: Q2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0159c extends AbstractC0157a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Thread f2944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final M f2945h;

    public C0159c(p079u2.i iVar, Thread thread, M m4) {
        super(iVar, true);
        this.f2944g = thread;
        this.f2945h = m4;
    }

    @Override // Q2.f0
    public final void o(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f2944g;
        if (E2.l.a(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
