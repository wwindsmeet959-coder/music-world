package p057p;

import android.content.Context;
import android.widget.EdgeEffect;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends EdgeEffect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9796b;

    public Q(Context context) {
        super(context);
        this.f9795a = d.d(context).f2758d * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i4) {
        this.f9796b = 0.0f;
        super.onAbsorb(i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.EdgeEffect
    public final void onPull(float f4, float f5) {
        this.f9796b = 0.0f;
        super.onPull(f4, f5);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f9796b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f4) {
        this.f9796b = 0.0f;
        super.onPull(f4);
    }
}
