package p081v0;

import B0.a;
import B0.h;
import B0.n;
import android.R;
import p016e1.b;
import p016e1.d;

/* JADX INFO: renamed from: v0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0905x {
    public static final void a(d dVar, n nVar) {
        if (K.f(nVar)) {
            Object obj = nVar.f295d.f284d.get(h.f264g);
            if (obj == null) {
                obj = null;
            }
            a aVar = (a) obj;
            if (aVar != null) {
                dVar.a(new b(null, R.id.accessibilityActionSetProgress, aVar.f244a, null));
            }
        }
    }
}
