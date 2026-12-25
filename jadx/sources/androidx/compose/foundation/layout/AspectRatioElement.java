package androidx.compose.foundation.layout;

import V.p;
import p072t.C0786j;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class AspectRatioElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5742a;

    public AspectRatioElement(boolean z3) {
        this.f5742a = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof AspectRatioElement ? (AspectRatioElement) obj : null) == null) {
            return false;
        }
        return this.f5742a == ((AspectRatioElement) obj).f5742a;
    }

    @Override // p077u0.S
    public final p f() {
        C0786j c0786j = new C0786j();
        c0786j.f10867q = 1.0f;
        c0786j.f10868r = this.f5742a;
        return c0786j;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        C0786j c0786j = (C0786j) pVar;
        c0786j.f10867q = 1.0f;
        c0786j.f10868r = this.f5742a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5742a) + (Float.hashCode(1.0f) * 31);
    }
}
