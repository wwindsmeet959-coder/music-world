package p077u0;

import D2.c;
import E2.l;
import T2.I;
import V.p;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.r;
import p019f0.b;
import p069s0.C0765n;
import p069s0.Q;
import p081v0.C0897t;

/* JADX INFO: renamed from: u0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0825y extends Z {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final I f11384O;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public InterfaceC0823w f11385M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public C0824x f11386N;

    static {
        I iG = AbstractC0514p.g();
        int i4 = C0518u.f7300i;
        iG.e(C0518u.f7297f);
        iG.k(1.0f);
        iG.l(1);
        f11384O = iG;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: u0.w */
    /* JADX WARN: Multi-variable type inference failed */
    public C0825y(D d4, InterfaceC0823w interfaceC0823w) {
        super(d4);
        this.f11385M = interfaceC0823w;
        this.f11386N = d4.f11129f != null ? new C0824x(this) : null;
        if ((((p) interfaceC0823w).f3689d.f3691f & 512) != 0) {
            throw new ClassCastException();
        }
    }

    @Override // p077u0.Z
    public final void Q0() {
        if (this.f11386N == null) {
            this.f11386N = new C0824x(this);
        }
    }

    @Override // p077u0.Z
    public final O T0() {
        return this.f11386N;
    }

    @Override // p077u0.Z
    public final p V0() {
        return ((p) this.f11385M).f3689d;
    }

    @Override // p069s0.G
    public final Q c(long j4) {
        w0(j4);
        InterfaceC0823w interfaceC0823w = this.f11385M;
        Z z3 = this.f11291p;
        l.b(z3);
        k1(interfaceC0823w.e(this, z3, j4));
        f1();
        return this;
    }

    @Override // p069s0.G
    public final int d(int i4) {
        InterfaceC0823w interfaceC0823w = this.f11385M;
        Z z3 = this.f11291p;
        l.b(z3);
        return interfaceC0823w.H(this, z3, i4);
    }

    @Override // p069s0.G
    public final int f0(int i4) {
        InterfaceC0823w interfaceC0823w = this.f11385M;
        Z z3 = this.f11291p;
        l.b(z3);
        return interfaceC0823w.u(this, z3, i4);
    }

    @Override // p077u0.Z
    public final void h1(r rVar, b bVar) {
        Z z3 = this.f11291p;
        l.b(z3);
        z3.N0(rVar, bVar);
        if (((C0897t) G.a(this.f11290o)).getShowLayoutBounds()) {
            O0(rVar, f11384O);
        }
    }

    @Override // p069s0.G
    public final int i0(int i4) {
        InterfaceC0823w interfaceC0823w = this.f11385M;
        Z z3 = this.f11291p;
        l.b(z3);
        return interfaceC0823w.k0(this, z3, i4);
    }

    @Override // p069s0.G
    public final int j0(int i4) {
        InterfaceC0823w interfaceC0823w = this.f11385M;
        Z z3 = this.f11291p;
        l.b(z3);
        return interfaceC0823w.V(this, z3, i4);
    }

    @Override // p069s0.Q
    public final void q0(long j4, float f4, c cVar) {
        i1(j4, f4, cVar);
        if (this.f11234j) {
            return;
        }
        g1();
        E0().m();
        l.b(this.f11291p);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: u0.w */
    /* JADX WARN: Multi-variable type inference failed */
    public final void s1(InterfaceC0823w interfaceC0823w) {
        if (!interfaceC0823w.equals(this.f11385M) && (((p) interfaceC0823w).f3689d.f3691f & 512) != 0) {
            throw new ClassCastException();
        }
        this.f11385M = interfaceC0823w;
    }

    @Override // p077u0.N
    public final int x0(C0765n c0765n) {
        C0824x c0824x = this.f11386N;
        if (c0824x == null) {
            return AbstractC0807f.c(this, c0765n);
        }
        Integer num = (Integer) c0824x.f11244t.get(c0765n);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }
}
