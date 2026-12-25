package androidx.compose.foundation.text.handwriting;

import E2.l;
import V.p;
import p077u0.S;
import p094z.c;

/* JADX INFO: loaded from: classes.dex */
final class StylusHandwritingElementWithNegativePadding extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D2.a f5787a;

    public StylusHandwritingElementWithNegativePadding(D2.a aVar) {
        this.f5787a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StylusHandwritingElementWithNegativePadding) && l.a(this.f5787a, ((StylusHandwritingElementWithNegativePadding) obj).f5787a);
    }

    @Override // p077u0.S
    public final p f() {
        return new c(this.f5787a);
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((c) pVar).f12712s = this.f5787a;
    }

    public final int hashCode() {
        return this.f5787a.hashCode();
    }

    public final String toString() {
        return "StylusHandwritingElementWithNegativePadding(onHandwritingSlopExceeded=" + this.f5787a + ')';
    }
}
