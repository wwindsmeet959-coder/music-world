package X2;

import Q2.AbstractC0180y;

/* JADX INFO: loaded from: classes.dex */
public final class j extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Runnable f5288f;

    public j(Runnable runnable, long j4, boolean z3) {
        super(j4, z3);
        this.f5288f = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5288f.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f5288f;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC0180y.i(runnable));
        sb.append(", ");
        sb.append(this.f5286d);
        sb.append(", ");
        return B.j.m(sb, this.f5287e ? "Blocking" : "Non-blocking", ']');
    }
}
