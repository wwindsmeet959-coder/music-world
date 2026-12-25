package androidx.compose.ui.layout;

import D2.c;
import V.p;
import p069s0.N;
import p077u0.S;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
final class OnSizeChangedModifier extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5869a;

    public OnSizeChangedModifier(c cVar) {
        this.f5869a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnSizeChangedModifier) {
            return this.f5869a == ((OnSizeChangedModifier) obj).f5869a;
        }
        return false;
    }

    @Override // p077u0.S
    public final p f() {
        N n4 = new N();
        n4.f10620q = this.f5869a;
        n4.f10621r = d.f(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return n4;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        N n4 = (N) pVar;
        n4.f10620q = this.f5869a;
        n4.f10621r = d.f(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final int hashCode() {
        return this.f5869a.hashCode();
    }
}
