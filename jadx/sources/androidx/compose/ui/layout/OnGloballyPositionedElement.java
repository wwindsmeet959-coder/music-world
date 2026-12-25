package androidx.compose.ui.layout;

import D2.c;
import V.p;
import p069s0.M;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class OnGloballyPositionedElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f5868a;

    public OnGloballyPositionedElement(c cVar) {
        this.f5868a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnGloballyPositionedElement) {
            return this.f5868a == ((OnGloballyPositionedElement) obj).f5868a;
        }
        return false;
    }

    @Override // p077u0.S
    public final p f() {
        M m4 = new M();
        m4.f10619q = this.f5868a;
        return m4;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((M) pVar).f10619q = this.f5868a;
    }

    public final int hashCode() {
        return this.f5868a.hashCode();
    }
}
