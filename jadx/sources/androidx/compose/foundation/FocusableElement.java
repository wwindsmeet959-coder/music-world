package androidx.compose.foundation;

import E2.l;
import V.p;
import p057p.M;
import p068s.i;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class FocusableElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f5698a;

    public FocusableElement(i iVar) {
        this.f5698a = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FocusableElement) {
            return l.a(this.f5698a, ((FocusableElement) obj).f5698a);
        }
        return false;
    }

    @Override // p077u0.S
    public final p f() {
        return new M(this.f5698a);
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((M) pVar).L0(this.f5698a);
    }

    public final int hashCode() {
        i iVar = this.f5698a;
        if (iVar != null) {
            return iVar.hashCode();
        }
        return 0;
    }
}
