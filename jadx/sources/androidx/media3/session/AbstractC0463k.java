package androidx.media3.session;

import android.app.ForegroundServiceStartNotAllowedException;
import android.view.View;
import android.window.SplashScreenView;

/* JADX INFO: renamed from: androidx.media3.session.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0463k {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.window.SplashScreenView) (r0v0 android.view.View) */
    public static /* bridge */ /* synthetic */ SplashScreenView h(View view) {
        return (SplashScreenView) view;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: INSTANCE_OF (r0v0 android.view.View) android.window.SplashScreenView */
    public static /* bridge */ /* synthetic */ boolean o(View view) {
        return view instanceof SplashScreenView;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: INSTANCE_OF (r0v0 java.lang.IllegalStateException) android.app.ForegroundServiceStartNotAllowedException */
    public static /* bridge */ /* synthetic */ boolean p(IllegalStateException illegalStateException) {
        return illegalStateException instanceof ForegroundServiceStartNotAllowedException;
    }
}
