package androidx.compose.ui.draw;

import D2.c;
import E2.l;
import V.p;
import Z.e;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class DrawBehindElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5813a;

    public DrawBehindElement(c cVar) {
        this.f5813a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawBehindElement) && l.a(this.f5813a, ((DrawBehindElement) obj).f5813a);
    }

    @Override // p077u0.S
    public final p f() {
        e eVar = new e();
        eVar.f5358q = this.f5813a;
        return eVar;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((e) pVar).f5358q = this.f5813a;
    }

    public final int hashCode() {
        return this.f5813a.hashCode();
    }

    public final String toString() {
        return "DrawBehindElement(onDraw=" + this.f5813a + ')';
    }
}
