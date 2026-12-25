package X2;

import Q2.AbstractC0174s;
import V2.o;

/* JADX INFO: loaded from: classes.dex */
public final class l extends AbstractC0174s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f5295f = new l();

    @Override // Q2.AbstractC0174s
    public final void R(p079u2.i iVar, Runnable runnable) {
        e.f5283g.f5285f.c(runnable, true, false);
    }

    @Override // Q2.AbstractC0174s
    public final void S(p079u2.i iVar, Runnable runnable) {
        e.f5283g.f5285f.c(runnable, true, true);
    }

    @Override // Q2.AbstractC0174s
    public final AbstractC0174s U(int i4, String str) {
        V2.a.c(i4);
        if (i4 >= k.f5292d) {
            return str != null ? new o(this, str) : this;
        }
        return super.U(i4, str);
    }

    @Override // Q2.AbstractC0174s
    public final String toString() {
        return "Dispatchers.IO";
    }
}
