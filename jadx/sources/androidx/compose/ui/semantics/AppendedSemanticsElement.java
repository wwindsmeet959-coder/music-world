package androidx.compose.ui.semantics;

import D2.c;
import E2.l;
import V.o;
import V.p;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
public final class AppendedSemanticsElement extends S implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f5879b;

    public AppendedSemanticsElement(c cVar, boolean z3) {
        this.f5878a = z3;
        this.f5879b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppendedSemanticsElement)) {
            return false;
        }
        AppendedSemanticsElement appendedSemanticsElement = (AppendedSemanticsElement) obj;
        return this.f5878a == appendedSemanticsElement.f5878a && l.a(this.f5879b, appendedSemanticsElement.f5879b);
    }

    @Override // p077u0.S
    public final p f() {
        B0.c cVar = new B0.c();
        cVar.f248q = this.f5878a;
        cVar.f249r = this.f5879b;
        return cVar;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        B0.c cVar = (B0.c) pVar;
        cVar.f248q = this.f5878a;
        cVar.f249r = this.f5879b;
    }

    public final int hashCode() {
        return this.f5879b.hashCode() + (Boolean.hashCode(this.f5878a) * 31);
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.f5878a + ", properties=" + this.f5879b + ')';
    }
}
