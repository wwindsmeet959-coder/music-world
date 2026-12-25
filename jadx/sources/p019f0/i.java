package p019f0;

import A.J;
import P0.j;
import P0.k;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import p005b0.c;
import p009c0.AbstractC0502d;
import p009c0.AbstractC0514p;
import p009c0.C0501c;
import p009c0.C0516s;
import p009c0.C0518u;
import p009c0.K;
import p009c0.r;
import p013d1.AbstractC0551d;
import p015e0.b;
import p023g0.a;

/* JADX INFO: loaded from: classes.dex */
public final class i implements d {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final h f7861B = new h();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public K f7862A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f7863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0516s f7864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f7865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Resources f7866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f7867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7868g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7869h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7870i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7872k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7873l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f7874m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7875n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f7876o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7877p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f7878q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f7879r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f7880s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f7881t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f7882u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f7883v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f7884w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f7885x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f7886y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f7887z;

    public i(a aVar) {
        C0516s c0516s = new C0516s();
        b bVar = new b();
        this.f7863b = aVar;
        this.f7864c = c0516s;
        o oVar = new o(aVar, c0516s, bVar);
        this.f7865d = oVar;
        this.f7866e = aVar.getResources();
        this.f7867f = new Rect();
        aVar.addView(oVar);
        oVar.setClipBounds(null);
        this.f7870i = 0L;
        View.generateViewId();
        this.f7874m = 3;
        this.f7875n = 0;
        this.f7876o = 1.0f;
        this.f7878q = 1.0f;
        this.f7879r = 1.0f;
        long j4 = C0518u.f7293b;
        this.f7883v = j4;
        this.f7884w = j4;
    }

    @Override // p019f0.d
    public final void A(boolean z3) {
        boolean z4 = false;
        this.f7873l = z3 && !this.f7872k;
        this.f7871j = true;
        if (z3 && this.f7872k) {
            z4 = true;
        }
        this.f7865d.setClipToOutline(z4);
    }

    @Override // p019f0.d
    public final int B() {
        return this.f7875n;
    }

    @Override // p019f0.d
    public final float C() {
        return this.f7885x;
    }

    @Override // p019f0.d
    public final void D(int i4) {
        this.f7875n = i4;
        if (AbstractC0551d.i(i4, 1) || !AbstractC0514p.o(this.f7874m, 3)) {
            d(1);
        } else {
            d(this.f7875n);
        }
    }

