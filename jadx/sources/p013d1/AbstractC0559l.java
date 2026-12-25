package p013d1;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: d1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0559l {
    public static N a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        N nB = N.b(null, rootWindowInsets);
        K k4 = nB.f7516a;
        k4.q(nB);
        k4.d(view.getRootView());
        return nB;
    }
}
