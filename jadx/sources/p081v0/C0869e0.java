package p081v0;

import D2.e;
import J.C0103d;
import J.C0116j0;
import J.C0127p;
import J.C0133s0;
import J.W;
import S0.q;
import com.ar.music.app.MainActivity;

/* JADX INFO: renamed from: v0.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0869e0 extends AbstractC0860a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0116j0 f11898l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11899m;

    public C0869e0(MainActivity mainActivity) {
        super(mainActivity, null, 0);
        this.f11898l = C0103d.N(null, W.f1975i);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // p081v0.AbstractC0860a
    public final void a(C0127p c0127p, int i4) {
        int i5;
        c0127p.X(420213850);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(this) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            e eVar = (e) this.f11898l.getValue();
            if (eVar == null) {
                c0127p.V(358373017);
            } else {
                c0127p.V(150107752);
                eVar.invoke(c0127p, 0);
            }
            c0127p.q(false);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new q(this, i4, 5);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C0869e0.class.getName();
    }

    @Override // p081v0.AbstractC0860a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f11899m;
    }

    public final void setContent(e eVar) {
        this.f11899m = true;
        this.f11898l.setValue(eVar);
        if (isAttachedToWindow()) {
            if (this.f11856g == null && !isAttachedToWindow()) {
                throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
            }
            c();
        }
    }
}
