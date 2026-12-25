package androidx.compose.ui.draw;

import D2.c;
import E2.l;
import V.p;
import Z.g;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class DrawWithContentElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5815a;

    public DrawWithContentElement(c cVar) {
        this.f5815a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithContentElement) && l.a(this.f5815a, ((DrawWithContentElement) obj).f5815a);
    }

    @Override // p077u0.S
    public final p f() {
        g gVar = new g();
        gVar.f5359q = this.f5815a;
        return gVar;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((g) pVar).f5359q = this.f5815a;
    }

    public final int hashCode() {
        return this.f5815a.hashCode();
    }

    public final String toString() {
        return "DrawWithContentElement(onDraw=" + this.f5815a + ')';
    }
}
