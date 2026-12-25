package p081v0;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class X implements N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f11845a;

    public X(ViewConfiguration viewConfiguration) {
        this.f11845a = viewConfiguration;
    }

    @Override // p081v0.N0
    public final float a() {
        return this.f11845a.getScaledMaximumFlingVelocity();
    }

    @Override // p081v0.N0
    public final long b() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // p081v0.N0
    public final long c() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // p081v0.N0
    public final float d() {
        return this.f11845a.getScaledTouchSlop();
    }

    @Override // p081v0.N0
    public final float e() {
        if (Build.VERSION.SDK_INT >= 34) {
            return Y.f11847a.b(this.f11845a);
        }
        return 2.0f;
    }

    @Override // p081v0.N0
    public final float f() {
        if (Build.VERSION.SDK_INT >= 34) {
            return Y.f11847a.a(this.f11845a);
        }
        return 16.0f;
    }
}
