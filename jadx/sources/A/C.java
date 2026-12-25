package A;

import C.X;
import J.C0103d;
import J.C0116j0;
import J.W;
import p077u0.InterfaceC0813l;
import p077u0.InterfaceC0814m;
import p077u0.InterfaceC0817p;
import p077u0.Z;
import p090y.C0914b0;

/* JADX INFO: loaded from: classes.dex */
public final class C extends V.p implements InterfaceC0813l, InterfaceC0817p, InterfaceC0814m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0011h f6q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0914b0 f7r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public X f8s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0116j0 f9t = C0103d.N(null, W.f1975i);

    public C(C0011h c0011h, C0914b0 c0914b0, X x3) {
        this.f6q = c0011h;
        this.f7r = c0914b0;
        this.f8s = x3;
    }

    @Override // V.p
    public final void A0() {
        C0011h c0011h = this.f6q;
        if (c0011h.f85a != null) {
            throw new IllegalStateException("Expected textInputModifierNode to be null");
        }
        c0011h.f85a = this;
    }

    @Override // V.p
    public final void B0() {
        this.f6q.k(this);
    }

    @Override // p077u0.InterfaceC0817p
    public final void h(Z z3) {
        this.f9t.setValue(z3);
    }
}
