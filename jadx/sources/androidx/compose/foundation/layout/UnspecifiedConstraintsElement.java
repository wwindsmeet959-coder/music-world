package androidx.compose.foundation.layout;

import P0.e;
import V.p;
import p072t.j0;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class UnspecifiedConstraintsElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5761b;

    public UnspecifiedConstraintsElement(float f4, float f5) {
        this.f5760a = f4;
        this.f5761b = f5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return e.a(this.f5760a, unspecifiedConstraintsElement.f5760a) && e.a(this.f5761b, unspecifiedConstraintsElement.f5761b);
    }

    @Override // p077u0.S
    public final p f() {
        j0 j0Var = new j0();
        j0Var.f10869q = this.f5760a;
        j0Var.f10870r = this.f5761b;
        return j0Var;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        j0 j0Var = (j0) pVar;
        j0Var.f10869q = this.f5760a;
        j0Var.f10870r = this.f5761b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5761b) + (Float.hashCode(this.f5760a) * 31);
    }
}
