package p057p;

import C.c0;
import E2.w;
import V.p;
import p077u0.AbstractC0807f;
import p077u0.InterfaceC0813l;
import p077u0.b0;
import p080v.A;

/* JADX INFO: loaded from: classes.dex */
public final class N extends p implements InterfaceC0813l, b0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public A f9788q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f9789r;

    @Override // V.p
    public final void C0() {
        A a3 = this.f9788q;
        if (a3 != null) {
            a3.b();
        }
        this.f9788q = null;
    }

    @Override // p077u0.b0
    public final void M() {
        w wVar = new w();
        AbstractC0807f.s(this, new c0(wVar, this, 6));
        A a3 = (A) wVar.f881d;
        if (this.f9789r) {
            A a4 = this.f9788q;
            if (a4 != null) {
                a4.b();
            }
            if (a3 != null) {
                a3.a();
            } else {
                a3 = null;
            }
            this.f9788q = a3;
        }
    }

    @Override // V.p
    public final boolean x0() {
        return false;
    }
}
