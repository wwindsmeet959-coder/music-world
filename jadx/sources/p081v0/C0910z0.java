package p081v0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import p009c0.AbstractC0514p;
import p009c0.C0501c;
import p009c0.C0516s;
import p009c0.I;
import p009c0.K;
import p069s0.A;

/* JADX INFO: renamed from: v0.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0910z0 implements InterfaceC0875h0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f12110g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RenderNode f12111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12116f;

    public C0910z0(C0897t c0897t) {
        RenderNode renderNodeCreate = RenderNode.create("Compose", c0897t);
        this.f12111a = renderNodeCreate;
        if (f12110g) {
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
                E0 e4 = E0.f11739a;
                e4.c(renderNodeCreate, e4.a(renderNodeCreate));
                e4.d(renderNodeCreate, e4.b(renderNodeCreate));
            }
            D0.f11737a.a(renderNodeCreate);
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            f12110g = false;
        }
    }

    @Override // p081v0.InterfaceC0875h0
    public final void A(float f4) {
        this.f12111a.setElevation(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final int B() {
        return this.f12114d;
    }

    @Override // p081v0.InterfaceC0875h0
    public final boolean C() {
        return this.f12111a.getClipToOutline();
    }

    @Override // p081v0.InterfaceC0875h0
    public final void D(int i4) {
        this.f12113c += i4;
        this.f12115e += i4;
        this.f12111a.offsetTopAndBottom(i4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void E(boolean z3) {
        this.f12111a.setClipToOutline(z3);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void F(int i4) {
        if (AbstractC0514p.p(i4, 1)) {
            this.f12111a.setLayerType(2);
            this.f12111a.setHasOverlappingRendering(true);
        } else if (AbstractC0514p.p(i4, 2)) {
            this.f12111a.setLayerType(0);
            this.f12111a.setHasOverlappingRendering(false);
        } else {
            this.f12111a.setLayerType(0);
            this.f12111a.setHasOverlappingRendering(true);
        }
    }

    @Override // p081v0.InterfaceC0875h0
    public final void G(Outline outline) {
        this.f12111a.setOutline(outline);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void H(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            E0.f11739a.d(this.f12111a, i4);
        }
    }

    @Override // p081v0.InterfaceC0875h0
    public final boolean I() {
        return this.f12111a.setHasOverlappingRendering(true);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void J(Matrix matrix) {
        this.f12111a.getMatrix(matrix);
    }

    @Override // p081v0.InterfaceC0875h0
    public final float K() {
        return this.f12111a.getElevation();
    }

    @Override // p081v0.InterfaceC0875h0
    public final void L(C0516s c0516s, I i4, A a3) {
        DisplayListCanvas displayListCanvasStart = this.f12111a.start(k(), d());
        Canvas canvasW = c0516s.a().w();
        c0516s.a().x((Canvas) displayListCanvasStart);
        C0501c c0501cA = c0516s.a();
        if (i4 != null) {
            c0501cA.n();
            c0501cA.m(i4, 1);
        }
        a3.invoke(c0501cA);
        if (i4 != null) {
            c0501cA.l();
        }
        c0516s.a().x(canvasW);
        this.f12111a.end(displayListCanvasStart);
    }

    @Override // p081v0.InterfaceC0875h0
    public final float a() {
        return this.f12111a.getAlpha();
    }

    @Override // p081v0.InterfaceC0875h0
    public final void b(float f4) {
        this.f12111a.setRotationY(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void c(float f4) {
        this.f12111a.setAlpha(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final int d() {
        return this.f12115e - this.f12113c;
    }

    @Override // p081v0.InterfaceC0875h0
    public final void e(float f4) {
        this.f12111a.setRotation(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void f(float f4) {
        this.f12111a.setTranslationY(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void g(float f4) {
        this.f12111a.setScaleX(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void h() {
        D0.f11737a.a(this.f12111a);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void i(float f4) {
        this.f12111a.setTranslationX(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void j(float f4) {
        this.f12111a.setScaleY(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final int k() {
        return this.f12114d - this.f12112b;
    }

    @Override // p081v0.InterfaceC0875h0
    public final void l(K k4) {
    }

    @Override // p081v0.InterfaceC0875h0
    public final void m(float f4) {
        this.f12111a.setCameraDistance(-f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final boolean n() {
        return this.f12111a.isValid();
    }

    @Override // p081v0.InterfaceC0875h0
    public final void o(float f4) {
        this.f12111a.setRotationX(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void p(int i4) {
        this.f12112b += i4;
        this.f12114d += i4;
        this.f12111a.offsetLeftAndRight(i4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final int q() {
        return this.f12115e;
    }

    @Override // p081v0.InterfaceC0875h0
    public final boolean r() {
        return this.f12116f;
    }

    @Override // p081v0.InterfaceC0875h0
    public final void s(Canvas canvas) {
        ((DisplayListCanvas) canvas).drawRenderNode(this.f12111a);
    }

    @Override // p081v0.InterfaceC0875h0
    public final int t() {
        return this.f12113c;
    }

    @Override // p081v0.InterfaceC0875h0
    public final int u() {
        return this.f12112b;
    }

    @Override // p081v0.InterfaceC0875h0
    public final void v(float f4) {
        this.f12111a.setPivotX(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void w(boolean z3) {
        this.f12116f = z3;
        this.f12111a.setClipToBounds(z3);
    }

    @Override // p081v0.InterfaceC0875h0
    public final boolean x(int i4, int i5, int i6, int i7) {
        this.f12112b = i4;
        this.f12113c = i5;
        this.f12114d = i6;
        this.f12115e = i7;
        return this.f12111a.setLeftTopRightBottom(i4, i5, i6, i7);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void y(int i4) {
        if (Build.VERSION.SDK_INT >= 28) {
            E0.f11739a.c(this.f12111a, i4);
        }
    }

    @Override // p081v0.InterfaceC0875h0
    public final void z(float f4) {
        this.f12111a.setPivotY(f4);
    }
}
