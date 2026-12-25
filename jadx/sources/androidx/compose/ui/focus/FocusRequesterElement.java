package androidx.compose.ui.focus;

import E2.l;
import p001a0.p;
import p001a0.r;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class FocusRequesterElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f5830a;

    public FocusRequesterElement(p pVar) {
        this.f5830a = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && l.a(this.f5830a, ((FocusRequesterElement) obj).f5830a);
    }

    @Override // p077u0.S
    public final V.p f() {
        r rVar = new r();
        rVar.f5589q = this.f5830a;
        return rVar;
    }

    @Override // p077u0.S
    public final void g(V.p pVar) {
        r rVar = (r) pVar;
        rVar.f5589q.f5588a.n(rVar);
        p pVar2 = this.f5830a;
        rVar.f5589q = pVar2;
        pVar2.f5588a.c(rVar);
    }

    public final int hashCode() {
        return this.f5830a.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f5830a + ')';
    }
}
