package p049n;

import B.h;
import D2.a;
import P0.j;
import P0.k;
import V.b;
import V.d;
import V.p;
import p053o.a0;
import p053o.b0;
import p053o.h0;
import p069s0.G;
import p069s0.I;
import p069s0.J;
import p069s0.Q;
import p077u0.InterfaceC0823w;
import p077u0.N;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class u extends p implements InterfaceC0823w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final t f9089A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final t f9090B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public h0 f9091q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b0 f9092r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public b0 f9093s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b0 f9094t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public v f9095u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public w f9096v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public a f9097w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public m f9098x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f9099y = k.f9061a;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public d f9100z;

    public u(h0 h0Var, b0 b0Var, b0 b0Var2, b0 b0Var3, v vVar, w wVar, a aVar, m mVar) {
        this.f9091q = h0Var;
        this.f9092r = b0Var;
        this.f9093s = b0Var2;
        this.f9094t = b0Var3;
        this.f9095u = vVar;
        this.f9096v = wVar;
        this.f9097w = aVar;
        this.f9098x = mVar;
        l.e(0, 0, 15);
        this.f9089A = new t(this, 0);
        this.f9090B = new t(this, 1);
    }

    @Override // V.p
    public final void A0() {
        this.f9099y = k.f9061a;
    }

    @Override // p077u0.InterfaceC0823w
    public final int H(N n4, G g4, int i4) {
        return g4.d(i4);
    }

    public final d I0() {
        this.f9091q.f().a(l.f9062d, l.f9063e);
        return null;
    }

    @Override // p077u0.InterfaceC0823w
    public final int V(N n4, G g4, int i4) {
        return g4.j0(i4);
    }

    @Override // p077u0.InterfaceC0823w
    public final I e(J j4, G g4, long j5) {
        long j6;
        long jA;
        a0 a0VarA = null;
        if (this.f9091q.c() == this.f9091q.f9349d.getValue()) {
            this.f9100z = null;
        } else if (this.f9100z == null) {
            d dVarI0 = I0();
            if (dVarI0 == null) {
                dVarI0 = b.f3661d;
            }
            this.f9100z = dVarI0;
        }
        boolean zW = j4.w();
        p067r2.u uVar = p067r2.u.f10571d;
        if (zW) {
            Q qC = g4.c(j5);
            long jF = p3.d.f(qC.f10624d, qC.f10625e);
            this.f9099y = jF;
            return j4.R((int) (jF >> 32), (int) (4294967295L & jF), uVar, new h(qC, 5));
        }
        if (!((Boolean) this.f9097w.a()).booleanValue()) {
            Q qC2 = g4.c(j5);
            return j4.R(qC2.f10624d, qC2.f10625e, uVar, new h(qC2, 6));
        }
        m mVar = this.f9098x;
        b0 b0Var = mVar.f9066a;
        v vVar = mVar.f9068c;
        w wVar = mVar.f9069d;
        a0 a0VarA2 = b0Var != null ? b0Var.a(new n(vVar, wVar, 0), new n(vVar, wVar, 1)) : null;
        mVar.f9067b.c();
        S.h hVar = new S.h(a0VarA2, a0VarA, a0VarA, 4);
        Q qC3 = g4.c(j5);
        long jF2 = p3.d.f(qC3.f10624d, qC3.f10625e);
        long j7 = !j.a(this.f9099y, k.f9061a) ? this.f9099y : jF2;
        b0 b0Var2 = this.f9092r;
        if (b0Var2 != null) {
            a0VarA = b0Var2.a(this.f9089A, new s(this, j7, 0));
        }
        if (a0VarA != null) {
            jF2 = ((j) a0VarA.getValue()).f2770a;
        }
        long jX = l.x(j5, jF2);
        b0 b0Var3 = this.f9093s;
        long j8 = b0Var3 != null ? ((P0.h) b0Var3.a(g.f9049h, new s(this, j7, 1)).getValue()).f2764a : 0L;
        b0 b0Var4 = this.f9094t;
        if (b0Var4 != null) {
            j6 = ((P0.h) b0Var4.a(this.f9090B, new s(this, j7, 2)).getValue()).f2764a;
        } else {
            j6 = 0;
        }
        d dVar = this.f9100z;
        if (dVar != null) {
            jA = dVar.a(j7, jX, k.f2771d);
        } else {
            jA = 0;
        }
        return j4.R((int) (jX >> 32), (int) (4294967295L & jX), uVar, new r(qC3, hVar, 0, P0.h.c(jA, j6), j8));
    }

    @Override // p077u0.InterfaceC0823w
    public final int k0(N n4, G g4, int i4) {
        return g4.i0(i4);
    }

    @Override // p077u0.InterfaceC0823w
    public final int u(N n4, G g4, int i4) {
        return g4.f0(i4);
    }
}
