package androidx.compose.foundation.layout;

import E2.l;
import V.p;
import p072t.Z;
import p072t.a0;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class PaddingValuesElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f5754a;

    public PaddingValuesElement(Z z3) {
        this.f5754a = z3;
    }

    public final boolean equals(Object obj) {
        PaddingValuesElement paddingValuesElement = obj instanceof PaddingValuesElement ? (PaddingValuesElement) obj : null;
        if (paddingValuesElement == null) {
            return false;
        }
        return l.a(this.f5754a, paddingValuesElement.f5754a);
    }

    @Override // p077u0.S
    public final p f() {
        a0 a0Var = new a0();
        a0Var.f10836q = this.f5754a;
        return a0Var;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        ((a0) pVar).f10836q = this.f5754a;
    }

    public final int hashCode() {
        return this.f5754a.hashCode();
    }
}
