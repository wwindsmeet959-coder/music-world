package p081v0;

import D0.C0042a;
import E2.l;
import I0.E;
import S0.p;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p005b0.c;
import p009c0.AbstractC0514p;
import p009c0.C0501c;
import p009c0.C0516s;
import p009c0.D;
import p009c0.H;
import p009c0.I;
import p009c0.M;
import p009c0.U;
import p009c0.r;
import p019f0.b;
import p057p.K;
import p077u0.e0;

/* JADX INFO: loaded from: classes.dex */
public final class P0 extends View implements e0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p f11796s = new p(2);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static Method f11797t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Field f11798u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f11799v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f11800w;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0897t f11801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0883l0 f11802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0042a f11803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public K f11804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0902v0 f11805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11806i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f11807j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11808k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11809l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0516s f11810m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0896s0 f11811n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f11812o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11813p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final long f11814q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11815r;

    public P0(C0897t c0897t, C0883l0 c0883l0, C0042a c0042a, K k4) {
        super(c0897t.getContext());
        this.f11801d = c0897t;
        this.f11802e = c0883l0;
        this.f11803f = c0042a;
        this.f11804g = k4;
        this.f11805h = new C0902v0();
        this.f11810m = new C0516s();
        this.f11811n = new C0896s0(C.f11687i);
        this.f11812o = U.f7257b;
        this.f11813p = true;
        setWillNotDraw(false);
        c0883l0.addView(this);
        this.f11814q = View.generateViewId();
    }

    private final I getManualClipPath() {
        if (getClipToOutline()) {
            C0902v0 c0902v0 = this.f11805h;
            if (c0902v0.f12092g) {
                c0902v0.d();
                return c0902v0.f12090e;
            }
        }
        return null;
    }

    private final void setInvalidated(boolean z3) {
        if (z3 != this.f11808k) {
            this.f11808k = z3;
            this.f11801d.v(this, z3);
        }
    }

    @Override // p077u0.e0
    public final void a(M m4) {
        K k4;
        int i4 = m4.f7211d | this.f11815r;
        if ((i4 & 4096) != 0) {
            long j4 = m4.f7224q;
            this.f11812o = j4;
            setPivotX(U.a(j4) * getWidth());
            setPivotY(U.b(this.f11812o) * getHeight());
        }
        if ((i4 & 1) != 0) {
            setScaleX(m4.f7212e);
        }
        if ((i4 & 2) != 0) {
            setScaleY(m4.f7213f);
        }
        if ((i4 & 4) != 0) {
            setAlpha(m4.f7214g);
        }
        if ((i4 & 8) != 0) {
            setTranslationX(m4.f7215h);
        }
        if ((i4 & 16) != 0) {
            setTranslationY(m4.f7216i);
        }
        if ((i4 & 32) != 0) {
            setElevation(m4.f7217j);
        }
        if ((i4 & 1024) != 0) {
            setRotation(m4.f7222o);
        }
        if ((i4 & 256) != 0) {
            setRotationX(m4.f7220m);
        }
        if ((i4 & 512) != 0) {
            setRotationY(m4.f7221n);
        }
        if ((i4 & 2048) != 0) {
            setCameraDistancePx(m4.f7223p);
        }
        boolean z3 = true;
        boolean z4 = getManualClipPath() != null;
        boolean z5 = m4.f7226s;
        E e4 = AbstractC0514p.f7286a;
        boolean z6 = z5 && m4.f7225r != e4;
        if ((i4 & 24576) != 0) {
            this.f11806i = z5 && m4.f7225r == e4;
            m();
            setClipToOutline(z6);
        }
        boolean zC = this.f11805h.c(m4.f7232y, m4.f7214g, z6, m4.f7217j, m4.f7228u);
        C0902v0 c0902v0 = this.f11805h;
        if (c0902v0.f12091f) {
            setOutlineProvider(c0902v0.b() != null ? f11796s : null);
        }
        boolean z7 = getManualClipPath() != null;
        if (z4 != z7 || (z7 && zC)) {
            invalidate();
        }
        if (!this.f11809l && getElevation() > 0.0f && (k4 = this.f11804g) != null) {
            k4.a();
        }
        if ((i4 & 7963) != 0) {
            this.f11811n.c();
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 28) {
            int i6 = i4 & 64;
            R0 r0 = R0.f11820a;
            if (i6 != 0) {
                r0.a(this, AbstractC0514p.F(m4.f7218k));
            }
            if ((i4 & 128) != 0) {
                r0.b(this, AbstractC0514p.F(m4.f7219l));
            }
        }
        if (i5 >= 31 && (131072 & i4) != 0) {
            S0.f11825a.a(this, m4.f7231x);
        }
        if ((i4 & 32768) != 0) {
            int i7 = m4.f7227t;
            if (AbstractC0514p.p(i7, 1)) {
                setLayerType(2, null);
            } else if (AbstractC0514p.p(i7, 2)) {
                setLayerType(0, null);
                z3 = false;
            } else {
                setLayerType(0, null);
            }
            this.f11813p = z3;
        }
        this.f11815r = m4.f7211d;
    }

    @Override // p077u0.e0
    public final long b(long j4, boolean z3) {
        C0896s0 c0896s0 = this.f11811n;
        if (!z3) {
            return D.b(j4, c0896s0.b(this));
        }
        float[] fArrA = c0896s0.a(this);
        if (fArrA != null) {
            return D.b(j4, fArrA);
        }
        return 9187343241974906880L;
    }

    @Override // p077u0.e0
    public final void c(long j4) {
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        if (i4 == getWidth() && i5 == getHeight()) {
            return;
        }
        setPivotX(U.a(this.f11812o) * i4);
        setPivotY(U.b(this.f11812o) * i5);
        setOutlineProvider(this.f11805h.b() != null ? f11796s : null);
        layout(getLeft(), getTop(), getLeft() + i4, getTop() + i5);
        m();
        this.f11811n.c();
    }

    @Override // p077u0.e0
    public final void d(float[] fArr) {
        D.g(fArr, this.f11811n.b(this));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z3;
        C0516s c0516s = this.f11810m;
        C0501c c0501c = c0516s.f7291a;
        Canvas canvas2 = c0501c.f7262a;
        c0501c.f7262a = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z3 = false;
        } else {
            c0501c.n();
            this.f11805h.a(c0501c);
            z3 = true;
        }
        C0042a c0042a = this.f11803f;
        if (c0042a != null) {
            c0042a.invoke(c0501c, null);
        }
        if (z3) {
            c0501c.l();
        }
        c0516s.f7291a.f7262a = canvas2;
        setInvalidated(false);
    }

    @Override // p077u0.e0
    public final void e(r rVar, b bVar) {
        boolean z3 = getElevation() > 0.0f;
        this.f11809l = z3;
        if (z3) {
            rVar.u();
        }
        this.f11802e.a(rVar, this, getDrawingTime());
        if (this.f11809l) {
            rVar.p();
        }
    }

    @Override // p077u0.e0
    public final void f(float[] fArr) {
        float[] fArrA = this.f11811n.a(this);
        if (fArrA != null) {
            D.g(fArr, fArrA);
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // p077u0.e0
    public final void g() {
        setInvalidated(false);
        C0897t c0897t = this.f11801d;
        c0897t.f12015B = true;
        this.f11803f = null;
        this.f11804g = null;
        c0897t.D(this);
        this.f11802e.removeViewInLayout(this);
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final C0883l0 getContainer() {
        return this.f11802e;
    }

    public long getLayerId() {
        return this.f11814q;
    }

    public final C0897t getOwnerView() {
        return this.f11801d;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return O0.a(this.f11801d);
        }
        return -1L;
    }

    @Override // p077u0.e0
    public final void h(long j4) {
        int i4 = (int) (j4 >> 32);
        int left = getLeft();
        C0896s0 c0896s0 = this.f11811n;
        if (i4 != left) {
            offsetLeftAndRight(i4 - getLeft());
            c0896s0.c();
        }
        int i5 = (int) (j4 & 4294967295L);
        if (i5 != getTop()) {
            offsetTopAndBottom(i5 - getTop());
            c0896s0.c();
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f11813p;
    }

    @Override // p077u0.e0
    public final void i() {
        if (!this.f11808k || f11800w) {
            return;
        }
        K.w(this);
        setInvalidated(false);
    }

    @Override // android.view.View, p077u0.e0
    public final void invalidate() {
        if (this.f11808k) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f11801d.invalidate();
    }

    @Override // p077u0.e0
    public final void j(C0042a c0042a, K k4) {
        this.f11802e.addView(this);
        this.f11806i = false;
        this.f11809l = false;
        this.f11812o = U.f7257b;
        this.f11803f = c0042a;
        this.f11804g = k4;
    }

    @Override // p077u0.e0
    public final void k(p005b0.b bVar, boolean z3) {
        C0896s0 c0896s0 = this.f11811n;
        if (!z3) {
            D.c(c0896s0.b(this), bVar);
            return;
        }
        float[] fArrA = c0896s0.a(this);
        if (fArrA != null) {
            D.c(fArrA, bVar);
            return;
        }
        bVar.f7056a = 0.0f;
        bVar.f7057b = 0.0f;
        bVar.f7058c = 0.0f;
        bVar.f7059d = 0.0f;
    }

    @Override // p077u0.e0
    public final boolean l(long j4) {
        H h4;
        float fD = c.d(j4);
        float fE = c.e(j4);
        if (this.f11806i) {
            return 0.0f <= fD && fD < ((float) getWidth()) && 0.0f <= fE && fE < ((float) getHeight());
        }
        if (!getClipToOutline()) {
            return true;
        }
        C0902v0 c0902v0 = this.f11805h;
        if (c0902v0.f12098m && (h4 = c0902v0.f12088c) != null) {
            return K.o(h4, c.d(j4), c.e(j4), null, null);
        }
        return true;
    }

    public final void m() {
        Rect rect;
        if (this.f11806i) {
            Rect rect2 = this.f11807j;
            if (rect2 == null) {
                this.f11807j = new Rect(0, 0, getWidth(), getHeight());
            } else {
                l.b(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f11807j;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
    }

    public final void setCameraDistancePx(float f4) {
        setCameraDistance(f4 * getResources().getDisplayMetrics().densityDpi);
    }
}
