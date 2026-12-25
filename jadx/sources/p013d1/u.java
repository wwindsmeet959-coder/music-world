package p013d1;

import A.A;
import X0.c;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import java.util.Objects;
import p072t.S;

/* JADX INFO: loaded from: classes.dex */
public final class u implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f7548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public N f7549b;

    public u(View view, S s3) {
        N nB;
        this.f7548a = s3;
        int i4 = AbstractC0563p.f7539a;
        N nA = AbstractC0559l.a(view);
        if (nA != null) {
            int i5 = Build.VERSION.SDK_INT;
            nB = (i5 >= 30 ? new D(nA) : i5 >= 29 ? new C(nA) : new B(nA)).b();
        } else {
            nB = null;
        }
        this.f7549b = nB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        K k4;
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.f7549b = N.b(view, windowInsets);
            return v.h(view, windowInsets);
        }
        N nB = N.b(view, windowInsets);
        if (this.f7549b == null) {
            int i4 = AbstractC0563p.f7539a;
            this.f7549b = AbstractC0559l.a(view);
        }
        if (this.f7549b == null) {
            this.f7549b = nB;
            return v.h(view, windowInsets);
        }
        S sI = v.i(view);
        if (sI != null && Objects.equals(sI.f10803d, windowInsets)) {
            return v.h(view, windowInsets);
        }
        N n4 = this.f7549b;
        int i5 = 1;
        int i6 = 0;
        while (true) {
            k4 = nB.f7516a;
            if (i5 > 256) {
                break;
            }
            if (!k4.f(i5).equals(n4.f7516a.f(i5))) {
                i6 |= i5;
            }
            i5 <<= 1;
        }
        if (i6 == 0) {
            return v.h(view, windowInsets);
        }
        N n5 = this.f7549b;
        if ((i6 & 8) != 0) {
            interpolator = k4.f(8).f5238d > n5.f7516a.f(8).f5238d ? v.f7550d : v.f7551e;
        } else {
            interpolator = v.f7552f;
        }
        A a3 = new A(i6, interpolator, 160L);
        a3.f7489a.c(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(a3.f7489a.a());
        c cVarF = k4.f(i6);
        c cVarF2 = n5.f7516a.f(i6);
        int iMin = Math.min(cVarF.f5235a, cVarF2.f5235a);
        int i7 = cVarF.f5236b;
        int i8 = cVarF2.f5236b;
        int iMin2 = Math.min(i7, i8);
        int i9 = cVarF.f5237c;
        int i10 = cVarF2.f5237c;
        int iMin3 = Math.min(i9, i10);
        int i11 = cVarF.f5238d;
        int i12 = i6;
        int i13 = cVarF2.f5238d;
        A a4 = new A(c.b(iMin, iMin2, iMin3, Math.min(i11, i13)), c.b(Math.max(cVarF.f5235a, cVarF2.f5235a), Math.max(i7, i8), Math.max(i9, i10), Math.max(i11, i13)), 15);
        v.e(view, windowInsets, false);
        duration.addUpdateListener(new C0565s(a3, nB, n5, i12, view));
        duration.addListener(new t(view, a3));
        ViewTreeObserverOnPreDrawListenerC0553f viewTreeObserverOnPreDrawListenerC0553f = new ViewTreeObserverOnPreDrawListenerC0553f(view, new com.google.common.util.concurrent.u(view, a3, a4, duration));
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0553f);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0553f);
        this.f7549b = nB;
        return v.h(view, windowInsets);
    }
}
