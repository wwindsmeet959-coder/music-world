package p019f0;

import E2.m;
import I0.C0091h;
import P0.k;
import S0.p;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import p009c0.C0501c;
import p009c0.C0516s;
import p009c0.r;
import p015e0.b;
import p015e0.c;
import p023g0.a;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class o extends View {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p f7893n = new p(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f7894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0516s f7895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f7896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Outline f7898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public P0.b f7900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k f7901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public m f7902l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f7903m;

    public o(a aVar, C0516s c0516s, b bVar) {
        super(aVar.getContext());
        this.f7894d = aVar;
        this.f7895e = c0516s;
        this.f7896f = bVar;
        setOutlineProvider(f7893n);
        this.f7899i = true;
        this.f7900j = c.f7683a;
        this.f7901k = k.f2771d;
        d.f7809a.getClass();
        this.f7902l = a.f7783g;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [D2.c, E2.m] */
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C0516s c0516s = this.f7895e;
        C0501c c0501c = c0516s.f7291a;
        Canvas canvas2 = c0501c.f7262a;
        c0501c.f7262a = canvas;
        P0.b bVar = this.f7900j;
        k kVar = this.f7901k;
        long jM = d.m(getWidth(), getHeight());
        b bVar2 = this.f7903m;
        ?? r9 = this.f7902l;
        b bVar3 = this.f7896f;
        P0.b bVarL = bVar3.f7680e.l();
        C0091h c0091h = bVar3.f7680e;
        k kVarN = c0091h.n();
        r rVarJ = c0091h.j();
        long jO = c0091h.o();
        b bVar4 = (b) c0091h.f1745f;
        c0091h.w(bVar);
        c0091h.y(kVar);
        c0091h.v(c0501c);
        c0091h.z(jM);
        c0091h.f1745f = bVar2;
        c0501c.n();
        try {
            r9.invoke(bVar3);
            c0501c.l();
            c0091h.w(bVarL);
            c0091h.y(kVarN);
            c0091h.v(rVarJ);
            c0091h.z(jO);
            c0091h.f1745f = bVar4;
            c0516s.f7291a.f7262a = canvas2;
            this.f7897g = false;
        } catch (Throwable th) {
            c0501c.l();
            c0091h.w(bVarL);
            c0091h.y(kVarN);
            c0091h.v(rVarJ);
            c0091h.z(jO);
            c0091h.f1745f = bVar4;
            throw th;
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.f7899i;
    }

    public final C0516s getCanvasHolder() {
        return this.f7895e;
    }

    public final View getOwnerView() {
        return this.f7894d;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f7899i;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f7897g) {
            return;
        }
        this.f7897g = true;
        super.invalidate();
    }

    @Override // android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z3) {
        if (this.f7899i != z3) {
            this.f7899i = z3;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z3) {
        this.f7897g = z3;
    }
}
