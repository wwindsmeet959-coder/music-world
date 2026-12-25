package p081v0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import p009c0.AbstractC0514p;
import p009c0.C0501c;
import p009c0.C0516s;
import p009c0.I;
import p009c0.K;
import p057p.F;
import p069s0.A;

/* JADX INFO: loaded from: classes.dex */
public final class A0 implements InterfaceC0875h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RenderNode f11680a = F.c();

    @Override // p081v0.InterfaceC0875h0
    public final void A(float f4) {
        this.f11680a.setElevation(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final int B() {
        return this.f11680a.getRight();
    }

    @Override // p081v0.InterfaceC0875h0
    public final boolean C() {
        return this.f11680a.getClipToOutline();
    }

    @Override // p081v0.InterfaceC0875h0
    public final void D(int i4) {
        this.f11680a.offsetTopAndBottom(i4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void E(boolean z3) {
        this.f11680a.setClipToOutline(z3);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void F(int i4) {
        RenderNode renderNode = this.f11680a;
        if (AbstractC0514p.p(i4, 1)) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (AbstractC0514p.p(i4, 2)) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    @Override // p081v0.InterfaceC0875h0
    public final void G(Outline outline) {
        this.f11680a.setOutline(outline);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void H(int i4) {
        this.f11680a.setSpotShadowColor(i4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final boolean I() {
        return this.f11680a.setHasOverlappingRendering(true);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void J(Matrix matrix) {
        this.f11680a.getMatrix(matrix);
    }

    @Override // p081v0.InterfaceC0875h0
    public final float K() {
        return this.f11680a.getElevation();
    }

    @Override // p081v0.InterfaceC0875h0
    public final void L(C0516s c0516s, I i4, A a3) {
        RecordingCanvas recordingCanvasBeginRecording = this.f11680a.beginRecording();
        C0501c c0501c = c0516s.f7291a;
        Canvas canvas = c0501c.f7262a;
        c0501c.f7262a = recordingCanvasBeginRecording;
        if (i4 != null) {
            c0501c.n();
            c0501c.m(i4, 1);
        }
        a3.invoke(c0501c);
        if (i4 != null) {
            c0501c.l();
        }
        c0516s.f7291a.f7262a = canvas;
        this.f11680a.endRecording();
    }

    @Override // p081v0.InterfaceC0875h0
    public final float a() {
        return this.f11680a.getAlpha();
    }

    @Override // p081v0.InterfaceC0875h0
    public final void b(float f4) {
        this.f11680a.setRotationY(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void c(float f4) {
        this.f11680a.setAlpha(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final int d() {
        return this.f11680a.getHeight();
    }

    @Override // p081v0.InterfaceC0875h0
    public final void e(float f4) {
        this.f11680a.setRotationZ(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void f(float f4) {
        this.f11680a.setTranslationY(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void g(float f4) {
        this.f11680a.setScaleX(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void h() {
        this.f11680a.discardDisplayList();
    }

    @Override // p081v0.InterfaceC0875h0
    public final void i(float f4) {
        this.f11680a.setTranslationX(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void j(float f4) {
        this.f11680a.setScaleY(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final int k() {
        return this.f11680a.getWidth();
    }

    @Override // p081v0.InterfaceC0875h0
    public final void l(K k4) {
        if (Build.VERSION.SDK_INT >= 31) {
            B0.f11683a.a(this.f11680a, k4);
        }
    }

    @Override // p081v0.InterfaceC0875h0
    public final void m(float f4) {
        this.f11680a.setCameraDistance(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final boolean n() {
        return this.f11680a.hasDisplayList();
    }

    @Override // p081v0.InterfaceC0875h0
    public final void o(float f4) {
        this.f11680a.setRotationX(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void p(int i4) {
        this.f11680a.offsetLeftAndRight(i4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final int q() {
        return this.f11680a.getBottom();
    }

    @Override // p081v0.InterfaceC0875h0
    public final boolean r() {
        return this.f11680a.getClipToBounds();
    }

    @Override // p081v0.InterfaceC0875h0
    public final void s(Canvas canvas) {
        canvas.drawRenderNode(this.f11680a);
    }

    @Override // p081v0.InterfaceC0875h0
    public final int t() {
        return this.f11680a.getTop();
    }

    @Override // p081v0.InterfaceC0875h0
    public final int u() {
        return this.f11680a.getLeft();
    }

    @Override // p081v0.InterfaceC0875h0
    public final void v(float f4) {
        this.f11680a.setPivotX(f4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void w(boolean z3) {
        this.f11680a.setClipToBounds(z3);
    }

    @Override // p081v0.InterfaceC0875h0
    public final boolean x(int i4, int i5, int i6, int i7) {
        return this.f11680a.setPosition(i4, i5, i6, i7);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void y(int i4) {
        this.f11680a.setAmbientShadowColor(i4);
    }

    @Override // p081v0.InterfaceC0875h0
    public final void z(float f4) {
        this.f11680a.setPivotY(f4);
    }
}
