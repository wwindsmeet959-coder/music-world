package A0;

import B0.o;
import D2.c;
import J.C0103d;
import J.C0116j0;
import J.W;
import Q2.AbstractC0180y;
import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import java.util.Comparator;
import java.util.function.Consumer;
import p009c0.AbstractC0514p;
import p013d1.L;
import p077u0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0116j0 f148a = C0103d.N(Boolean.FALSE, W.f1975i);

    public final void a(View view, o oVar, p079u2.i iVar, Consumer<ScrollCaptureTarget> consumer) {
        L.d dVar = new L.d(new n[16]);
        android.support.v4.media.session.b.d0(oVar.a(), 0, new l(1, 8, L.d.class, dVar, "add", "add(Ljava/lang/Object;)Z"));
        final D2.c[] cVarArr = {f.f128g, f.f129h};
        dVar.q(new Comparator() { // from class: t2.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                for (c cVar : cVarArr) {
                    int iH = L.h((Comparable) cVar.invoke(obj), (Comparable) cVar.invoke(obj2));
                    if (iH != 0) {
                        return iH;
                    }
                }
                return 0;
            }
        });
        n nVar = (n) (dVar.l() ? null : dVar.f2476d[dVar.f2478f - 1]);
        if (nVar == null) {
            return;
        }
        V2.c cVarA = AbstractC0180y.a(iVar);
        B0.n nVar2 = nVar.f149a;
        P0.i iVar2 = nVar.f151c;
        h hVar = new h(nVar2, iVar2, cVarA, this);
        Z z3 = nVar.f152d;
        p005b0.d dVarU = p069s0.W.g(z3).u(z3, true);
        long jD = android.support.v4.media.session.b.d(iVar2.f2766a, iVar2.f2767b);
        ScrollCaptureTarget scrollCaptureTargetF = a.f(view, AbstractC0514p.B(p046m0.d.d0(dVarU)), new Point((int) (jD >> 32), (int) (jD & 4294967295L)), hVar);
        scrollCaptureTargetF.setScrollBounds(AbstractC0514p.B(iVar2));
        consumer.accept(scrollCaptureTargetF);
    }
}
