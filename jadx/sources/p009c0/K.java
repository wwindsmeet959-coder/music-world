package p009c0;

import android.graphics.RenderEffect;

/* JADX INFO: loaded from: classes.dex */
public abstract class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RenderEffect f7209a;

    public final RenderEffect a() {
        RenderEffect renderEffect = this.f7209a;
        if (renderEffect != null) {
            return renderEffect;
        }
        C0513o c0513o = (C0513o) this;
        RenderEffect renderEffectA = L.f7210a.a(null, c0513o.f7283b, c0513o.f7284c, c0513o.f7285d);
        this.f7209a = renderEffectA;
        return renderEffectA;
    }
}
