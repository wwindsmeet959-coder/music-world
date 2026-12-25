package p013d1;

import android.view.WindowInsetsAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class y extends z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WindowInsetsAnimation f7556d;

    public y(WindowInsetsAnimation windowInsetsAnimation) {
        super(null, 0L);
        this.f7556d = windowInsetsAnimation;
    }

    @Override // p013d1.z
    public final long a() {
        return this.f7556d.getDurationMillis();
    }

    @Override // p013d1.z
    public final float b() {
        return this.f7556d.getInterpolatedFraction();
    }

    @Override // p013d1.z
    public final void c(float f4) {
        this.f7556d.setFraction(f4);
    }
}
