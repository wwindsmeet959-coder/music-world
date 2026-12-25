package androidx.compose.ui.focus;

import E2.l;
import V.p;
import p001a0.i;
import p001a0.m;
import p001a0.o;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class FocusPropertiesElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f5829a;

    public FocusPropertiesElement(m mVar) {
        this.f5829a = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && l.a(this.f5829a, ((FocusPropertiesElement) obj).f5829a);
    }

    @Override // p077u0.S
    public final p f() {
        o oVar = new o();
        oVar.f5585q = this.f5829a;
        return oVar;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((o) pVar).f5585q = this.f5829a;
    }

    public final int hashCode() {
        return i.f5566f.hashCode();
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.f5829a + ')';
    }
}
