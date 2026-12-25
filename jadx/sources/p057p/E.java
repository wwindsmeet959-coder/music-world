package p057p;

import A.G;
import I0.C0091h;
import P0.k;
import Z.f;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;
import p000a.a;
import p005b0.c;
import p009c0.AbstractC0502d;
import p009c0.C0501c;
import p009c0.r;
import p015e0.b;
import p072t.Z;
import p077u0.F;
import p081v0.K;

/* JADX INFO: loaded from: classes.dex */
public final class E extends K implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9756c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0688n f9757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f9758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f9759f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public E(C0688n c0688n, G g4) {
        this.f9757d = c0688n;
        this.f9758e = g4;
    }

    public static boolean x(float f4, EdgeEffect edgeEffect, Canvas canvas) {
        if (f4 == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f4);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public static boolean y(float f4, long j4, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f4);
        canvas.translate(c.d(j4), c.e(j4));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // Z.f
    public final void d(F f4) {
        boolean zY;
        boolean zX;
        float f5;
        switch (this.f9756c) {
            case 0:
                b bVar = f4.f11158d;
                long jB = bVar.b();
                C0688n c0688n = this.f9757d;
                c0688n.l(jB);
                if (p005b0.f.f(bVar.b())) {
                    f4.c();
                    return;
                }
                f4.c();
                c0688n.f9922f.getValue();
                Canvas canvasA = AbstractC0502d.a(bVar.f7680e.j());
                G g4 = this.f9758e;
                boolean zF = G.f(g4.f9768f);
                Z z3 = ((o0) this.f9759f).f9933b;
                if (zF) {
                    zY = y(270.0f, a.P(-p005b0.f.b(bVar.b()), f4.E(z3.a(f4.getLayoutDirection()))), g4.c(), canvasA);
                } else {
                    zY = false;
                }
                if (G.f(g4.f9766d)) {
                    zY = y(0.0f, a.P(0.0f, f4.E(z3.f10829b)), g4.e(), canvasA) || zY;
                }
                if (G.f(g4.f9769g)) {
                    zY = y(90.0f, a.P(0.0f, f4.E(z3.b(f4.getLayoutDirection())) + (-((float) G2.a.H(p005b0.f.e(bVar.b()))))), g4.d(), canvasA) || zY;
                }
                if (G.f(g4.f9767e)) {
                    zY = y(180.0f, a.P(-p005b0.f.e(bVar.b()), (-p005b0.f.b(bVar.b())) + f4.E(z3.f10831d)), g4.b(), canvasA) || zY;
                }
                if (zY) {
                    c0688n.g();
                    return;
                }
                return;
            default:
                b bVar2 = f4.f11158d;
                long jB2 = bVar2.b();
                C0688n c0688n2 = this.f9757d;
                c0688n2.l(jB2);
                if (p005b0.f.f(bVar2.b())) {
                    f4.c();
                    return;
                }
                c0688n2.f9922f.getValue();
                float fE = f4.E(AbstractC0698y.f9980a);
                Canvas canvasA2 = AbstractC0502d.a(bVar2.f7680e.j());
                G g5 = this.f9758e;
                boolean z4 = G.f(g5.f9766d) || G.g(g5.f9770h) || G.f(g5.f9767e) || G.g(g5.f9771i);
                boolean z5 = G.f(g5.f9768f) || G.g(g5.f9772j) || G.f(g5.f9769g) || G.g(g5.f9773k);
                if (z4 && z5) {
                    z().setPosition(0, 0, canvasA2.getWidth(), canvasA2.getHeight());
                } else if (z4) {
                    z().setPosition(0, 0, (G2.a.H(fE) * 2) + canvasA2.getWidth(), canvasA2.getHeight());
                } else {
                    if (!z5) {
                        f4.c();
                        return;
                    }
                    z().setPosition(0, 0, canvasA2.getWidth(), (G2.a.H(fE) * 2) + canvasA2.getHeight());
                }
                RecordingCanvas recordingCanvasBeginRecording = z().beginRecording();
                if (G.g(g5.f9772j)) {
                    EdgeEffect edgeEffectA = g5.f9772j;
                    if (edgeEffectA == null) {
                        edgeEffectA = g5.a();
                        g5.f9772j = edgeEffectA;
                    }
                    x(90.0f, edgeEffectA, recordingCanvasBeginRecording);
                    edgeEffectA.finish();
                }
                boolean zF2 = G.f(g5.f9768f);
                C0689o c0689o = C0689o.f9931a;
                if (zF2) {
                    EdgeEffect edgeEffectC = g5.c();
                    zX = x(270.0f, edgeEffectC, recordingCanvasBeginRecording);
                    if (G.g(g5.f9768f)) {
                        float fE2 = c.e(c0688n2.c());
                        EdgeEffect edgeEffectA2 = g5.f9772j;
                        if (edgeEffectA2 == null) {
                            edgeEffectA2 = g5.a();
                            g5.f9772j = edgeEffectA2;
                        }
                        int i4 = Build.VERSION.SDK_INT;
                        float fB = i4 >= 31 ? c0689o.b(edgeEffectC) : 0.0f;
                        float f6 = 1 - fE2;
                        if (i4 >= 31) {
                            c0689o.c(edgeEffectA2, fB, f6);
                        } else {
                            edgeEffectA2.onPull(fB, f6);
                        }
                    } else {
                        fE = fE;
                    }
                } else {
                    fE = fE;
                    zX = false;
                }
                if (G.g(g5.f9770h)) {
                    EdgeEffect edgeEffectA3 = g5.f9770h;
                    if (edgeEffectA3 == null) {
                        edgeEffectA3 = g5.a();
                        g5.f9770h = edgeEffectA3;
                    }
                    x(180.0f, edgeEffectA3, recordingCanvasBeginRecording);
                    edgeEffectA3.finish();
                }
                if (G.f(g5.f9766d)) {
                    EdgeEffect edgeEffectE = g5.e();
                    boolean z6 = x(0.0f, edgeEffectE, recordingCanvasBeginRecording) || zX;
                    if (G.g(g5.f9766d)) {
                        float fD = c.d(c0688n2.c());
                        EdgeEffect edgeEffectA4 = g5.f9770h;
                        if (edgeEffectA4 == null) {
                            edgeEffectA4 = g5.a();
                            g5.f9770h = edgeEffectA4;
                        }
                        int i5 = Build.VERSION.SDK_INT;
                        float fB2 = i5 >= 31 ? c0689o.b(edgeEffectE) : 0.0f;
                        if (i5 >= 31) {
                            c0689o.c(edgeEffectA4, fB2, fD);
                        } else {
                            edgeEffectA4.onPull(fB2, fD);
                        }
                    }
                    zX = z6;
                }
                if (G.g(g5.f9773k)) {
                    EdgeEffect edgeEffectA5 = g5.f9773k;
                    if (edgeEffectA5 == null) {
                        edgeEffectA5 = g5.a();
                        g5.f9773k = edgeEffectA5;
                    }
                    x(270.0f, edgeEffectA5, recordingCanvasBeginRecording);
                    edgeEffectA5.finish();
                }
                if (G.f(g5.f9769g)) {
                    EdgeEffect edgeEffectD = g5.d();
                    boolean z7 = x(90.0f, edgeEffectD, recordingCanvasBeginRecording) || zX;
                    if (G.g(g5.f9769g)) {
                        float fE3 = c.e(c0688n2.c());
                        EdgeEffect edgeEffectA6 = g5.f9773k;
                        if (edgeEffectA6 == null) {
                            edgeEffectA6 = g5.a();
                            g5.f9773k = edgeEffectA6;
                        }
                        int i6 = Build.VERSION.SDK_INT;
                        float fB3 = i6 >= 31 ? c0689o.b(edgeEffectD) : 0.0f;
                        if (i6 >= 31) {
                            c0689o.c(edgeEffectA6, fB3, fE3);
                        } else {
                            edgeEffectA6.onPull(fB3, fE3);
                        }
                    }
                    zX = z7;
                }
                if (G.g(g5.f9771i)) {
                    EdgeEffect edgeEffectA7 = g5.f9771i;
                    if (edgeEffectA7 == null) {
                        edgeEffectA7 = g5.a();
                        g5.f9771i = edgeEffectA7;
                    }
                    f5 = 0.0f;
                    x(0.0f, edgeEffectA7, recordingCanvasBeginRecording);
                    edgeEffectA7.finish();
                } else {
                    f5 = 0.0f;
                }
                if (G.f(g5.f9767e)) {
                    EdgeEffect edgeEffectB = g5.b();
                    boolean z8 = x(180.0f, edgeEffectB, recordingCanvasBeginRecording) || zX;
                    if (G.g(g5.f9767e)) {
                        float fD2 = c.d(c0688n2.c());
                        EdgeEffect edgeEffectA8 = g5.f9771i;
                        if (edgeEffectA8 == null) {
                            edgeEffectA8 = g5.a();
                            g5.f9771i = edgeEffectA8;
                        }
                        int i7 = Build.VERSION.SDK_INT;
                        float fB4 = i7 >= 31 ? c0689o.b(edgeEffectB) : f5;
                        float f7 = 1 - fD2;
                        if (i7 >= 31) {
                            c0689o.c(edgeEffectA8, fB4, f7);
                        } else {
                            edgeEffectA8.onPull(fB4, f7);
                        }
                    }
                    zX = z8;
                }
                if (zX) {
                    c0688n2.g();
                }
                float f8 = z5 ? f5 : fE;
                if (!z4) {
                    f5 = fE;
                }
                k layoutDirection = f4.getLayoutDirection();
                C0501c c0501c = new C0501c();
                c0501c.f7262a = recordingCanvasBeginRecording;
                long jB3 = bVar2.b();
                P0.b bVarL = bVar2.f7680e.l();
                k kVarN = bVar2.f7680e.n();
                r rVarJ = bVar2.f7680e.j();
                long jO = bVar2.f7680e.o();
                C0091h c0091h = bVar2.f7680e;
                p019f0.b bVar3 = (p019f0.b) c0091h.f1745f;
                c0091h.w(f4);
                c0091h.y(layoutDirection);
                c0091h.v(c0501c);
                c0091h.z(jB3);
                c0091h.f1745f = null;
                c0501c.n();
                try {
                    ((G) bVar2.f7680e.f1744e).B(f8, f5);
                    try {
                        f4.c();
                        float f9 = -f8;
                        float f10 = -f5;
                        ((G) bVar2.f7680e.f1744e).B(f9, f10);
                        c0501c.l();
                        C0091h c0091h2 = bVar2.f7680e;
                        c0091h2.w(bVarL);
                        c0091h2.y(kVarN);
                        c0091h2.v(rVarJ);
                        c0091h2.z(jO);
                        c0091h2.f1745f = bVar3;
                        z().endRecording();
                        int iSave = canvasA2.save();
                        canvasA2.translate(f9, f10);
                        canvasA2.drawRenderNode(z());
                        canvasA2.restoreToCount(iSave);
                        return;
                    } catch (Throwable th) {
                        ((G) bVar2.f7680e.f1744e).B(-f8, -f5);
                        throw th;
                    }
                } catch (Throwable th2) {
                    c0501c.l();
                    C0091h c0091h3 = bVar2.f7680e;
                    c0091h3.w(bVarL);
                    c0091h3.y(kVarN);
                    c0091h3.v(rVarJ);
                    c0091h3.z(jO);
                    c0091h3.f1745f = bVar3;
                    throw th2;
                }
        }
    }

    public RenderNode z() {
        RenderNode renderNode = (RenderNode) this.f9759f;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeM = p019f0.f.m();
        this.f9759f = renderNodeM;
        return renderNodeM;
    }

    public E(C0688n c0688n, G g4, o0 o0Var) {
        this.f9757d = c0688n;
        this.f9758e = g4;
        this.f9759f = o0Var;
    }
}
