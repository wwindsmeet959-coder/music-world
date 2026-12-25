package A0;

import A.J;
import A.u;
import J.C0103d;
import Q2.AbstractC0180y;
import Q2.B;
import Q2.i0;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;
import p009c0.AbstractC0502d;
import p009c0.AbstractC0514p;
import p009c0.C0501c;
import p064q2.y;
import p077u0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class h implements ScrollCaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.n f135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P0.i f136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V2.c f138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f139e;

    public h(B0.n nVar, P0.i iVar, V2.c cVar, m mVar) {
        this.f135a = nVar;
        this.f136b = iVar;
        this.f137c = mVar;
        this.f138d = new V2.c(cVar.f5095d.z(i.f140d));
        this.f139e = new k(iVar.a(), new g(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:53:0x0135  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(h hVar, ScrollCaptureSession scrollCaptureSession, P0.i iVar, w2.c cVar) {
        e eVar;
        int i4;
        int i5;
        h hVar2;
        ScrollCaptureSession scrollCaptureSessionE;
        int i6;
        int i7;
        int iC;
        int iC2;
        int i8;
        Z zC;
        Canvas canvasLockHardwareCanvas;
        hVar.getClass();
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i9 = eVar.f126k;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                eVar.f126k = i9 - Integer.MIN_VALUE;
            } else {
                eVar = new e(hVar, cVar);
            }
        } else {
            eVar = new e(hVar, cVar);
        }
        Object obj = eVar.f124i;
        p083v2.a aVar = p083v2.a.f12117d;
        int i10 = eVar.f126k;
        if (i10 != 0) {
            if (i10 == 1) {
                int i11 = eVar.f123h;
                int i12 = eVar.f122g;
                iVar = eVar.f121f;
                ScrollCaptureSession scrollCaptureSessionE2 = a.e(eVar.f120e);
                h hVar3 = eVar.f119d;
                p064q2.a.e(obj);
                i5 = i11;
                i4 = i12;
                scrollCaptureSession = scrollCaptureSessionE2;
                hVar = hVar3;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i7 = eVar.f123h;
                i6 = eVar.f122g;
                iVar = eVar.f121f;
                scrollCaptureSessionE = a.e(eVar.f120e);
                hVar2 = eVar.f119d;
                p064q2.a.e(obj);
            }
            k kVar = hVar2.f139e;
            iC = E1.b.C(i6 - G2.a.H(kVar.f146b), 0, kVar.f145a);
            k kVar2 = hVar2.f139e;
            iC2 = E1.b.C(i7 - G2.a.H(kVar2.f146b), 0, kVar2.f145a);
            i8 = iVar.f2766a;
            if (iC == iC2) {
                return P0.i.f2765e;
            }
            zC = hVar2.f135a.c();
            if (zC != null) {
                throw new IllegalStateException("Could not find coordinator for semantics node.");
            }
            canvasLockHardwareCanvas = scrollCaptureSessionE.getSurface().lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
                Canvas canvas = AbstractC0502d.f7265a;
                C0501c c0501c = new C0501c();
                c0501c.f7262a = canvasLockHardwareCanvas;
                c0501c.j(-i8, -iC);
                zC.N0(c0501c, null);
                int iH = G2.a.H(hVar2.f139e.f146b);
                return new P0.i(i8, iC + iH, iVar.f2768c, iC2 + iH);
            } finally {
                scrollCaptureSessionE.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
            }
        }
        p064q2.a.e(obj);
        i4 = iVar.f2767b;
        k kVar3 = hVar.f139e;
        eVar.f119d = hVar;
        eVar.f120e = scrollCaptureSession;
        eVar.f121f = iVar;
        eVar.f122g = i4;
        i5 = iVar.f2769d;
        eVar.f123h = i5;
        eVar.f126k = 1;
        if (i4 > i5) {
            kVar3.getClass();
            throw new IllegalArgumentException(("Expected min=" + i4 + " ≤ max=" + i5).toString());
        }
        int i13 = i5 - i4;
        int i14 = kVar3.f145a;
        if (i13 > i14) {
            throw new IllegalArgumentException(p046m0.a.d(i13, i14, "Expected range (", ") to be ≤ viewportSize=").toString());
        }
        float f4 = i4;
        float f5 = kVar3.f146b;
        Object obj2 = y.f10150a;
        if (f4 < f5 || i5 > i14 + f5) {
            Object objB = kVar3.b((f4 < f5 ? i4 : i5 - i14) - f5, eVar);
            if (objB != aVar) {
                objB = obj2;
            }
            if (objB == aVar) {
                obj2 = objB;
            }
        }
        if (obj2 == aVar) {
            return aVar;
        }
        f fVar = f.f127f;
        eVar.f119d = hVar;
        eVar.f120e = scrollCaptureSession;
        eVar.f121f = iVar;
        eVar.f122g = i4;
        eVar.f123h = i5;
        eVar.f126k = 2;
        if (C0103d.I(eVar.getContext()).c(fVar, eVar) == aVar) {
            return aVar;
        }
        hVar2 = hVar;
        scrollCaptureSessionE = scrollCaptureSession;
        i6 = i4;
        i7 = i5;
        k kVar4 = hVar2.f139e;
        iC = E1.b.C(i6 - G2.a.H(kVar4.f146b), 0, kVar4.f145a);
        k kVar5 = hVar2.f139e;
        iC2 = E1.b.C(i7 - G2.a.H(kVar5.f146b), 0, kVar5.f145a);
        i8 = iVar.f2766a;
        if (iC == iC2) {
            return P0.i.f2765e;
        }
        zC = hVar2.f135a.c();
        if (zC != null) {
            throw new IllegalStateException("Could not find coordinator for semantics node.");
        }
        canvasLockHardwareCanvas = scrollCaptureSessionE.getSurface().lockHardwareCanvas();
        canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
        Canvas canvas2 = AbstractC0502d.f7265a;
        C0501c c0501c2 = new C0501c();
        c0501c2.f7262a = canvasLockHardwareCanvas;
        c0501c2.j(-i8, -iC);
        zC.N0(c0501c2, null);
        int iH2 = G2.a.H(hVar2.f139e.f146b);
        return new P0.i(i8, iC + iH2, iVar.f2768c, iC2 + iH2);
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        AbstractC0180y.q(this.f138d, i0.f2969e, null, new c(this, runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        B bQ = AbstractC0180y.q(this.f138d, null, null, new d(this, scrollCaptureSession, rect, consumer, null), 3);
        int i4 = 1;
        bQ.i(new J(i4, cancellationSignal));
        cancellationSignal.setOnCancelListener(new u(i4, bQ));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(AbstractC0514p.B(this.f136b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f139e.f146b = 0.0f;
        m mVar = this.f137c;
        mVar.f148a.setValue(Boolean.TRUE);
        runnable.run();
    }
}
