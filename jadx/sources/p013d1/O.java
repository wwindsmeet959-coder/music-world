package p013d1;

import android.view.View;
import android.view.Window;
import androidx.media3.common.C;

/* JADX INFO: loaded from: classes.dex */
public final class O extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Window f7517a;

    public O(Window window) {
        this.f7517a = window;
    }

    @Override // p013d1.S
    public final void q(boolean z3) {
        Window window = this.f7517a;
        if (!z3) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
        } else {
            window.clearFlags(C.BUFFER_FLAG_FIRST_SAMPLE);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 16);
        }
    }

    @Override // p013d1.S
    public final void r(boolean z3) {
        Window window = this.f7517a;
        if (!z3) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(C.BUFFER_FLAG_NOT_DEPENDED_ON);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
    }
}
