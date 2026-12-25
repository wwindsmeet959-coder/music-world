package p057p;

import B0.i;
import C.d0;
import D2.c;
import J.C0103d;
import J.C0116j0;
import J.G;
import J.W;
import P0.b;
import P0.g;
import P0.j;
import Q2.AbstractC0180y;
import S2.e;
import S2.l;
import V.p;
import android.view.View;
import p000a.a;
import p064q2.y;
import p077u0.AbstractC0807f;
import p077u0.F;
import p077u0.InterfaceC0816o;
import p077u0.InterfaceC0817p;
import p077u0.Z;
import p077u0.b0;
import p077u0.m0;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends p implements InterfaceC0817p, InterfaceC0816o, m0, b0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public View f9856A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public b f9857B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public r0 f9858C;
    public G E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public j f9860G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public e f9861H;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public d0 f9862q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public c f9863r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f9864s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f9865t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f9866u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f9867v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f9868w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f9869x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f9870y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public s0 f9871z;
    public final C0116j0 D = C0103d.N(null, W.f1972f);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f9859F = 9205357640488583168L;

    public h0(d0 d0Var, c cVar, c cVar2, float f4, boolean z3, long j4, float f5, float f6, boolean z4, s0 s0Var) {
        this.f9862q = d0Var;
        this.f9863r = cVar;
        this.f9864s = cVar2;
        this.f9865t = f4;
        this.f9866u = z3;
        this.f9867v = j4;
        this.f9868w = f5;
        this.f9869x = f6;
        this.f9870y = z4;
        this.f9871z = s0Var;
    }

    @Override // V.p
    public final void A0() {
        M();
        this.f9861H = l.a(0, 7, null);
        AbstractC0180y.q(w0(), null, null, new g0(this, null), 3);
    }

    @Override // p077u0.m0
    public final void B(i iVar) {
        iVar.g(i0.f9875a, new f0(this, 1));
    }

    @Override // V.p
    public final void B0() {
        r0 r0Var = this.f9858C;
        if (r0Var != null) {
            ((t0) r0Var).b();
        }
        this.f9858C = null;
    }

    public final long I0() {
        if (this.E == null) {
            this.E = C0103d.F(new f0(this, 0));
        }
        G g4 = this.E;
        if (g4 != null) {
            return ((p005b0.c) g4.getValue()).f7060a;
        }
        return 9205357640488583168L;
    }

    public final void J0() {
        r0 r0Var = this.f9858C;
        if (r0Var != null) {
            ((t0) r0Var).b();
        }
        View viewX = this.f9856A;
        if (viewX == null) {
            viewX = AbstractC0807f.x(this);
        }
        View view = viewX;
        this.f9856A = view;
        b bVar = this.f9857B;
        if (bVar == null) {
            bVar = AbstractC0807f.v(this).f11143t;
        }
        b bVar2 = bVar;
        this.f9857B = bVar2;
        this.f9858C = this.f9871z.b(view, this.f9866u, this.f9867v, this.f9868w, this.f9869x, this.f9870y, bVar2, this.f9865t);
        L0();
    }

    public final void K0() {
        b bVar = this.f9857B;
        if (bVar == null) {
            bVar = AbstractC0807f.v(this).f11143t;
            this.f9857B = bVar;
        }
        long j4 = ((p005b0.c) this.f9862q.invoke(bVar)).f7060a;
        long jH = 9205357640488583168L;
        if (!a.t0(j4) || !a.t0(I0())) {
            this.f9859F = 9205357640488583168L;
            r0 r0Var = this.f9858C;
            if (r0Var != null) {
                ((t0) r0Var).b();
                return;
            }
            return;
        }
        this.f9859F = p005b0.c.h(I0(), j4);
        c cVar = this.f9863r;
        if (cVar != null) {
            long j5 = ((p005b0.c) cVar.invoke(bVar)).f7060a;
            p005b0.c cVar2 = new p005b0.c(j5);
            if (!a.t0(j5)) {
                cVar2 = null;
            }
            if (cVar2 != null) {
                jH = p005b0.c.h(I0(), cVar2.f7060a);
            }
        }
        long j6 = jH;
        if (this.f9858C == null) {
            J0();
        }
        r0 r0Var2 = this.f9858C;
        if (r0Var2 != null) {
            r0Var2.a(this.f9859F, j6, this.f9865t);
        }
        L0();
    }

    public final void L0() {
        b bVar;
        r0 r0Var = this.f9858C;
        if (r0Var == null || (bVar = this.f9857B) == null) {
            return;
        }
        t0 t0Var = (t0) r0Var;
        long jC = t0Var.c();
        j jVar = this.f9860G;
        if (jVar != null && jC == jVar.f2770a) {
            return;
        }
        c cVar = this.f9864s;
        if (cVar != null) {
            cVar.invoke(new g(bVar.D(d.R(t0Var.c()))));
        }
        this.f9860G = new j(t0Var.c());
    }

    @Override // p077u0.b0
    public final void M() {
        AbstractC0807f.s(this, new f0(this, 2));
    }

    @Override // p077u0.InterfaceC0816o
    public final void d(F f4) {
        f4.c();
        e eVar = this.f9861H;
        if (eVar != null) {
            eVar.l(y.f10150a);
        }
    }

    @Override // p077u0.InterfaceC0817p
    public final void h(Z z3) {
        this.D.setValue(z3);
    }
}
