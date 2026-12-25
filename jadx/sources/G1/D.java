package G1;

import J.C0119l;
import J.C0127p;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f1315a = p3.l.B(0, 0, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Q1.e f1316b = new Q1.e(Q1.g.f2907c);

    public static final P1.i a(P1.i iVar, C0127p c0127p) {
        c0127p.W(1087186730);
        if (iVar != null) {
            c0127p.q(false);
            return iVar;
        }
        Context context = (Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b);
        c0127p.W(-1245195153);
        boolean zG = c0127p.g(context) | c0127p.g(iVar);
        Object objL = c0127p.L();
        if (zG || objL == C0119l.f2024a) {
            P1.h hVar = new P1.h(context);
            hVar.f2813c = iVar;
            objL = hVar.a();
            c0127p.f0(objL);
        }
        P1.i iVar2 = (P1.i) objL;
        c0127p.q(false);
        c0127p.q(false);
        return iVar2;
    }
}
