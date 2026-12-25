package androidx.media3.exoplayer.source.chunk;

import android.graphics.Insets;
import android.media.MediaParser$InputReader;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.media.MediaParser$InputReader) (r0v0 java.lang.Object) */
    public static /* bridge */ /* synthetic */ MediaParser$InputReader j(Object obj) {
        return (MediaParser$InputReader) obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r1v0 android.graphics.Insets), (r2v0 android.graphics.Insets) A[MD:(android.graphics.Insets, android.graphics.Insets):void (c)] call: android.view.WindowInsetsAnimation.Bounds.<init>(android.graphics.Insets, android.graphics.Insets):void type: CONSTRUCTOR */
    public static /* synthetic */ WindowInsetsAnimation.Bounds n(Insets insets, Insets insets2) {
        return new WindowInsetsAnimation.Bounds(insets, insets2);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r1v0 int), (r2v0 android.view.animation.Interpolator), (r3v0 long) A[MD:(int, android.view.animation.Interpolator, long):void (c)] call: android.view.WindowInsetsAnimation.<init>(int, android.view.animation.Interpolator, long):void type: CONSTRUCTOR */
    public static /* synthetic */ WindowInsetsAnimation o(int i4, Interpolator interpolator, long j4) {
        return new WindowInsetsAnimation(i4, interpolator, j4);
    }

    public static /* synthetic */ void s() {
    }
}
