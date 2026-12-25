package p084w;

import E2.l;
import V.p;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f12182q;

    @Override // V.p
    public final void A0() {
        c cVar = this.f12182q;
        if (cVar != null) {
            cVar.f12181a.n(this);
        }
        if (cVar != null) {
            cVar.f12181a.c(this);
        }
        this.f12182q = cVar;
    }

    @Override // V.p
    public final void B0() {
        c cVar = this.f12182q;
        if (cVar != null) {
            l.c("null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", cVar);
            cVar.f12181a.n(this);
        }
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
