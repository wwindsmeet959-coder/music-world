package androidx.room;

import V1.RunnableC0235f2;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class C implements Executor {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f6979e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f6978d = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f6980f = new Object();

    public final void a() {
        synchronized (this.f6980f) {
            Object objPoll = this.f6978d.poll();
            Runnable runnable = (Runnable) objPoll;
            this.f6979e = runnable;
            if (objPoll != null) {
                p033j.b.u().f8583a.f8586b.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        E2.l.e("command", runnable);
        synchronized (this.f6980f) {
            this.f6978d.offer(new RunnableC0235f2(runnable, this, 8));
            if (this.f6979e == null) {
                a();
            }
        }
    }
}
