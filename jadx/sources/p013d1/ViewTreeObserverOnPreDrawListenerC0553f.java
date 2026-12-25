package p013d1;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.common.util.concurrent.u;

/* JADX INFO: renamed from: d1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0553f implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f7527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewTreeObserver f7528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f7529f;

    public ViewTreeObserverOnPreDrawListenerC0553f(View view, u uVar) {
        this.f7527d = view;
        this.f7528e = view.getViewTreeObserver();
        this.f7529f = uVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f7528e.isAlive();
        View view = this.f7527d;
        if (zIsAlive) {
            this.f7528e.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f7529f.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f7528e = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f7528e.isAlive();
        View view2 = this.f7527d;
        if (zIsAlive) {
            this.f7528e.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
