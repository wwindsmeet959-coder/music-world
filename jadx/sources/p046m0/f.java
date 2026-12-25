package p046m0;

import D2.c;
import E2.m;
import V.p;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p implements e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f8952q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public m f8953r;

    @Override // p046m0.e
    public final boolean U(KeyEvent keyEvent) {
        c cVar = this.f8952q;
        if (cVar != null) {
            return ((Boolean) cVar.invoke(new c(keyEvent))).booleanValue();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D2.c, E2.m] */
    @Override // p046m0.e
    public final boolean k(KeyEvent keyEvent) {
        ?? r0 = this.f8953r;
        if (r0 != 0) {
            return ((Boolean) r0.invoke(new c(keyEvent))).booleanValue();
        }
        return false;
    }
}
