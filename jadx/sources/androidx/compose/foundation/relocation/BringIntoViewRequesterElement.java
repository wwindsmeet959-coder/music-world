package androidx.compose.foundation.relocation;

import E2.l;
import V.p;
import p077u0.S;
import p084w.c;
import p084w.d;

/* JADX INFO: loaded from: classes.dex */
final class BringIntoViewRequesterElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5786a;

    public BringIntoViewRequesterElement(c cVar) {
        this.f5786a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BringIntoViewRequesterElement) {
                if (l.a(this.f5786a, ((BringIntoViewRequesterElement) obj).f5786a)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p077u0.S
    public final p f() {
        d dVar = new d();
        dVar.f12182q = this.f5786a;
        return dVar;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        d dVar = (d) pVar;
        c cVar = dVar.f12182q;
        if (cVar != null) {
            cVar.f12181a.n(dVar);
        }
        c cVar2 = this.f5786a;
        if (cVar2 != null) {
            cVar2.f12181a.c(dVar);
        }
        dVar.f12182q = cVar2;
    }

    public final int hashCode() {
        return this.f5786a.hashCode();
    }
}
