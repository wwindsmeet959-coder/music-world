package S1;

import Q2.F;
import V2.n;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P1.c f3159a;

    static {
        X2.e eVar = F.f2914a;
        R2.d dVar = n.f5124a.f3039i;
        X2.d dVar2 = X2.d.f5281f;
        R1.b bVar = R1.b.f3030a;
        Q1.d dVar3 = Q1.d.f2901f;
        Bitmap.Config config = e.f3160a;
        P1.b bVar2 = P1.b.ENABLED;
        f3159a = new P1.c(dVar, dVar2, dVar2, dVar2, bVar, dVar3, config, true, false, null, null, null, bVar2, bVar2, bVar2);
    }

    public static final boolean a(P1.i iVar) {
        int iOrdinal = iVar.f2838g.ordinal();
        if (iOrdinal == 0) {
            return false;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw new B1.c();
            }
            if (iVar.f2830A.f2802a != null || !(iVar.f2855x instanceof Q1.c)) {
                return false;
            }
        }
        return true;
    }
}
