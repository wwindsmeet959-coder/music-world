package p019f0;

import A.J;
import I0.C0091h;
import P0.k;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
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
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0516s f7837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f7838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RenderNode f7839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Matrix f7841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7845j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7846k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f7847l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f7848m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f7849n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f7850o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f7851p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f7852q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f7853r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f7854s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f7855t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f7856u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f7857v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f7858w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public K f7859x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f7860y;

    public g() {
        C0516s c0516s = new C0516s();
        b bVar = new b();
        this.f7837b = c0516s;
        this.f7838c = bVar;
        RenderNode renderNodeC = f.c();
        this.f7839d = renderNodeC;
        this.f7840e = 0L;
        renderNodeC.setClipToBounds(false);
        k(renderNodeC, 0);
        this.f7843h = 1.0f;
        this.f7844i = 3;
        this.f7845j = 1.0f;
        this.f7846k = 1.0f;
        long j4 = C0518u.f7293b;
        this.f7850o = j4;
        this.f7851p = j4;
        this.f7855t = 8.0f;
        this.f7860y = 0;
    }

    public static void k(RenderNode renderNode, int i4) {
        if (AbstractC0551d.i(i4, 1)) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (AbstractC0551d.i(i4, 2)) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // p019f0.d
    public final void A(boolean z3) {
        this.f7856u = z3;
        d();
    }

    @Override // p019f0.d
    public final int B() {
        return this.f7860y;
    }

    @Override // p019f0.d
    public final float C() {
        return this.f7852q;
    }

    @Override // p019f0.d
    public final void D(int i4) {
        this.f7860y = i4;
        if (!AbstractC0551d.i(i4, 1) && AbstractC0514p.o(this.f7844i, 3) && this.f7859x == null) {
            k(this.f7839d, this.f7860y);
        } else {
            k(this.f7839d, 1);
        }
    }

    @Override // p019f0.d
    public final void E(long j4) {
        this.f7851p = j4;
        this.f7839d.setSpotShadowColor(AbstractC0514p.F(j4));
    }

    @Override // p019f0.d
    public final void F(r rVar) {
        AbstractC0502d.a(rVar).drawRenderNode(this.f7839d);
    }

    @Override // p019f0.d
    public final Matrix G() {
        Matrix matrix = this.f7841f;
        if (matrix == null) {
            matrix = new Matrix();
            this.f7841f = matrix;
        }
        this.f7839d.getMatrix(matrix);
        return matrix;
    }

    @Override // p019f0.d
    public final float H() {
        return this.f7853r;
    }

    @Override // p019f0.d
    public final float I() {
        return this.f7849n;
    }

    @Override // p019f0.d
    public final float J() {
        return this.f7846k;
    }

    @Override // p019f0.d
    public final float K() {
        return this.f7854s;
    }

    @Override // p019f0.d
    public final int L() {
        return this.f7844i;
    }

    @Override // p019f0.d
    public final void M(long j4) {
        if (a.u0(j4)) {
            this.f7839d.resetPivot();
        } else {
            this.f7839d.setPivotX(c.d(j4));
            this.f7839d.setPivotY(c.e(j4));
        }
    }

    @Override // p019f0.d
    public final long N() {
        return this.f7850o;
    }

    @Override // p019f0.d
    public final float a() {
        return this.f7843h;
    }

    @Override // p019f0.d
    public final void b(float f4) {
        this.f7853r = f4;
        this.f7839d.setRotationY(f4);
    }

    @Override // p019f0.d
    public final void c(float f4) {
        this.f7843h = f4;
        this.f7839d.setAlpha(f4);
    }

    public final void d() {
        boolean z3 = this.f7856u;
        boolean z4 = false;
        boolean z5 = z3 && !this.f7842g;
        if (z3 && this.f7842g) {
            z4 = true;
        }
        if (z5 != this.f7857v) {
            this.f7857v = z5;
            this.f7839d.setClipToBounds(z5);
        }
        if (z4 != this.f7858w) {
            this.f7858w = z4;
            this.f7839d.setClipToOutline(z4);
        }
    }

    @Override // p019f0.d
    public final void e(float f4) {
        this.f7854s = f4;
        this.f7839d.setRotationZ(f4);
    }

    @Override // p019f0.d
    public final void f(float f4) {
        this.f7848m = f4;
        this.f7839d.setTranslationY(f4);
    }

    @Override // p019f0.d
    public final void g(float f4) {
        this.f7845j = f4;
        this.f7839d.setScaleX(f4);
    }

    @Override // p019f0.d
    public final void h() {
        this.f7839d.discardDisplayList();
    }

    @Override // p019f0.d
    public final void i(float f4) {
        this.f7847l = f4;
        this.f7839d.setTranslationX(f4);
    }

    @Override // p019f0.d
    public final void j(float f4) {
        this.f7846k = f4;
        this.f7839d.setScaleY(f4);
    }

    @Override // p019f0.d
    public final void l(K k4) {
        this.f7859x = k4;
        if (Build.VERSION.SDK_INT >= 31) {
            n.f7892a.a(this.f7839d, k4);
        }
    }

    @Override // p019f0.d
    public final void m(float f4) {
        this.f7855t = f4;
        this.f7839d.setCameraDistance(f4);
    }

    @Override // p019f0.d
    public final boolean n() {
        return this.f7839d.hasDisplayList();
    }

    @Override // p019f0.d
    public final void o(float f4) {
        this.f7852q = f4;
        this.f7839d.setRotationX(f4);
    }

    @Override // p019f0.d
    public final float p() {
        return this.f7845j;
    }

    @Override // p019f0.d
    public final void q(float f4) {
        this.f7849n = f4;
        this.f7839d.setElevation(f4);
    }

    @Override // p019f0.d
    public final float r() {
        return this.f7848m;
    }

    @Override // p019f0.d
    public final K s() {
        return this.f7859x;
    }

    @Override // p019f0.d
    public final long t() {
        return this.f7851p;
    }

    @Override // p019f0.d
    public final void u(long j4) {
        this.f7850o = j4;
        this.f7839d.setAmbientShadowColor(AbstractC0514p.F(j4));
    }

    @Override // p019f0.d
    public final void v(Outline outline, long j4) {
        this.f7839d.setOutline(outline);
        this.f7842g = outline != null;
        d();
    }

    @Override // p019f0.d
    public final float w() {
        return this.f7855t;
    }

    @Override // p019f0.d
    public final void x(int i4, long j4, int i5) {
        this.f7839d.setPosition(i4, i5, ((int) (j4 >> 32)) + i4, ((int) (4294967295L & j4)) + i5);
        this.f7840e = d.R(j4);
    }

    @Override // p019f0.d
    public final float y() {
        return this.f7847l;
    }

    @Override // p019f0.d
    public final void z(P0.b bVar, k kVar, b bVar2, J j4) {
        b bVar3 = this.f7838c;
        RecordingCanvas recordingCanvasBeginRecording = this.f7839d.beginRecording();
        try {
            C0516s c0516s = this.f7837b;
            C0501c c0501c = c0516s.f7291a;
            Canvas canvas = c0501c.f7262a;
            c0501c.f7262a = recordingCanvasBeginRecording;
            C0091h c0091h = bVar3.f7680e;
            c0091h.w(bVar);
            c0091h.y(kVar);
            c0091h.f1745f = bVar2;
            c0091h.z(this.f7840e);
            c0091h.v(c0501c);
            j4.invoke(bVar3);
            c0516s.f7291a.f7262a = canvas;
        } finally {
            this.f7839d.endRecording();
        }
    }
}
