package X2;

import Q2.AbstractC0174s;
import Q2.N;
import V2.v;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class d extends N implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f5281f = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AbstractC0174s f5282g;

    static {
        l lVar = l.f5295f;
        int i4 = v.f5135a;
        if (64 >= i4) {
            i4 = 64;
        }
        f5282g = lVar.U(V2.a.l("kotlinx.coroutines.io.parallelism", i4, 0, 0, 12), null);
    }

    @Override // Q2.AbstractC0174s
    public final void R(p079u2.i iVar, Runnable runnable) {
        f5282g.R(iVar, runnable);
    }

    @Override // Q2.AbstractC0174s
    public final void S(p079u2.i iVar, Runnable runnable) {
        f5282g.S(iVar, runnable);
    }

    @Override // Q2.AbstractC0174s
    public final AbstractC0174s U(int i4, String str) {
        return l.f5295f.U(1, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        R(p079u2.j.f11434d, runnable);
    }

    @Override // Q2.AbstractC0174s
    public final String toString() {
        return "Dispatchers.IO";
    }
}
