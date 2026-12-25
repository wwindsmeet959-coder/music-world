package p081v0;

import E2.l;
import Q2.B;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import com.ar.music.app.R;
import java.util.Iterator;
import p013d1.C0564q;

/* JADX INFO: renamed from: v0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0903w implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f12100e;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0903w(int i4, Object obj) {
        this.f12099d = i4;
        this.f12100e = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f12099d) {
            case 0:
                D d4 = (D) this.f12100e;
                AccessibilityManager accessibilityManager = d4.f11717g;
                accessibilityManager.addAccessibilityStateChangeListener(d4.f11719i);
                accessibilityManager.addTouchExplorationStateChangeListener(d4.f11720j);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z3;
        switch (this.f12099d) {
            case 0:
                D d4 = (D) this.f12100e;
                d4.f11722l.removeCallbacks(d4.f11711K);
                AccessibilityManager accessibilityManager = d4.f11717g;
                accessibilityManager.removeAccessibilityStateChangeListener(d4.f11719i);
                accessibilityManager.removeTouchExplorationStateChangeListener(d4.f11720j);
                break;
            case 1:
                AbstractC0860a abstractC0860a = (AbstractC0860a) this.f12100e;
                l.e("<this>", abstractC0860a);
                Iterator it = M2.l.f0(abstractC0860a.getParent(), C0564q.f7540l).iterator();
                while (true) {
                    z3 = false;
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            l.e("<this>", view2);
                            Object tag = view2.getTag(R.id.is_pooling_container_tag);
                            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                            if (bool != null ? bool.booleanValue() : false) {
                                z3 = true;
                            }
                        }
                    }
                }
                if (!z3) {
                    j1 j1Var = abstractC0860a.f11855f;
                    if (j1Var != null) {
                        j1Var.a();
                    }
                    abstractC0860a.f11855f = null;
                    abstractC0860a.requestLayout();
                }
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((B) this.f12100e).b(null);
                break;
        }
    }
}
