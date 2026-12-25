package p013d1;

import X0.c;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class G extends F {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f7508m;

    public G(N n4, WindowInsets windowInsets) {
        super(n4, windowInsets);
        this.f7508m = null;
    }

    @Override // p013d1.K
    public N b() {
        return N.b(null, this.f7503c.consumeStableInsets());
    }

    @Override // p013d1.K
    public N c() {
        return N.b(null, this.f7503c.consumeSystemWindowInsets());
    }

    @Override // p013d1.K
    public final c i() {
        if (this.f7508m == null) {
            WindowInsets windowInsets = this.f7503c;
            this.f7508m = c.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f7508m;
    }

    @Override // p013d1.K
    public boolean m() {
        return this.f7503c.isConsumed();
    }

    @Override // p013d1.K
    public void r(c cVar) {
        this.f7508m = cVar;
    }
}
