package p013d1;

import X0.c;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class I extends H {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f7509n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c f7510o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c f7511p;

    public I(N n4, WindowInsets windowInsets) {
        super(n4, windowInsets);
        this.f7509n = null;
        this.f7510o = null;
        this.f7511p = null;
    }

    @Override // p013d1.K
    public c h() {
        if (this.f7510o == null) {
            this.f7510o = c.c(this.f7503c.getMandatorySystemGestureInsets());
        }
        return this.f7510o;
    }

    @Override // p013d1.K
    public c j() {
        if (this.f7509n == null) {
            this.f7509n = c.c(this.f7503c.getSystemGestureInsets());
        }
        return this.f7509n;
    }

    @Override // p013d1.K
    public c l() {
        if (this.f7511p == null) {
            this.f7511p = c.c(this.f7503c.getTappableElementInsets());
        }
        return this.f7511p;
    }

    @Override // p013d1.G, p013d1.K
    public void r(c cVar) {
    }
}
