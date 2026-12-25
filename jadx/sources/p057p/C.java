package p057p;

import Q2.AbstractC0180y;
import V.p;
import p009c0.C0518u;
import p015e0.b;
import p015e0.d;
import p068s.i;
import p077u0.F;
import p077u0.InterfaceC0816o;

/* JADX INFO: loaded from: classes.dex */
public final class C extends p implements InterfaceC0816o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final i f9738q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f9739r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9740s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f9741t;

    public C(i iVar) {
        this.f9738q = iVar;
    }

    @Override // V.p
    public final void A0() {
        AbstractC0180y.q(w0(), null, null, new B(this, null), 3);
    }

    @Override // p077u0.InterfaceC0816o
    public final void d(F f4) {
        f4.c();
        boolean z3 = this.f9739r;
        b bVar = f4.f11158d;
        if (z3) {
            d.N(f4, C0518u.c(0.3f, C0518u.f7293b), 0L, bVar.b(), 122);
        } else if (this.f9740s || this.f9741t) {
            d.N(f4, C0518u.c(0.1f, C0518u.f7293b), 0L, bVar.b(), 122);
        }
    }
}
