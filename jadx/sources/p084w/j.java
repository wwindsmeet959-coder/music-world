package p084w;

import D2.a;
import android.graphics.Rect;
import android.view.View;
import p005b0.d;
import p064q2.y;
import p077u0.AbstractC0807f;
import p077u0.InterfaceC0814m;
import p077u0.Z;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class j implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0814m f12201d;

    public j(InterfaceC0814m interfaceC0814m) {
        this.f12201d = interfaceC0814m;
    }

    @Override // p084w.a
    public final Object p0(Z z3, a aVar, c cVar) {
        View viewX = AbstractC0807f.x(this.f12201d);
        long jA0 = z3.a0(0L);
        d dVar = (d) aVar.a();
        d dVarH = dVar != null ? dVar.h(jA0) : null;
        if (dVarH != null) {
            viewX.requestRectangleOnScreen(new Rect((int) dVarH.f7062a, (int) dVarH.f7063b, (int) dVarH.f7064c, (int) dVarH.f7065d), false);
        }
        return y.f10150a;
    }
}
