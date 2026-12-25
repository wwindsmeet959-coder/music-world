package Q2;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends p079u2.a implements X {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i0 f2969e = new i0(C0175t.f2992e);

    @Override // Q2.X
    public final Object B(w2.c cVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // Q2.X
    public final CancellationException C() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // Q2.X
    public final void b(CancellationException cancellationException) {
    }

    @Override // Q2.X
    public final G i(D2.c cVar) {
        return j0.f2972d;
    }

    @Override // Q2.X
    public final boolean isActive() {
        return true;
    }

    @Override // Q2.X
    public final InterfaceC0167k j(f0 f0Var) {
        return j0.f2972d;
    }

    @Override // Q2.X
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // Q2.X
    public final G u(boolean z3, boolean z4, a0 a0Var) {
        return j0.f2972d;
    }
}
