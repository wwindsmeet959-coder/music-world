package androidx.compose.foundation;

import E2.l;
import V.p;
import p057p.C0;
import p057p.E0;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollingLayoutElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0 f5717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5719c;

    public ScrollingLayoutElement(C0 c4, boolean z3, boolean z4) {
        this.f5717a = c4;
        this.f5718b = z3;
        this.f5719c = z4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return l.a(this.f5717a, scrollingLayoutElement.f5717a) && this.f5718b == scrollingLayoutElement.f5718b && this.f5719c == scrollingLayoutElement.f5719c;
    }

    @Override // p077u0.S
    public final p f() {
        E0 e4 = new E0();
        e4.f9760q = this.f5717a;
        e4.f9761r = this.f5718b;
        e4.f9762s = this.f5719c;
        return e4;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        E0 e4 = (E0) pVar;
        e4.f9760q = this.f5717a;
        e4.f9761r = this.f5718b;
        e4.f9762s = this.f5719c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5719c) + p046m0.a.b(this.f5717a.hashCode() * 31, 31, this.f5718b);
    }
}
