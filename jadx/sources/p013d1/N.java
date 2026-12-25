package p013d1;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final N f7515b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f7516a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f7515b = J.f7512q;
        } else {
            f7515b = K.f7513b;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public N(WindowInsets windowInsets) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            this.f7516a = new J(this, windowInsets);
            return;
        }
        if (i4 >= 29) {
            this.f7516a = new I(this, windowInsets);
        } else if (i4 >= 28) {
            this.f7516a = new H(this, windowInsets);
        } else {
            this.f7516a = new G(this, windowInsets);
        }
    }

    public static N b(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        N n4 = new N(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i4 = AbstractC0563p.f7539a;
            N nA = AbstractC0559l.a(view);
            K k4 = n4.f7516a;
            k4.q(nA);
            k4.d(view.getRootView());
        }
        return n4;
    }

    public final WindowInsets a() {
        K k4 = this.f7516a;
        if (k4 instanceof F) {
            return ((F) k4).f7503c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        return Objects.equals(this.f7516a, ((N) obj).f7516a);
    }

    public final int hashCode() {
        K k4 = this.f7516a;
        if (k4 == null) {
            return 0;
        }
        return k4.hashCode();
    }

    public N() {
        this.f7516a = new K(this);
    }
}
