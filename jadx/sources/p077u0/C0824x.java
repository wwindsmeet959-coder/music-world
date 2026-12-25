package p077u0;

import E2.l;
import P0.a;
import p069s0.C0765n;
import p069s0.Q;

/* JADX INFO: renamed from: u0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0824x extends O {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ C0825y f11383u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0824x(C0825y c0825y) {
        super(c0825y);
        this.f11383u = c0825y;
    }

    @Override // p069s0.G
    public final Q c(long j4) {
        w0(j4);
        new a(j4);
        C0825y c0825y = this.f11383u;
        c0825y.getClass();
        InterfaceC0823w interfaceC0823w = c0825y.f11385M;
        Z z3 = c0825y.f11291p;
        l.b(z3);
        O oT0 = z3.T0();
        l.b(oT0);
        O.J0(this, interfaceC0823w.e(this, oT0, j4));
        return this;
    }

    @Override // p069s0.G
    public final int d(int i4) {
        C0825y c0825y = this.f11383u;
        InterfaceC0823w interfaceC0823w = c0825y.f11385M;
        Z z3 = c0825y.f11291p;
        l.b(z3);
        O oT0 = z3.T0();
        l.b(oT0);
        return interfaceC0823w.H(this, oT0, i4);
    }

    @Override // p069s0.G
    public final int f0(int i4) {
        C0825y c0825y = this.f11383u;
        InterfaceC0823w interfaceC0823w = c0825y.f11385M;
        Z z3 = c0825y.f11291p;
        l.b(z3);
        O oT0 = z3.T0();
        l.b(oT0);
        return interfaceC0823w.u(this, oT0, i4);
    }

    @Override // p069s0.G
    public final int i0(int i4) {
        C0825y c0825y = this.f11383u;
        InterfaceC0823w interfaceC0823w = c0825y.f11385M;
        Z z3 = c0825y.f11291p;
        l.b(z3);
        O oT0 = z3.T0();
        l.b(oT0);
        return interfaceC0823w.k0(this, oT0, i4);
    }

    @Override // p069s0.G
    public final int j0(int i4) {
        C0825y c0825y = this.f11383u;
        InterfaceC0823w interfaceC0823w = c0825y.f11385M;
        Z z3 = c0825y.f11291p;
        l.b(z3);
        O oT0 = z3.T0();
        l.b(oT0);
        return interfaceC0823w.V(this, oT0, i4);
    }

    @Override // p077u0.N
    public final int x0(C0765n c0765n) {
        int iC = AbstractC0807f.c(this, c0765n);
        this.f11244t.put(c0765n, Integer.valueOf(iC));
        return iC;
    }
}
