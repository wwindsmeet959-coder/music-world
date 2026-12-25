package p013d1;

import X0.c;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public final class J extends I {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final N f7512q = N.b(null, WindowInsets.CONSUMED);

    public J(N n4, WindowInsets windowInsets) {
        super(n4, windowInsets);
    }

    @Override // p013d1.F, p013d1.K
    public final void d(View view) {
    }

    @Override // p013d1.F, p013d1.K
    public c f(int i4) {
        return c.c(this.f7503c.getInsets(M.a(i4)));
    }

    @Override // p013d1.F, p013d1.K
    public c g(int i4) {
        return c.c(this.f7503c.getInsetsIgnoringVisibility(M.a(i4)));
    }

    @Override // p013d1.F, p013d1.K
    public boolean o(int i4) {
        return this.f7503c.isVisible(M.a(i4));
    }
}
