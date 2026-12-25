package p077u0;

import E2.l;
import I0.C0091h;
import P0.k;
import V.p;
import p009c0.AbstractC0514p;
import p009c0.C0505g;
import p009c0.C0507i;
import p009c0.C0510l;
import p009c0.I;
import p009c0.N;
import p009c0.r;
import p015e0.b;
import p015e0.c;
import p015e0.d;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final class F implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f11158d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC0816o f11159e;

    @Override // P0.b
    public final long A(float f4) {
        return this.f11158d.A(f4);
    }

    @Override // P0.b
    public final long D(long j4) {
        return this.f11158d.D(j4);
    }

    @Override // P0.b
    public final float E(float f4) {
        return this.f11158d.a() * f4;
    }

    @Override // p015e0.d
    public final void G(C0507i c0507i, long j4, float f4, c cVar, C0510l c0510l, int i4) {
        this.f11158d.G(c0507i, j4, f4, cVar, c0510l, i4);
    }

    @Override // p015e0.d
    public final C0091h I() {
        return this.f11158d.f7680e;
    }

    @Override // P0.b
    public final float L(long j4) {
        return this.f11158d.L(j4);
    }

    @Override // p015e0.d
    public final void O(long j4, long j5, long j6, long j7, c cVar, float f4, C0510l c0510l, int i4) {
        this.f11158d.O(j4, j5, j6, j7, cVar, f4, c0510l, i4);
    }

    @Override // p015e0.d
    public final void P(long j4, long j5, long j6, float f4, c cVar, C0510l c0510l, int i4) {
        this.f11158d.P(j4, j5, j6, f4, cVar, c0510l, i4);
    }

    @Override // P0.b
    public final int S(float f4) {
        return this.f11158d.S(f4);
    }

    @Override // p015e0.d
    public final long W() {
        return this.f11158d.W();
    }

    @Override // P0.b
    public final long Z(long j4) {
        return this.f11158d.Z(j4);
    }

    @Override // P0.b
    public final float a() {
        return this.f11158d.a();
    }

    @Override // p015e0.d
    public final long b() {
        return this.f11158d.b();
    }

    public final void c() {
        b bVar = this.f11158d;
        r rVarJ = bVar.f7680e.j();
        InterfaceC0814m interfaceC0814m = this.f11159e;
        l.b(interfaceC0814m);
        p pVar = (p) interfaceC0814m;
        p pVarF = pVar.f3689d.f3694i;
        if (pVarF != null && (pVarF.f3692g & 4) != 0) {
            while (true) {
                if (pVarF != null) {
                    int i4 = pVarF.f3691f;
                    if ((i4 & 2) == 0) {
                        if ((i4 & 4) != 0) {
                            break;
                        } else {
                            pVarF = pVarF.f3694i;
                        }
                    }
                }
                pVarF = null;
                break;
            }
        } else {
            pVarF = null;
            break;
        }
        if (pVarF == null) {
            Z zT = AbstractC0807f.t(interfaceC0814m, 4);
            if (zT.V0() == pVar.f3689d) {
                zT = zT.f11291p;
                l.b(zT);
            }
            zT.h1(rVarJ, (p019f0.b) bVar.f7680e.f1745f);
            return;
        }
        L.d dVar = null;
        while (pVarF != null) {
            if (pVarF instanceof InterfaceC0816o) {
                InterfaceC0816o interfaceC0816o = (InterfaceC0816o) pVarF;
                p019f0.b bVar2 = (p019f0.b) bVar.f7680e.f1745f;
                Z zT2 = AbstractC0807f.t(interfaceC0816o, 4);
                long jR = p3.d.R(zT2.f10626f);
                D d4 = zT2.f11290o;
                d4.getClass();
                ((C0897t) G.a(d4)).getSharedDrawScope().d(rVarJ, jR, zT2, interfaceC0816o, bVar2);
            } else if ((pVarF.f3691f & 4) != 0 && (pVarF instanceof AbstractC0815n)) {
                int i5 = 0;
                for (p pVar2 = ((AbstractC0815n) pVarF).f11357r; pVar2 != null; pVar2 = pVar2.f3694i) {
                    if ((pVar2.f3691f & 4) != 0) {
                        i5++;
                        if (i5 == 1) {
                            pVarF = pVar2;
                        } else {
                            if (dVar == null) {
                                dVar = new L.d(new p[16]);
                            }
                            if (pVarF != null) {
                                dVar.c(pVarF);
                                pVarF = null;
                            }
                            dVar.c(pVar2);
                        }
                    }
                }
                if (i5 == 1) {
                }
            }
            pVarF = AbstractC0807f.f(dVar);
        }
    }

    @Override // P0.b
    public final float c0(long j4) {
        return this.f11158d.c0(j4);
    }

    public final void d(r rVar, long j4, Z z3, InterfaceC0816o interfaceC0816o, p019f0.b bVar) {
        InterfaceC0816o interfaceC0816o2 = this.f11159e;
        this.f11159e = interfaceC0816o;
        k kVar = z3.f11290o.f11144u;
        b bVar2 = this.f11158d;
        P0.b bVarL = bVar2.f7680e.l();
        C0091h c0091h = bVar2.f7680e;
        k kVarN = c0091h.n();
        r rVarJ = c0091h.j();
        long jO = c0091h.o();
        p019f0.b bVar3 = (p019f0.b) c0091h.f1745f;
        c0091h.w(z3);
        c0091h.y(kVar);
        c0091h.v(rVar);
        c0091h.z(j4);
        c0091h.f1745f = bVar;
        rVar.n();
        try {
            interfaceC0816o.d(this);
            rVar.l();
            c0091h.w(bVarL);
            c0091h.y(kVarN);
            c0091h.v(rVarJ);
            c0091h.z(jO);
            c0091h.f1745f = bVar3;
            this.f11159e = interfaceC0816o2;
        } catch (Throwable th) {
            rVar.l();
            c0091h.w(bVarL);
            c0091h.y(kVarN);
            c0091h.v(rVarJ);
            c0091h.z(jO);
            c0091h.f1745f = bVar3;
            throw th;
        }
    }

    @Override // p015e0.d
    public final void e0(AbstractC0514p abstractC0514p, long j4, long j5, float f4, c cVar, C0510l c0510l, int i4) {
        this.f11158d.e0(abstractC0514p, j4, j5, f4, cVar, c0510l, i4);
    }

    @Override // p015e0.d
    public final void f(C0505g c0505g, long j4, long j5, long j6, long j7, float f4, c cVar, C0510l c0510l, int i4, int i5) {
        this.f11158d.f(c0505g, j4, j5, j6, j7, f4, cVar, c0510l, i4, i5);
    }

    @Override // p015e0.d
    public final void g(long j4, long j5, long j6, float f4, c cVar, C0510l c0510l, int i4) {
        this.f11158d.g(j4, j5, j6, f4, cVar, c0510l, i4);
    }

    @Override // p015e0.d
    public final k getLayoutDirection() {
        return this.f11158d.f7679d.f7676b;
    }

    @Override // p015e0.d
    public final void h0(long j4, float f4, long j5, float f5, c cVar, C0510l c0510l, int i4) {
        this.f11158d.h0(j4, f4, j5, f5, cVar, c0510l, i4);
    }

    @Override // P0.b
    public final long l0(float f4) {
        return this.f11158d.l0(f4);
    }

    @Override // p015e0.d
    public final void o0(long j4, long j5, long j6, float f4, c cVar, C0510l c0510l, int i4) {
        this.f11158d.o0(j4, j5, j6, f4, cVar, c0510l, i4);
    }

    @Override // P0.b
    public final float p() {
        return this.f11158d.p();
    }

    @Override // p015e0.d
    public final void r(long j4, long j5, long j6, float f4, int i4, float f5, C0510l c0510l, int i5) {
        this.f11158d.r(j4, j5, j6, f4, i4, f5, c0510l, i5);
    }

    @Override // P0.b
    public final float r0(int i4) {
        return this.f11158d.r0(i4);
    }

    @Override // P0.b
    public final float s0(float f4) {
        return f4 / this.f11158d.a();
    }

    @Override // p015e0.d
    public final void t(AbstractC0514p abstractC0514p, long j4, long j5, long j6, float f4, c cVar, C0510l c0510l, int i4) {
        this.f11158d.t(abstractC0514p, j4, j5, j6, f4, cVar, c0510l, i4);
    }

    @Override // p015e0.d
    public final void v0(N n4, float f4, long j4, float f5, c cVar, C0510l c0510l, int i4) {
        this.f11158d.v0(n4, f4, j4, f5, cVar, c0510l, i4);
    }

    @Override // p015e0.d
    public final void y(I i4, AbstractC0514p abstractC0514p, float f4, c cVar, C0510l c0510l, int i5) {
        this.f11158d.y(i4, abstractC0514p, f4, cVar, c0510l, i5);
    }
}
