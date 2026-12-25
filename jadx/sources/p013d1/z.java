package p013d1;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f7557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Interpolator f7558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7559c;

    public z(Interpolator interpolator, long j4) {
        this.f7558b = interpolator;
        this.f7559c = j4;
    }

    public long a() {
        return this.f7559c;
    }

    public float b() {
        Interpolator interpolator = this.f7558b;
        return interpolator != null ? interpolator.getInterpolation(this.f7557a) : this.f7557a;
    }

    public void c(float f4) {
        this.f7557a = f4;
    }
}
