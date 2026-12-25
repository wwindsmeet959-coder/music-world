package p077u0;

import A.A;
import B0.i;
import D2.c;
import J.C0134t;
import L.d;
import T2.I;
import V.p;
import p000a.a;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.r;
import p019f0.b;
import p069s0.C0765n;
import p069s0.H;
import p069s0.Q;
import p081v0.C0897t;

/* JADX INFO: renamed from: u0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0820t extends Z {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final I f11371O;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final n0 f11372M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public C0819s f11373N;

    static {
        I iG = AbstractC0514p.g();
        int i4 = C0518u.f7300i;
        iG.e(C0518u.f7296e);
        iG.k(1.0f);
        iG.l(1);
        f11371O = iG;
    }

    public C0820t(D d4) {
        super(d4);
        n0 n0Var = new n0();
        n0Var.f3692g = 0;
        this.f11372M = n0Var;
        n0Var.f3696k = this;
        this.f11373N = d4.f11129f != null ? new C0819s(this) : null;
    }

    @Override // p077u0.Z
    public final void Q0() {
        if (this.f11373N == null) {
            this.f11373N = new C0819s(this);
        }
    }

    @Override // p077u0.Z
    public final O T0() {
        return this.f11373N;
    }

    @Override // p077u0.Z
    public final p V0() {
        return this.f11372M;
    }

    @Override // p077u0.Z
    public final void a1(C0805d c0805d, long j4, r rVar, boolean z3, boolean z4) {
        boolean z5;
        boolean z6;
        e0 e0Var;
        r rVar2 = rVar;
        boolean z7 = false;
        boolean z8 = true;
        D d4 = this.f11290o;
        switch (c0805d.f11309d) {
            case 1:
                z5 = true;
                break;
            default:
                i iVarO = d4.o();
                z5 = !(iVarO != null && iVarO.f286f);
                break;
        }
        if (z5) {
            if (a.s0(j4) && ((e0Var = this.f11289G) == null || !this.f11294s || e0Var.l(j4))) {
                z6 = z4;
            } else {
                if (z3) {
                    float fM0 = M0(j4, U0());
                    if (!Float.isInfinite(fM0) && !Float.isNaN(fM0)) {
                        z6 = false;
                    }
                }
                z6 = z4;
            }
            z7 = true;
        } else {
            z6 = z4;
        }
        if (z7) {
            int i4 = rVar2.f11368f;
            d dVarU = d4.u();
            int i5 = dVarU.f2478f;
            if (i5 > 0) {
                Object[] objArr = dVarU.f2476d;
                int i6 = i5 - 1;
                while (true) {
                    D d5 = (D) objArr[i6];
                    if (d5.E()) {
                        switch (c0805d.f11309d) {
                            case 1:
                                d5.w(j4, rVar, z3, z6);
                                break;
                            default:
                                C0134t c0134t = d5.f11148y;
                                ((Z) c0134t.f2108d).Z0(Z.f11284L, ((Z) c0134t.f2108d).S0(j4, z8), rVar, true, z6);
                                break;
                        }
                        long jA = rVar.a();
                        if (Float.intBitsToFloat((int) (jA >> 32)) < 0.0f && ((int) (jA & 4294967295L)) != 0) {
                            if (rVar2.f11370h) {
                                rVar2.f11368f = rVar2.f11369g - z8;
                            }
                        }
                    } else {
                        objArr = objArr;
                        i4 = i4;
                        z8 = z8;
                        rVar2 = rVar2;
                    }
                    i6--;
                    if (i6 >= 0) {
                        objArr = objArr;
                        i4 = i4;
                        z8 = z8;
                        rVar2 = rVar2;
                    }
                }
            } else {
                i4 = i4;
                rVar2 = rVar2;
            }
            rVar2.f11368f = i4;
        }
    }

    @Override // p069s0.G
    public final Q c(long j4) {
        w0(j4);
        D d4 = this.f11290o;
        d dVarV = d4.v();
        int i4 = dVarV.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarV.f2476d;
            int i5 = 0;
            do {
                ((D) objArr[i5]).f11149z.f11223r.f11193n = 3;
                i5++;
            } while (i5 < i4);
        }
        k1(d4.f11141r.e(this, d4.m(), j4));
        f1();
        return this;
    }

    @Override // p069s0.G
    public final int d(int i4) {
        A aR = this.f11290o.r();
        H hY = aR.y();
        D d4 = (D) aR.f1e;
        return hY.j((Z) d4.f11148y.f2108d, d4.m(), i4);
    }

    @Override // p069s0.G
    public final int f0(int i4) {
        A aR = this.f11290o.r();
        H hY = aR.y();
        D d4 = (D) aR.f1e;
        return hY.b((Z) d4.f11148y.f2108d, d4.m(), i4);
    }

    @Override // p077u0.Z
    public final void h1(r rVar, b bVar) {
        D d4 = this.f11290o;
        f0 f0VarA = G.a(d4);
        d dVarU = d4.u();
        int i4 = dVarU.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVarU.f2476d;
            int i5 = 0;
            do {
                D d5 = (D) objArr[i5];
                if (d5.E()) {
                    d5.j(rVar, bVar);
                }
                i5++;
            } while (i5 < i4);
        }
        if (((C0897t) f0VarA).getShowLayoutBounds()) {
            O0(rVar, f11371O);
        }
    }

    @Override // p069s0.G
    public final int i0(int i4) {
        A aR = this.f11290o.r();
        H hY = aR.y();
        D d4 = (D) aR.f1e;
        return hY.f((Z) d4.f11148y.f2108d, d4.m(), i4);
    }

    @Override // p069s0.G
    public final int j0(int i4) {
        A aR = this.f11290o.r();
        H hY = aR.y();
        D d4 = (D) aR.f1e;
        return hY.a((Z) d4.f11148y.f2108d, d4.m(), i4);
    }

    @Override // p069s0.Q
    public final void q0(long j4, float f4, c cVar) {
        i1(j4, f4, cVar);
        if (this.f11234j) {
            return;
        }
        g1();
        this.f11290o.f11149z.f11223r.C0();
    }

    @Override // p077u0.N
    public final int x0(C0765n c0765n) {
        C0819s c0819s = this.f11373N;
        if (c0819s != null) {
            return c0819s.x0(c0765n);
        }
        J j4 = this.f11290o.f11149z.f11223r;
        K k4 = j4.f11187H;
        int i4 = k4.f11208c;
        E e4 = j4.f11201v;
        if (i4 == 1) {
            e4.f11153d = true;
            if (e4.f11151b) {
                k4.f11210e = true;
                k4.f11211f = true;
            }
        } else {
            e4.f11154e = true;
        }
        j4.v().f11235k = true;
        j4.H();
        j4.v().f11235k = false;
        Integer num = (Integer) e4.f11156g.get(c0765n);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }
}
