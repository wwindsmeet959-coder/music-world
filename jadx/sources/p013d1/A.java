package p013d1;

import android.os.Build;
import android.view.animation.Interpolator;
import androidx.media3.exoplayer.source.chunk.a;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f7489a;

    public A(int i4, Interpolator interpolator, long j4) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f7489a = new y(a.o(i4, interpolator, j4));
        } else {
            this.f7489a = new v(interpolator, j4);
        }
    }
}