    @Override // p019f0.d
    public final void E(long j4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f7884w = j4;
            this.f7865d.setOutlineSpotShadowColor(AbstractC0514p.F(j4));
        }
    }

    @Override // p019f0.d
    public final void F(r rVar) {
        Rect rect;
        boolean z3 = this.f7871j;
        o oVar = this.f7865d;
        if (z3) {
            if (!k() || this.f7872k) {
                rect = null;
            } else {
                rect = this.f7867f;
                rect.left = 0;
                rect.top = 0;
                rect.right = oVar.getWidth();
                rect.bottom = oVar.getHeight();
            }
            oVar.setClipBounds(rect);
        }
        if (AbstractC0502d.a(rVar).isHardwareAccelerated()) {
            this.f7863b.a(rVar, oVar, oVar.getDrawingTime());
        }
    }

    @Override // p019f0.d
    public final Matrix G() {
        return this.f7865d.getMatrix();
    }

    @Override // p019f0.d
    public final float H() {
        return this.f7886y;
    }

    @Override // p019f0.d
    public final float I() {
        return this.f7882u;
    }

    @Override // p019f0.d
    public final float J() {
        return this.f7879r;
    }

    @Override // p019f0.d
    public final float K() {
        return this.f7887z;
    }

    @Override // p019f0.d
    public final int L() {
        return this.f7874m;
    }

    @Override // p019f0.d
    public final void M(long j4) {
        boolean zU0 = p000a.a.u0(j4);
        o oVar = this.f7865d;
        if (!zU0) {
            this.f7877p = false;
            oVar.setPivotX(c.d(j4));
            oVar.setPivotY(c.e(j4));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                oVar.resetPivot();
                return;
            }
            this.f7877p = true;
            oVar.setPivotX(((int) (this.f7870i >> 32)) / 2.0f);
            oVar.setPivotY(((int) (this.f7870i & 4294967295L)) / 2.0f);
        }
    }

    @Override // p019f0.d
    public final long N() {
        return this.f7883v;
    }

    @Override // p019f0.d
    public final float a() {
        return this.f7876o;
    }

    @Override // p019f0.d
    public final void b(float f4) {
        this.f7886y = f4;
        this.f7865d.setRotationY(f4);
    }

    @Override // p019f0.d
    public final void c(float f4) {
        this.f7876o = f4;
        this.f7865d.setAlpha(f4);
    }

    public final void d(int i4) {
        boolean z3 = true;
        boolean zI = AbstractC0551d.i(i4, 1);
        o oVar = this.f7865d;
        if (zI) {
            oVar.setLayerType(2, null);
        } else if (AbstractC0551d.i(i4, 2)) {
            oVar.setLayerType(0, null);
            z3 = false;
        } else {
            oVar.setLayerType(0, null);
        }
        oVar.setCanUseCompositingLayer$ui_graphics_release(z3);
    }

    @Override // p019f0.d
    public final void e(float f4) {
        this.f7887z = f4;
        this.f7865d.setRotation(f4);
    }

    @Override // p019f0.d
    public final void f(float f4) {
        this.f7881t = f4;
        this.f7865d.setTranslationY(f4);
    }

    @Override // p019f0.d
    public final void g(float f4) {
        this.f7878q = f4;
        this.f7865d.setScaleX(f4);
    }

    @Override // p019f0.d
    public final void h() {
        this.f7863b.removeViewInLayout(this.f7865d);
    }

    @Override // p019f0.d
    public final void i(float f4) {
        this.f7880s = f4;
        this.f7865d.setTranslationX(f4);
    }

    @Override // p019f0.d
    public final void j(float f4) {
        this.f7879r = f4;
        this.f7865d.setScaleY(f4);
    }

    public final boolean k() {
        return this.f7873l || this.f7865d.getClipToOutline();
    }

    @Override // p019f0.d
    public final void l(K k4) {
        this.f7862A = k4;
        if (Build.VERSION.SDK_INT >= 31) {
            this.f7865d.setRenderEffect(k4 != null ? k4.a() : null);
        }
    }

    @Override // p019f0.d
    public final void m(float f4) {
        this.f7865d.setCameraDistance(f4 * this.f7866e.getDisplayMetrics().densityDpi);
    }

    @Override // p019f0.d
    public final void o(float f4) {
        this.f7885x = f4;
        this.f7865d.setRotationX(f4);
    }

    @Override // p019f0.d
    public final float p() {
        return this.f7878q;
    }

    @Override // p019f0.d
    public final void q(float f4) {
        this.f7882u = f4;
        this.f7865d.setElevation(f4);
    }

    @Override // p019f0.d
    public final float r() {
        return this.f7881t;
    }

    @Override // p019f0.d
    public final K s() {
        return this.f7862A;
    }

    @Override // p019f0.d
    public final long t() {
        return this.f7884w;
    }

    @Override // p019f0.d
    public final void u(long j4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f7883v = j4;
            this.f7865d.setOutlineAmbientShadowColor(AbstractC0514p.F(j4));
        }
    }

    @Override // p019f0.d
    public final void v(Outline outline, long j4) {
        o oVar = this.f7865d;
        oVar.f7898h = outline;
        oVar.invalidateOutline();
        if (k() && outline != null) {
            oVar.setClipToOutline(true);
            if (this.f7873l) {
                this.f7873l = false;
                this.f7871j = true;
            }
        }
        this.f7872k = outline != null;
    }

    @Override // p019f0.d
    public final float w() {
        return this.f7865d.getCameraDistance() / this.f7866e.getDisplayMetrics().densityDpi;
    }

    @Override // p019f0.d
    public final void x(int i4, long j4, int i5) {
        boolean zA = j.a(this.f7870i, j4);
        o oVar = this.f7865d;
        if (zA) {
            int i6 = this.f7868g;
            if (i6 != i4) {
                oVar.offsetLeftAndRight(i4 - i6);
            }
            int i7 = this.f7869h;
            if (i7 != i5) {
                oVar.offsetTopAndBottom(i5 - i7);
            }
        } else {
            if (k()) {
                this.f7871j = true;
            }
            int i8 = (int) (j4 >> 32);
            int i9 = (int) (4294967295L & j4);
            oVar.layout(i4, i5, i4 + i8, i5 + i9);
            this.f7870i = j4;
            if (this.f7877p) {
                oVar.setPivotX(i8 / 2.0f);
                oVar.setPivotY(i9 / 2.0f);
            }
        }
        this.f7868g = i4;
        this.f7869h = i5;
    }

    @Override // p019f0.d
    public final float y() {
        return this.f7880s;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p019f0.d
    public final void z(P0.b bVar, k kVar, b bVar2, J j4) {
        o oVar = this.f7865d;
        ViewParent parent = oVar.getParent();
        a aVar = this.f7863b;
        if (parent == null) {
            aVar.addView(oVar);
        }
        oVar.f7900j = bVar;
        oVar.f7901k = kVar;
        oVar.f7902l = j4;
        oVar.f7903m = bVar2;
        if (oVar.isAttachedToWindow()) {
            oVar.setVisibility(4);
            oVar.setVisibility(0);
            try {
                C0516s c0516s = this.f7864c;
                h hVar = f7861B;
                C0501c c0501c = c0516s.f7291a;
                Canvas canvas = c0501c.f7262a;
                c0501c.f7262a = hVar;
                aVar.a(c0501c, oVar, oVar.getDrawingTime());
                c0516s.f7291a.f7262a = canvas;
            } catch (Throwable unused) {
            }
        }
    }
}
