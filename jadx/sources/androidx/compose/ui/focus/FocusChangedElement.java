package androidx.compose.ui.focus;

import D2.c;
import E2.l;
import V.p;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class FocusChangedElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5827a;

    public FocusChangedElement(c cVar) {
        this.f5827a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusChangedElement) && l.a(this.f5827a, ((FocusChangedElement) obj).f5827a);
    }

    @Override // p077u0.S
    public final p f() {
        p001a0.a aVar = new p001a0.a();
        aVar.f5552q = this.f5827a;
        return aVar;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((p001a0.a) pVar).f5552q = this.f5827a;
    }

    public final int hashCode() {
        return this.f5827a.hashCode();
    }

    public final String toString() {
        return "FocusChangedElement(onFocusChanged=" + this.f5827a + ')';
    }
}
