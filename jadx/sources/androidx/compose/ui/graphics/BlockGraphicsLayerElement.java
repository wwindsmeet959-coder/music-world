package androidx.compose.ui.graphics;

import D2.c;
import E2.l;
import V.p;
import p009c0.C0512n;
import p077u0.AbstractC0807f;
import p077u0.S;
import p077u0.Z;

/* JADX INFO: loaded from: classes.dex */
final class BlockGraphicsLayerElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5841a;

    public BlockGraphicsLayerElement(c cVar) {
        this.f5841a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlockGraphicsLayerElement) && l.a(this.f5841a, ((BlockGraphicsLayerElement) obj).f5841a);
    }

    @Override // p077u0.S
    public final p f() {
        return new C0512n(this.f5841a);
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        C0512n c0512n = (C0512n) pVar;
        c0512n.f7282q = this.f5841a;
        Z z3 = AbstractC0807f.t(c0512n, 2).f11291p;
        if (z3 != null) {
            z3.q1(c0512n.f7282q, true);
        }
    }

    public final int hashCode() {
        return this.f5841a.hashCode();
    }

    public final String toString() {
        return "BlockGraphicsLayerElement(block=" + this.f5841a + ')';
    }
}
