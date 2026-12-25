package p019f0;

import A.J;
import E2.l;
import I0.C0091h;
import P0.j;
import P0.k;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import java.util.concurrent.atomic.AtomicBoolean;
import p000a.a;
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
import p081v0.C0897t;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final AtomicBoolean f7810B = new AtomicBoolean(true);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public K f7811A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0516s f7812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f7813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RenderNode f7814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Matrix f7816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7819i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f7820j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7821k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7822l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7823m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f7824n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f7825o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f7826p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f7827q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f7828r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f7829s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f7830t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f7831u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f7832v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f7833w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f7834x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f7835y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f7836z;

    public e(C0897t c0897t, C0516s c0516s, b bVar) {
        this.f7812b = c0516s;
        this.f7813c = bVar;
        RenderNode renderNodeCreate = RenderNode.create("Compose", c0897t);
        this.f7814d = renderNodeCreate;
        this.f7815e = 0L;
        this.f7818h = 0L;
        if (f7810B.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                m mVar = m.f7891a;
                mVar.c(renderNodeCreate, mVar.a(renderNodeCreate));
                mVar.d(renderNodeCreate, mVar.b(renderNodeCreate));
            }
            l.f7890a.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        renderNodeCreate.setClipToBounds(false);
        k(0);
        this.f7819i = 0;
        this.f7820j = 3;
        this.f7821k = 1.0f;
        this.f7823m = 1.0f;
        this.f7824n = 1.0f;
        int i4 = C0518u.f7300i;
        this.f7828r = AbstractC0514p.u();
        this.f7829s = AbstractC0514p.u();
        this.f7833w = 8.0f;
    }

    @Override // p019f0.d
    public final void A(boolean z3) {
        this.f7834x = z3;
        d();
    }

    @Override // p019f0.d
    public final int B() {
        return this.f7819i;
    }

    @Override // p019f0.d
    public final float C() {
        return this.f7830t;
    }

    @Override // p019f0.d
    public final void D(int i4) {
        this.f7819i = i4;
        if (AbstractC0551d.i(i4, 1) || !AbstractC0514p.o(this.f7820j, 3)) {
            k(1);
        } else {
            k(this.f7819i);
        }
    }

    @Override // p019f0.d
    public final void E(long j4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f7829s = j4;
            m.f7891a.d(this.f7814d, AbstractC0514p.F(j4));
        }
    }

    @Override // p019f0.d
    public final void F(r rVar) {
        DisplayListCanvas displayListCanvasA = AbstractC0502d.a(rVar);
        l.c("null cannot be cast to non-null type android.view.DisplayListCanvas", displayListCanvasA);
        displayListCanvasA.drawRenderNode(this.f7814d);
    }

    @Override // p019f0.d
    public final Matrix G() {
        Matrix matrix = this.f7816f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f7816f = matrix;
        }
        this.f7814d.getMatrix(matrix);
        return matrix;
    }

    @Override // p019f0.d
    public final float H() {
        return this.f7831u;
    }

    @Override // p019f0.d
    public final float I() {
        return this.f7827q;
    }

    @Override // p019f0.d
    public final float J() {
        return this.f7824n;
    }

    @Override // p019f0.d
    public final float K() {
        return this.f7832v;
    }

    @Override // p019f0.d
    public final int L() {
        return this.f7820j;
    }

    @Override // p019f0.d
    public final void M(long j4) {
        if (a.u0(j4)) {
            this.f7822l = true;
            this.f7814d.setPivotX(j.c(this.f7815e) / 2.0f);
            this.f7814d.setPivotY(j.b(this.f7815e) / 2.0f);
        } else {
            this.f7822l = false;
            this.f7814d.setPivotX(c.d(j4));
            this.f7814d.setPivotY(c.e(j4));
        }
    }

    @Override // p019f0.d
    public final long N() {
        return this.f7828r;
    }

    @Override // p019f0.d
    public final float a() {
        return this.f7821k;
    }

    @Override // p019f0.d
    public final void b(float f4) {
        this.f7831u = f4;
        this.f7814d.setRotationY(f4);
    }

    @Override // p019f0.d
    public final void c(float f4) {
        this.f7821k = f4;
        this.f7814d.setAlpha(f4);
    }

    public final void d() {
        boolean z3 = this.f7834x;
        boolean z4 = false;
        boolean z5 = z3 && !this.f7817g;
        if (z3 && this.f7817g) {
            z4 = true;
        }
        if (z5 != this.f7835y) {
            this.f7835y = z5;
            this.f7814d.setClipToBounds(z5);
        }
        if (z4 != this.f7836z) {
            this.f7836z = z4;
            this.f7814d.setClipToOutline(z4);
        }
    }

    @Override // p019f0.d
    public final void e(float f4) {
        this.f7832v = f4;
        this.f7814d.setRotation(f4);
    }

    @Override // p019f0.d
    public final void f(float f4) {
        this.f7826p = f4;
        this.f7814d.setTranslationY(f4);
    }

    @Override // p019f0.d
    public final void g(float f4) {
        this.f7823m = f4;
        this.f7814d.setScaleX(f4);
    }

    @Override // p019f0.d
    public final void h() {
        l.f7890a.a(this.f7814d);
    }

    @Override // p019f0.d
    public final void i(float f4) {
        this.f7825o = f4;
        this.f7814d.setTranslationX(f4);
    }

    @Override // p019f0.d
    public final void j(float f4) {
        this.f7824n = f4;
        this.f7814d.setScaleY(f4);
    }

    public final void k(int i4) {
        RenderNode renderNode = this.f7814d;
        if (AbstractC0551d.i(i4, 1)) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        } else if (AbstractC0551d.i(i4, 2)) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint((Paint) null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // p019f0.d
    public final void l(K k4) {
        this.f7811A = k4;
    }

    @Override // p019f0.d
    public final void m(float f4) {
        this.f7833w = f4;
        this.f7814d.setCameraDistance(-f4);
    }

    @Override // p019f0.d
    public final boolean n() {
        return this.f7814d.isValid();
    }

    @Override // p019f0.d
    public final void o(float f4) {
        this.f7830t = f4;
        this.f7814d.setRotationX(f4);
    }

    @Override // p019f0.d
    public final float p() {
        return this.f7823m;
    }

    @Override // p019f0.d
    public final void q(float f4) {
        this.f7827q = f4;
        this.f7814d.setElevation(f4);
    }

    @Override // p019f0.d
    public final float r() {
        return this.f7826p;
    }

    @Override // p019f0.d
    public final K s() {
        return this.f7811A;
    }

    @Override // p019f0.d
    public final long t() {
        return this.f7829s;
    }

    @Override // p019f0.d
    public final void u(long j4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f7828r = j4;
            m.f7891a.c(this.f7814d, AbstractC0514p.F(j4));
        }
    }

    @Override // p019f0.d
    public final void v(Outline outline, long j4) {
        this.f7818h = j4;
        this.f7814d.setOutline(outline);
        this.f7817g = outline != null;
        d();
    }

    @Override // p019f0.d
    public final float w() {
        return this.f7833w;
    }

    @Override // p019f0.d
    public final void x(int i4, long j4, int i5) {
        this.f7814d.setLeftTopRightBottom(i4, i5, j.c(j4) + i4, j.b(j4) + i5);
        if (j.a(this.f7815e, j4)) {
            return;
        }
        if (this.f7822l) {
            this.f7814d.setPivotX(j.c(j4) / 2.0f);
            this.f7814d.setPivotY(j.b(j4) / 2.0f);
        }
        this.f7815e = j4;
    }

    @Override // p019f0.d
    public final float y() {
        return this.f7825o;
    }

    @Override // p019f0.d
    public final void z(P0.b bVar, k kVar, b bVar2, J j4) {
        Canvas canvasStart = this.f7814d.start(Math.max(j.c(this.f7815e), j.c(this.f7818h)), Math.max(j.b(this.f7815e), j.b(this.f7818h)));
        try {
            C0516s c0516s = this.f7812b;
            Canvas canvasW = c0516s.a().w();
            c0516s.a().x(canvasStart);
            C0501c c0501cA = c0516s.a();
            b bVar3 = this.f7813c;
            long jR = d.R(this.f7815e);
            P0.b bVarL = bVar3.I().l();
            k kVarN = bVar3.I().n();
            r rVarJ = bVar3.I().j();
            long jO = bVar3.I().o();
            b bVarM = bVar3.I().m();
            C0091h c0091hI = bVar3.I();
            c0091hI.w(bVar);
            c0091hI.y(kVar);
            c0091hI.v(c0501cA);
            c0091hI.z(jR);
            c0091hI.x(bVar2);
            c0501cA.n();
            try {
                j4.invoke(bVar3);
                c0501cA.l();
                C0091h c0091hI2 = bVar3.I();
                c0091hI2.w(bVarL);
                c0091hI2.y(kVarN);
                c0091hI2.v(rVarJ);
                c0091hI2.z(jO);
                c0091hI2.x(bVarM);
                c0516s.a().x(canvasW);
                this.f7814d.end(canvasStart);
            } catch (Throwable th) {
                c0501cA.l();
                C0091h c0091hI3 = bVar3.I();
                c0091hI3.w(bVarL);
                c0091hI3.y(kVarN);
                c0091hI3.v(rVarJ);
                c0091hI3.z(jO);
                c0091hI3.x(bVarM);
                throw th;
            }
        } catch (Throwable th2) {
            this.f7814d.end(canvasStart);
            throw th2;
        }
    }
}
