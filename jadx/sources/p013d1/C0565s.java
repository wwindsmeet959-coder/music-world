package p013d1;

import X0.c;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: renamed from: d1.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0565s implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f7541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N f7542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N f7543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f7545e;

    public C0565s(A a3, N n4, N n5, int i4, View view) {
        this.f7541a = a3;
        this.f7542b = n4;
        this.f7543c = n5;
        this.f7544d = i4;
        this.f7545e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        E c4;
        E e4;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        A a3 = this.f7541a;
        a3.f7489a.c(animatedFraction);
        float fB = a3.f7489a.b();
        PathInterpolator pathInterpolator = v.f7550d;
        int i4 = Build.VERSION.SDK_INT;
        N n4 = this.f7542b;
        if (i4 >= 30) {
            c4 = new D(n4);
        } else {
            c4 = i4 >= 29 ? new C(n4) : new B(n4);
        }
        int i5 = 1;
        while (i5 <= 256) {
            int i6 = this.f7544d & i5;
            K k4 = n4.f7516a;
            if (i6 == 0) {
                c4.c(i5, k4.f(i5));
                e4 = c4;
            } else {
                c cVarF = k4.f(i5);
                c cVarF2 = this.f7543c.f7516a.f(i5);
                int i7 = cVarF.f5235a;
                float f4 = 1.0f - fB;
                int i8 = (int) (((double) ((i7 - cVarF2.f5235a) * f4)) + 0.5d);
                int i9 = cVarF2.f5236b;
                int i10 = cVarF.f5236b;
                int i11 = (int) (((double) ((i10 - i9) * f4)) + 0.5d);
                int i12 = cVarF2.f5237c;
                int i13 = cVarF.f5237c;
                int i14 = (int) (((double) ((i13 - i12) * f4)) + 0.5d);
                int i15 = cVarF2.f5238d;
                int i16 = cVarF.f5238d;
                float f5 = (i16 - i15) * f4;
                e4 = c4;
                int i17 = (int) (((double) f5) + 0.5d);
                int iMax = Math.max(0, i7 - i8);
                int iMax2 = Math.max(0, i10 - i11);
                int iMax3 = Math.max(0, i13 - i14);
                int iMax4 = Math.max(0, i16 - i17);
                if (iMax != i8 || iMax2 != i11 || iMax3 != i14 || iMax4 != i17) {
                    cVarF = c.b(iMax, iMax2, iMax3, iMax4);
                }
                e4.c(i5, cVarF);
            }
            i5 <<= 1;
            fB = fB;
            c4 = e4;
            a3 = a3;
        }
        N nB = c4.b();
        Collections.singletonList(a3);
        v.f(this.f7545e, nB);
    }
}
