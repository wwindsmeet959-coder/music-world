package androidx.compose.foundation.layout;

import V.p;
import p053o.AbstractC0649j;
import p072t.V;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class IntrinsicWidthElement extends S {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IntrinsicWidthElement ? (IntrinsicWidthElement) obj : null) != null;
    }

    @Override // p077u0.S
    public final p f() {
        V v4 = new V();
        v4.f10816q = 2;
        v4.f10817r = true;
        return v4;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        V v4 = (V) pVar;
        v4.f10816q = 2;
        v4.f10817r = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (AbstractC0649j.b(2) * 31);
    }
}
