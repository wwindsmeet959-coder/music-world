package p073t0;

import p013d1.r;

/* JADX INFO: loaded from: classes.dex */
public final class a extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f10940a;

    @Override // p013d1.r
    public final boolean e(g gVar) {
        return gVar == this.f10940a.getKey();
    }

    @Override // p013d1.r
    public final Object i(g gVar) {
        if (gVar == this.f10940a.getKey()) {
            return this.f10940a.getValue();
        }
        r.r("Check failed.");
        throw null;
    }
}
