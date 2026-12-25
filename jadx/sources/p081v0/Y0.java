package p081v0;

import J.C0147z0;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class Y0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f11848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0147z0 f11849e;

    public Y0(View view, C0147z0 c0147z0) {
        this.f11848d = view;
        this.f11849e = c0147z0;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f11848d.removeOnAttachStateChangeListener(this);
        this.f11849e.s();
    }
}
