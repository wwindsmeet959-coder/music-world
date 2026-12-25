package p013d1;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public class P extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowInsetsController f7518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Window f7519b;

    public P(Window window) {
        this.f7518a = window.getInsetsController();
        this.f7519b = window;
    }

    @Override // p013d1.S
    public final void q(boolean z3) {
        Window window = this.f7519b;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f7518a.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f7518a.setSystemBarsAppearance(0, 16);
    }

    @Override // p013d1.S
    public final void r(boolean z3) {
        Window window = this.f7519b;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f7518a.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f7518a.setSystemBarsAppearance(0, 8);
    }
}
