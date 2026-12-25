package androidx.compose.foundation.lazy.layout;

import E2.l;
import V.p;
import p077u0.S;
import p080v.E;
import p080v.U;

/* JADX INFO: loaded from: classes.dex */
final class TraversablePrefetchStateModifierElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f5772a;

    public TraversablePrefetchStateModifierElement(E e4) {
        this.f5772a = e4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TraversablePrefetchStateModifierElement) && l.a(this.f5772a, ((TraversablePrefetchStateModifierElement) obj).f5772a);
    }

    @Override // p077u0.S
    public final p f() {
        U u4 = new U();
        u4.f11588q = this.f5772a;
        return u4;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((U) pVar).f11588q = this.f5772a;
    }

    public final int hashCode() {
        return this.f5772a.hashCode();
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f5772a + ')';
    }
}
