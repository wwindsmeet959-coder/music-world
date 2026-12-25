package androidx.compose.ui.layout;

import D2.f;
import E2.l;
import V.p;
import p069s0.C0770t;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class LayoutElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f5867a;

    public LayoutElement(f fVar) {
        this.f5867a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutElement) && l.a(this.f5867a, ((LayoutElement) obj).f5867a);
    }

    @Override // p077u0.S
    public final p f() {
        C0770t c0770t = new C0770t();
        c0770t.f10671q = this.f5867a;
        return c0770t;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((C0770t) pVar).f10671q = this.f5867a;
    }

    public final int hashCode() {
        return this.f5867a.hashCode();
    }

    public final String toString() {
        return "LayoutElement(measure=" + this.f5867a + ')';
    }
}
