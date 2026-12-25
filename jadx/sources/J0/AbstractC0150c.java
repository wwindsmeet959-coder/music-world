package J0;

import D0.G;
import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: renamed from: J0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0150c {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, G g4, p005b0.d dVar) {
        int iC;
        D0.n nVar;
        int iC2;
        if (!dVar.e() && (iC = g4.f616b.c(dVar.f7063b)) <= (iC2 = (nVar = g4.f616b).c(dVar.f7065d))) {
            while (true) {
                builder.addVisibleLineBounds(g4.f(iC), nVar.d(iC), g4.g(iC), nVar.b(iC));
                if (iC == iC2) {
                    break;
                }
                iC++;
            }
        }
        return builder;
    }
}
