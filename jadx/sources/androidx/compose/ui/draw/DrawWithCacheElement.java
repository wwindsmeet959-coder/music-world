package androidx.compose.ui.draw;

import D2.c;
import E2.l;
import V.p;
import Z.d;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class DrawWithCacheElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5814a;

    public DrawWithCacheElement(c cVar) {
        this.f5814a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithCacheElement) && l.a(this.f5814a, ((DrawWithCacheElement) obj).f5814a);
    }

    @Override // p077u0.S
    public final p f() {
        return new Z.c(new d(), this.f5814a);
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        Z.c cVar = (Z.c) pVar;
        cVar.f5355s = this.f5814a;
        cVar.I0();
    }

    public final int hashCode() {
        return this.f5814a.hashCode();
    }

    public final String toString() {
        return "DrawWithCacheElement(onBuildDrawCache=" + this.f5814a + ')';
    }
}
