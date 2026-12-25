package Z;

import A.G;
import E2.m;

/* JADX INFO: loaded from: classes.dex */
public final class d implements P0.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f5356d = h.f5360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public G f5357e;

    @Override // P0.b
    public final float a() {
        return this.f5356d.a().a();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: D2.c */
    /* JADX WARN: Multi-variable type inference failed */
    public final G c(D2.c cVar) {
        G g4 = new G(19, false);
        g4.f30e = (m) cVar;
        this.f5357e = g4;
        return g4;
    }

    @Override // P0.b
    public final float p() {
        return this.f5356d.a().p();
    }
}
