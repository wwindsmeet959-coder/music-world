package F;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;
import p009c0.AbstractC0514p;
import p009c0.C0518u;

/* JADX INFO: loaded from: classes.dex */
public final class u extends View {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f973i = {R.attr.state_pressed, R.attr.state_enabled};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f974j = new int[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public H f975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t f978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public E2.m f979h;

    private final void setRippleState(boolean z3) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.f978g;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l4 = this.f977f;
        long jLongValue = jCurrentAnimationTimeMillis - (l4 != null ? l4.longValue() : 0L);
        if (z3 || jLongValue >= 5) {
            int[] iArr = z3 ? f973i : f974j;
            H h4 = this.f975d;
            if (h4 != null) {
                h4.setState(iArr);
            }
        } else {
            t tVar = new t(0, this);
            this.f978g = tVar;
            postDelayed(tVar, 50L);
        }
        this.f977f = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$2(u uVar) {
        H h4 = uVar.f975d;
        if (h4 != null) {
            h4.setState(f974j);
        }
        uVar.f978g = null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r19v0, resolved type: D2.a */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(p068s.k kVar, boolean z3, long j4, int i4, long j5, float f4, D2.a aVar) {
        if (this.f975d == null || !Boolean.valueOf(z3).equals(this.f976e)) {
            H h4 = new H(z3);
            setBackground(h4);
            this.f975d = h4;
            this.f976e = Boolean.valueOf(z3);
        }
        H h5 = this.f975d;
        E2.l.b(h5);
        this.f979h = (E2.m) aVar;
        Integer num = h5.f904f;
        if (num == null || num.intValue() != i4) {
            h5.f904f = Integer.valueOf(i4);
            G.f901a.a(h5, i4);
        }
        e(j4, j5, f4);
        if (z3) {
            h5.setHotspot(p005b0.c.d(kVar.f10591a), p005b0.c.e(kVar.f10591a));
        } else {
            h5.setHotspot(h5.getBounds().centerX(), h5.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.f979h = null;
        t tVar = this.f978g;
        if (tVar != null) {
            removeCallbacks(tVar);
            t tVar2 = this.f978g;
            E2.l.b(tVar2);
            tVar2.run();
        } else {
            H h4 = this.f975d;
            if (h4 != null) {
                h4.setState(f974j);
            }
        }
        H h5 = this.f975d;
        if (h5 == null) {
            return;
        }
        h5.setVisible(false, false);
        unscheduleDrawable(h5);
    }

    public final void d() {
        setRippleState(false);
    }

    public final void e(long j4, long j5, float f4) {
        H h4 = this.f975d;
        if (h4 == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            f4 *= 2;
        }
        long jC = C0518u.c(E1.b.z(f4, 1.0f), j5);
        C0518u c0518u = h4.f903e;
        if (!(c0518u == null ? false : C0518u.d(c0518u.f7301a, jC))) {
            h4.f903e = new C0518u(jC);
            h4.setColor(ColorStateList.valueOf(AbstractC0514p.F(jC)));
        }
        Rect rect = new Rect(0, 0, G2.a.H(p005b0.f.e(j4)), G2.a.H(p005b0.f.b(j4)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        h4.setBounds(rect);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [D2.a, E2.m] */
    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        ?? r4 = this.f979h;
        if (r4 != 0) {
            r4.a();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }
}
