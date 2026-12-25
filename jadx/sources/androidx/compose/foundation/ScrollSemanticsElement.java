package androidx.compose.foundation;

import E2.l;
import V.p;
import p057p.C0;
import p057p.z0;
import p065r.C0724m;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class ScrollSemanticsElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0 f5712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0724m f5714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5716e;

    public ScrollSemanticsElement(C0 c4, boolean z3, C0724m c0724m, boolean z4, boolean z5) {
        this.f5712a = c4;
        this.f5713b = z3;
        this.f5714c = c0724m;
        this.f5715d = z4;
        this.f5716e = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollSemanticsElement)) {
            return false;
        }
        ScrollSemanticsElement scrollSemanticsElement = (ScrollSemanticsElement) obj;
        return l.a(this.f5712a, scrollSemanticsElement.f5712a) && this.f5713b == scrollSemanticsElement.f5713b && l.a(this.f5714c, scrollSemanticsElement.f5714c) && this.f5715d == scrollSemanticsElement.f5715d && this.f5716e == scrollSemanticsElement.f5716e;
    }

    @Override // p077u0.S
    public final p f() {
        z0 z0Var = new z0();
        z0Var.f9987q = this.f5712a;
        z0Var.f9988r = this.f5713b;
        z0Var.f9989s = this.f5716e;
        return z0Var;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        z0 z0Var = (z0) pVar;
        z0Var.f9987q = this.f5712a;
        z0Var.f9988r = this.f5713b;
        z0Var.f9989s = this.f5716e;
    }

    public final int hashCode() {
        int iB = p046m0.a.b(this.f5712a.hashCode() * 31, 31, this.f5713b);
        C0724m c0724m = this.f5714c;
        return Boolean.hashCode(this.f5716e) + p046m0.a.b((iB + (c0724m == null ? 0 : c0724m.hashCode())) * 31, 31, this.f5715d);
    }

    public final String toString() {
        return "ScrollSemanticsElement(state=" + this.f5712a + ", reverseScrolling=" + this.f5713b + ", flingBehavior=" + this.f5714c + ", isScrollable=" + this.f5715d + ", isVertical=" + this.f5716e + ')';
    }
}
