package androidx.compose.foundation.lazy.layout;

import E2.l;
import V.p;
import p065r.T;
import p076u.d;
import p077u0.AbstractC0807f;
import p077u0.S;
import p080v.J;

/* JADX INFO: loaded from: classes.dex */
final class LazyLayoutSemanticsModifier extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L2.c f5767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f5768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f5769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5771e;

    public LazyLayoutSemanticsModifier(L2.c cVar, d dVar, T t4, boolean z3, boolean z4) {
        this.f5767a = cVar;
        this.f5768b = dVar;
        this.f5769c = t4;
        this.f5770d = z3;
        this.f5771e = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) obj;
        return this.f5767a == lazyLayoutSemanticsModifier.f5767a && l.a(this.f5768b, lazyLayoutSemanticsModifier.f5768b) && this.f5769c == lazyLayoutSemanticsModifier.f5769c && this.f5770d == lazyLayoutSemanticsModifier.f5770d && this.f5771e == lazyLayoutSemanticsModifier.f5771e;
    }

    @Override // p077u0.S
    public final p f() {
        return new J(this.f5767a, this.f5768b, this.f5769c, this.f5770d, this.f5771e);
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        J j4 = (J) pVar;
        j4.f11552q = this.f5767a;
        j4.f11553r = this.f5768b;
        T t4 = j4.f11554s;
        T t5 = this.f5769c;
        if (t4 != t5) {
            j4.f11554s = t5;
            AbstractC0807f.p(j4);
        }
        boolean z3 = j4.f11555t;
        boolean z4 = this.f5770d;
        boolean z5 = this.f5771e;
        if (z3 == z4 && j4.f11556u == z5) {
            return;
        }
        j4.f11555t = z4;
        j4.f11556u = z5;
        j4.I0();
        AbstractC0807f.p(j4);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5771e) + p046m0.a.b((this.f5769c.hashCode() + ((this.f5768b.hashCode() + (this.f5767a.hashCode() * 31)) * 31)) * 31, 31, this.f5770d);
    }
}
