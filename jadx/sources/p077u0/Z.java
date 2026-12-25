package p077u0;

import D0.C0042a;
import D2.c;
import E2.l;
import J.C0134t;
import P0.h;
import P0.k;
import T.i;
import T.u;
import V.p;
import android.os.Build;
import android.view.View;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;
import p000a.a;
import p005b0.b;
import p005b0.f;
import p009c0.A;
import p009c0.AbstractC0514p;
import p009c0.D;
import p009c0.M;
import p009c0.U;
import p057p.K;
import p067r2.m;
import p069s0.F;
import p069s0.G;
import p069s0.I;
import p069s0.W;
import p069s0.r;
import p081v0.C0;
import p081v0.C0883l0;
import p081v0.C0889o0;
import p081v0.C0897t;
import p081v0.P0;
import p081v0.Q0;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class Z extends N implements G, r, g0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final M f11280H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final C0821u f11281I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final float[] f11282J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final C0805d f11283K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final C0805d f11284L;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f11285A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public b f11286B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C0821u f11287C;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f11288F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public e0 f11289G;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final D f11290o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Z f11291p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Z f11292q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f11293r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f11294s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c f11295t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public P0.b f11296u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public k f11297v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public I f11299x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public LinkedHashMap f11300y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f11298w = 0.8f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f11301z = 0;
    public final C0042a D = new C0042a(11, this);
    public final K E = new K(7, this);

    static {
        M m4 = new M();
        m4.f7212e = 1.0f;
        m4.f7213f = 1.0f;
        m4.f7214g = 1.0f;
        long j4 = A.f7193a;
        m4.f7218k = j4;
        m4.f7219l = j4;
        m4.f7223p = 8.0f;
        m4.f7224q = U.f7257b;
        m4.f7225r = AbstractC0514p.f7286a;
        m4.f7227t = 0;
        m4.f7228u = 9205357640488583168L;
        m4.f7229v = E1.b.b();
        m4.f7230w = k.f2771d;
        f11280H = m4;
        f11281I = new C0821u();
        f11282J = D.a();
        f11283K = new C0805d(1);
        f11284L = new C0805d(2);
    }

    public Z(D d4) {
        this.f11290o = d4;
        this.f11296u = d4.f11143t;
        this.f11297v = d4.f11144u;
    }

    public static Z m1(r rVar) {
        Z z3;
        F f4 = rVar instanceof F ? (F) rVar : null;
        if (f4 != null && (z3 = f4.f10615d.f11239o) != null) {
            return z3;
        }
        l.c("null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator", rVar);
        return (Z) rVar;
    }

    @Override // p077u0.N
    public final N A0() {
        return this.f11291p;
    }

    @Override // p077u0.N
    public final r B0() {
        return this;
    }

    @Override // p077u0.N
    public final boolean C0() {
        return this.f11299x != null;
    }

    @Override // p077u0.N
    public final D D0() {
        return this.f11290o;
    }

    @Override // p077u0.N
    public final I E0() {
        I i4 = this.f11299x;
        if (i4 != null) {
            return i4;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // p077u0.g0
    public final boolean F() {
        return (this.f11289G == null || this.f11293r || !this.f11290o.D()) ? false : true;
    }

    @Override // p077u0.N
    public final N F0() {
        return this.f11292q;
    }

    @Override // p077u0.N
    public final long G0() {
        return this.f11301z;
    }

    @Override // p077u0.N
    public final void I0() {
        q0(this.f11301z, this.f11285A, this.f11295t);
    }

    public final void J0(Z z3, b bVar, boolean z4) {
        if (z3 == this) {
            return;
        }
        Z z5 = this.f11292q;
        if (z5 != null) {
            z5.J0(z3, bVar, z4);
        }
        long j4 = this.f11301z;
        float f4 = (int) (j4 >> 32);
        bVar.f7056a -= f4;
        bVar.f7058c -= f4;
        float f5 = (int) (j4 & 4294967295L);
        bVar.f7057b -= f5;
        bVar.f7059d -= f5;
        e0 e0Var = this.f11289G;
        if (e0Var != null) {
            e0Var.k(bVar, true);
            if (this.f11294s && z4) {
                long j5 = this.f10626f;
                bVar.a(0.0f, 0.0f, (int) (j5 >> 32), (int) (j5 & 4294967295L));
            }
        }
    }

    public final long K0(Z z3, long j4) {
        if (z3 == this) {
            return j4;
        }
        Z z4 = this.f11292q;
        return (z4 == null || l.a(z3, z4)) ? S0(j4, true) : S0(z4.K0(z3, j4), true);
    }

    public final long L0(long j4) {
        return d.m(Math.max(0.0f, (f.e(j4) - n0()) / 2.0f), Math.max(0.0f, (f.b(j4) - m0()) / 2.0f));
    }

    @Override // p069s0.r
    public final long M(long j4) {
        if (V0().f3701p) {
            return d1(W.g(this), ((C0897t) G.a(this.f11290o)).F(j4));
        }
        p013d1.r.r("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    public final float M0(long j4, long j5) {
        if (n0() >= f.e(j5) && m0() >= f.b(j5)) {
            return Float.POSITIVE_INFINITY;
        }
        long jL0 = L0(j5);
        float fE = f.e(jL0);
        float fB = f.b(jL0);
        float fD = p005b0.c.d(j4);
        float fMax = Math.max(0.0f, fD < 0.0f ? -fD : fD - n0());
        float fE2 = p005b0.c.e(j4);
        long jP = a.P(fMax, Math.max(0.0f, fE2 < 0.0f ? -fE2 : fE2 - m0()));
        if ((fE <= 0.0f && fB <= 0.0f) || p005b0.c.d(jP) > fE || p005b0.c.e(jP) > fB) {
            return Float.POSITIVE_INFINITY;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jP >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jP & 4294967295L));
        return (fIntBitsToFloat2 * fIntBitsToFloat2) + (fIntBitsToFloat * fIntBitsToFloat);
    }

    public final void N0(p009c0.r rVar, p019f0.b bVar) {
        e0 e0Var = this.f11289G;
        if (e0Var != null) {
            e0Var.e(rVar, bVar);
            return;
        }
        long j4 = this.f11301z;
        float f4 = (int) (j4 >> 32);
        float f5 = (int) (j4 & 4294967295L);
        rVar.j(f4, f5);
        P0(rVar, bVar);
        rVar.j(-f4, -f5);
    }

    public final void O0(p009c0.r rVar, T2.I i4) {
        long j4 = this.f10626f;
        rVar.getClass();
        rVar.k(0.5f, 0.5f, ((int) (j4 >> 32)) - 0.5f, ((int) (j4 & 4294967295L)) - 0.5f, i4);
    }

    public final void P0(p009c0.r rVar, p019f0.b bVar) {
        p pVarW0 = W0(4);
        if (pVarW0 == null) {
            h1(rVar, bVar);
            return;
        }
        D d4 = this.f11290o;
        d4.getClass();
        F sharedDrawScope = ((C0897t) G.a(d4)).getSharedDrawScope();
        long jR = d.R(this.f10626f);
        sharedDrawScope.getClass();
        L.d dVar = null;
        while (pVarW0 != null) {
            if (pVarW0 instanceof InterfaceC0816o) {
                sharedDrawScope.d(rVar, jR, this, (InterfaceC0816o) pVarW0, bVar);
            } else if ((pVarW0.f3691f & 4) != 0 && (pVarW0 instanceof AbstractC0815n)) {
                int i4 = 0;
                for (p pVar = ((AbstractC0815n) pVarW0).f11357r; pVar != null; pVar = pVar.f3694i) {
                    if ((pVar.f3691f & 4) != 0) {
                        i4++;
                        if (i4 == 1) {
                            pVarW0 = pVar;
                        } else {
                            if (dVar == null) {
                                dVar = new L.d(new p[16]);
                            }
                            if (pVarW0 != null) {
                                dVar.c(pVarW0);
                                pVarW0 = null;
                            }
                            dVar.c(pVar);
                        }
                    }
                }
                if (i4 == 1) {
                }
            }
            pVarW0 = AbstractC0807f.f(dVar);
        }
    }

    public abstract void Q0();

    public final Z R0(Z z3) {
        D dS = z3.f11290o;
        D d4 = this.f11290o;
        if (dS == d4) {
            p pVarV0 = z3.V0();
            p pVar = V0().f3689d;
            if (!pVar.f3701p) {
                p013d1.r.r("visitLocalAncestors called on an unattached node");
                throw null;
            }
            for (p pVar2 = pVar.f3693h; pVar2 != null; pVar2 = pVar2.f3693h) {
                if ((pVar2.f3691f & 2) != 0 && pVar2 == pVarV0) {
                    return z3;
                }
            }
            return this;
        }
        while (dS.f11136m > d4.f11136m) {
            dS = dS.s();
            l.b(dS);
        }
        D dS2 = d4;
        while (dS2.f11136m > dS.f11136m) {
            dS2 = dS2.s();
            l.b(dS2);
        }
        while (dS != dS2) {
            dS = dS.s();
            dS2 = dS2.s();
            if (dS == null || dS2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (dS2 == d4) {
            return this;
        }
        return dS == z3.f11290o ? z3 : (C0820t) dS.f11148y.f2107c;
    }

    public final long S0(long j4, boolean z3) {
        if (z3 || !this.f11233i) {
            long j5 = this.f11301z;
            j4 = a.P(p005b0.c.d(j4) - ((int) (j5 >> 32)), p005b0.c.e(j4) - ((int) (j5 & 4294967295L)));
        }
        e0 e0Var = this.f11289G;
        return e0Var != null ? e0Var.b(j4, true) : j4;
    }

    public abstract O T0();

    @Override // p069s0.r
    public final boolean U() {
        return V0().f3701p;
    }

    public final long U0() {
        return this.f11296u.Z(this.f11290o.f11145v.g());
    }

    /* JADX DEBUG: Class process forced to load method for inline: c0.D.i(float[], float, float):void */
    @Override // p069s0.r
    public final void V(float[] fArr) {
        f0 f0VarA = G.a(this.f11290o);
        p1(m1(W.g(this)), fArr);
        C0897t c0897t = (C0897t) f0VarA;
        c0897t.C();
        D.g(fArr, c0897t.f12026O);
        float fD = p005b0.c.d(c0897t.f12030S);
        float fE = p005b0.c.e(c0897t.f12030S);
        float[] fArr2 = c0897t.f12025N;
        D.d(fArr2);
        D.h(fArr2, fD, fE, 0.0f);
        p081v0.K.s(fArr, fArr2);
    }

    public abstract p V0();

    public final p W0(int i4) {
        boolean zH = a0.h(i4);
        p pVarV0 = V0();
        if (!zH && (pVarV0 = pVarV0.f3693h) == null) {
            return null;
        }
        for (p pVarX0 = X0(zH); pVarX0 != null && (pVarX0.f3692g & i4) != 0; pVarX0 = pVarX0.f3694i) {
            if ((pVarX0.f3691f & i4) != 0) {
                return pVarX0;
            }
            if (pVarX0 == pVarV0) {
                return null;
            }
        }
        return null;
    }

    public final p X0(boolean z3) {
        p pVarV0;
        C0134t c0134t = this.f11290o.f11148y;
        if (((Z) c0134t.f2108d) == this) {
            return (p) c0134t.f2110f;
        }
        if (z3) {
            Z z4 = this.f11292q;
            if (z4 != null && (pVarV0 = z4.V0()) != null) {
                return pVarV0.f3694i;
            }
        } else {
            Z z5 = this.f11292q;
            if (z5 != null) {
                return z5.V0();
            }
        }
        return null;
    }

    @Override // p069s0.r
    public final long Y() {
        return this.f10626f;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x008b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:58:0x009a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:60:0x0056 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:62:0x0056 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:65:0x0094 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [V.p] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [V.p] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void Y0(p pVar, C0805d c0805d, long j4, r rVar, boolean z3, boolean z4) {
        if (pVar == null) {
            a1(c0805d, j4, rVar, z3, z4);
            return;
        }
        rVar.g(pVar, -1.0f, z4, new X(this, pVar, c0805d, j4, rVar, z3, z4));
        Z z5 = pVar.f3696k;
        if (z5 != null) {
            p pVarX0 = z5.X0(a0.h(16));
            if (pVarX0 != null && pVarX0.f3701p) {
                p pVar2 = pVarX0.f3689d;
                if (!pVar2.f3701p) {
                    p013d1.r.r("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((pVar2.f3692g & 16) != 0) {
                    while (pVar2 != null) {
                        if ((pVar2.f3691f & 16) != 0) {
                            ?? F3 = pVar2;
                            ?? dVar = 0;
                            while (F3 != 0) {
                                if (F3 instanceof k0) {
                                    if (((k0) F3).X()) {
                                        return;
                                    }
                                } else if ((F3.f3691f & 16) != 0 && (F3 instanceof AbstractC0815n)) {
                                    p pVar3 = ((AbstractC0815n) F3).f11357r;
                                    int i4 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar3 != null) {
                                        if ((pVar3.f3691f & 16) != 0) {
                                            i4++;
                                            dVar = dVar;
                                            if (i4 == 1) {
                                                F3 = pVar3;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new L.d(new p[16]);
                                                }
                                                if (F3 != 0) {
                                                    dVar.c(F3);
                                                    F3 = 0;
                                                }
                                                dVar.c(pVar3);
                                            }
                                        }
                                        pVar3 = pVar3.f3694i;
                                        F3 = F3;
                                        dVar = dVar;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                F3 = AbstractC0807f.f(dVar);
                            }
                        }
                        pVar2 = pVar2.f3694i;
                    }
                }
            }
            rVar.f11370h = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f5, code lost:
    
        if (p077u0.AbstractC0807f.h(r21.a(), p077u0.AbstractC0807f.a(r15, r23)) > 0) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Z0(p077u0.C0805d r18, long r19, p077u0.r r21, boolean r22, boolean r23) {
        /*
            r17 = this;
            r11 = r17
            r4 = r19
            r12 = r21
            r13 = r23
            int r0 = r18.a()
            V.p r14 = r11.W0(r0)
            boolean r0 = p000a.a.s0(r19)
            if (r0 != 0) goto L17
            goto L27
        L17:
            u0.e0 r0 = r11.f11289G
            if (r0 == 0) goto L85
            boolean r1 = r11.f11294s
            if (r1 == 0) goto L85
            boolean r0 = r0.l(r4)
            if (r0 == 0) goto L27
            goto L85
        L27:
            if (r22 == 0) goto L125
            long r0 = r17.U0()
            float r13 = r11.M0(r4, r0)
            boolean r0 = java.lang.Float.isInfinite(r13)
            if (r0 != 0) goto L125
            boolean r0 = java.lang.Float.isNaN(r13)
            if (r0 != 0) goto L125
            int r0 = r12.f11368f
            int r1 = p067r2.m.t(r21)
            if (r0 != r1) goto L46
            goto L55
        L46:
            r0 = 0
            long r0 = p077u0.AbstractC0807f.a(r13, r0)
            long r2 = r21.a()
            int r0 = p077u0.AbstractC0807f.h(r2, r0)
            if (r0 <= 0) goto L125
        L55:
            r15 = 0
            if (r14 != 0) goto L68
            r0 = r17
            r1 = r18
            r2 = r19
            r4 = r21
            r5 = r22
            r6 = r15
            r0.a1(r1, r2, r4, r5, r6)
            goto L125
        L68:
            u0.Y r10 = new u0.Y
            r16 = 0
            r0 = r10
            r1 = r17
            r2 = r14
            r3 = r18
            r4 = r19
            r6 = r21
            r7 = r22
            r8 = r15
            r9 = r13
            r11 = r10
            r10 = r16
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10)
            r12.g(r14, r13, r15, r11)
            goto L125
        L85:
            if (r14 != 0) goto L8c
            r17.a1(r18, r19, r21, r22, r23)
            goto L125
        L8c:
            float r0 = p005b0.c.d(r19)
            float r1 = p005b0.c.e(r19)
            r2 = 0
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 < 0) goto Lc1
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto Lc1
            int r2 = r17.n0()
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto Lc1
            int r0 = r17.m0()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto Lc1
            r0 = r17
            r1 = r14
            r2 = r18
            r3 = r19
            r5 = r21
            r6 = r22
            r7 = r23
            r0.Y0(r1, r2, r3, r5, r6, r7)
            goto L125
        Lc1:
            if (r22 != 0) goto Lc9
            r0 = 2139095040(0x7f800000, float:Infinity)
            r11 = r17
        Lc7:
            r15 = r0
            goto Ld4
        Lc9:
            long r0 = r17.U0()
            r11 = r17
            float r0 = r11.M0(r4, r0)
            goto Lc7
        Ld4:
            boolean r0 = java.lang.Float.isInfinite(r15)
            if (r0 != 0) goto L114
            boolean r0 = java.lang.Float.isNaN(r15)
            if (r0 != 0) goto L114
            int r0 = r12.f11368f
            int r1 = p067r2.m.t(r21)
            if (r0 != r1) goto Le9
            goto Lf7
        Le9:
            long r0 = p077u0.AbstractC0807f.a(r15, r13)
            long r2 = r21.a()
            int r0 = p077u0.AbstractC0807f.h(r2, r0)
            if (r0 <= 0) goto L114
        Lf7:
            u0.Y r10 = new u0.Y
            r16 = 0
            r0 = r10
            r1 = r17
            r2 = r14
            r3 = r18
            r4 = r19
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r15
            r11 = r10
            r10 = r16
            r0.<init>(r1, r2, r3, r4, r6, r7, r8, r9, r10)
            r12.g(r14, r15, r13, r11)
            goto L125
        L114:
            r0 = r17
            r1 = r14
            r2 = r18
            r3 = r19
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r15
            r0.l1(r1, r2, r3, r5, r6, r7, r8)
        L125:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p077u0.Z.Z0(u0.d, long, u0.r, boolean, boolean):void");
    }

    @Override // P0.b
    public final float a() {
        return this.f11290o.f11143t.a();
    }

    @Override // p069s0.r
    public final long a0(long j4) {
        if (!V0().f3701p) {
            p013d1.r.r("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        e1();
        for (Z z3 = this; z3 != null; z3 = z3.f11292q) {
            j4 = z3.n1(j4, true);
        }
        return j4;
    }

    public void a1(C0805d c0805d, long j4, r rVar, boolean z3, boolean z4) {
        Z z5 = this.f11291p;
        if (z5 != null) {
            z5.Z0(c0805d, z5.S0(j4, true), rVar, z3, z4);
        }
    }

    public final void b1() {
        e0 e0Var = this.f11289G;
        if (e0Var != null) {
            e0Var.invalidate();
            return;
        }
        Z z3 = this.f11292q;
        if (z3 != null) {
            z3.b1();
        }
    }

    public final boolean c1() {
        if (this.f11289G != null && this.f11298w <= 0.0f) {
            return true;
        }
        Z z3 = this.f11292q;
        if (z3 != null) {
            return z3.c1();
        }
        return false;
    }

    public final long d1(r rVar, long j4) {
        if (rVar instanceof F) {
            ((F) rVar).f10615d.f11239o.e1();
            return ((F) rVar).b(this, j4 ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        Z zM1 = m1(rVar);
        zM1.e1();
        Z zR0 = R0(zM1);
        while (zM1 != zR0) {
            j4 = zM1.n1(j4, true);
            zM1 = zM1.f11292q;
            l.b(zM1);
        }
        return K0(zR0, j4);
    }

    @Override // p069s0.r
    public final long e(long j4) {
        if (!V0().f3701p) {
            p013d1.r.r("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        r rVarG = W.g(this);
        C0897t c0897t = (C0897t) G.a(this.f11290o);
        c0897t.C();
        return d1(rVarG, p005b0.c.g(D.b(j4, c0897t.f12027P), rVarG.a0(0L)));
    }

    public final void e1() {
        K k4 = this.f11290o.f11149z;
        int i4 = k4.f11206a.f11149z.f11208c;
        if (i4 == 3 || i4 == 4) {
            if (k4.f11223r.f11204y) {
                k4.e(true);
            } else {
                k4.d(true);
            }
        }
        if (i4 == 4) {
            I i5 = k4.f11224s;
            if (i5 == null || !i5.f11177v) {
                k4.f(true);
            } else {
                k4.g(true);
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x0084 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:68:0x0093 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:69:0x004e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:71:0x004e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:74:0x008d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [V.p] */
    /* JADX WARN: Type inference failed for: r7v7, types: [V.p] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void f1() {
        p pVarV0;
        p pVarX0 = X0(a0.h(128));
        if (pVarX0 == null || (pVarX0.f3689d.f3692g & 128) == 0) {
            return;
        }
        i iVarC = u.c();
        c cVarF = iVarC != null ? iVarC.f() : null;
        i iVarD = u.d(iVarC);
        try {
            boolean zH = a0.h(128);
            if (!zH) {
                pVarV0 = V0().f3693h;
                if (pVarV0 == null) {
                }
            }
            pVarV0 = V0();
            for (p pVarX1 = X0(zH); pVarX1 != null && (pVarX1.f3692g & 128) != 0; pVarX1 = pVarX1.f3694i) {
                if ((pVarX1.f3691f & 128) != 0) {
                    ?? dVar = 0;
                    ?? F3 = pVarX1;
                    while (F3 != 0) {
                        if (F3 instanceof InterfaceC0822v) {
                            ((InterfaceC0822v) F3).v(this.f10626f);
                        } else if ((F3.f3691f & 128) != 0 && (F3 instanceof AbstractC0815n)) {
                            p pVar = ((AbstractC0815n) F3).f11357r;
                            int i4 = 0;
                            F3 = F3;
                            dVar = dVar;
                            while (pVar != null) {
                                if ((pVar.f3691f & 128) != 0) {
                                    i4++;
                                    dVar = dVar;
                                    if (i4 == 1) {
                                        F3 = pVar;
                                    } else {
                                        if (dVar == 0) {
                                            dVar = new L.d(new p[16]);
                                        }
                                        if (F3 != 0) {
                                            dVar.c(F3);
                                            F3 = 0;
                                        }
                                        dVar.c(pVar);
                                    }
                                }
                                pVar = pVar.f3694i;
                                F3 = F3;
                                dVar = dVar;
                            }
                            if (i4 == 1) {
                            }
                        }
                        F3 = AbstractC0807f.f(dVar);
                    }
                }
                if (pVarX1 != pVarV0) {
                }
            }
        } finally {
            u.f(iVarC, iVarD, cVarF);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x005a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:49:0x0069 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:51:0x0026 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:53:0x0026 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:0x0063 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [V.p] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [V.p] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void g1() {
        boolean zH = a0.h(128);
        p pVarV0 = V0();
        if (!zH && (pVarV0 = pVarV0.f3693h) == null) {
            return;
        }
        for (p pVarX0 = X0(zH); pVarX0 != null && (pVarX0.f3692g & 128) != 0; pVarX0 = pVarX0.f3694i) {
            if ((pVarX0.f3691f & 128) != 0) {
                ?? F3 = pVarX0;
                ?? dVar = 0;
                while (F3 != 0) {
                    if (F3 instanceof InterfaceC0822v) {
                        ((InterfaceC0822v) F3).K(this);
                    } else if ((F3.f3691f & 128) != 0 && (F3 instanceof AbstractC0815n)) {
                        p pVar = ((AbstractC0815n) F3).f11357r;
                        int i4 = 0;
                        F3 = F3;
                        dVar = dVar;
                        while (pVar != null) {
                            if ((pVar.f3691f & 128) != 0) {
                                i4++;
                                dVar = dVar;
                                if (i4 == 1) {
                                    F3 = pVar;
                                } else {
                                    if (dVar == 0) {
                                        dVar = new L.d(new p[16]);
                                    }
                                    if (F3 != 0) {
                                        dVar.c(F3);
                                        F3 = 0;
                                    }
                                    dVar.c(pVar);
                                }
                            }
                            pVar = pVar.f3694i;
                            F3 = F3;
                            dVar = dVar;
                        }
                        if (i4 == 1) {
                        }
                    }
                    F3 = AbstractC0807f.f(dVar);
                }
            }
            if (pVarX0 == pVarV0) {
                return;
            }
        }
    }

    @Override // p069s0.InterfaceC0766o
    public final k getLayoutDirection() {
        return this.f11290o.f11144u;
    }

    @Override // p069s0.r
    public final long h(r rVar, long j4) {
        return d1(rVar, j4);
    }

    public abstract void h1(p009c0.r rVar, p019f0.b bVar);

    @Override // p069s0.r
    public final long i(long j4) {
        long jA0 = a0(j4);
        C0897t c0897t = (C0897t) G.a(this.f11290o);
        c0897t.C();
        return D.b(jA0, c0897t.f12026O);
    }

    public final void i1(long j4, float f4, c cVar) {
        q1(cVar, false);
        if (!h.a(this.f11301z, j4)) {
            this.f11301z = j4;
            D d4 = this.f11290o;
            d4.f11149z.f11223r.A0();
            e0 e0Var = this.f11289G;
            if (e0Var != null) {
                e0Var.h(j4);
            } else {
                Z z3 = this.f11292q;
                if (z3 != null) {
                    z3.b1();
                }
            }
            N.H0(this);
            C0897t c0897t = d4.f11135l;
            if (c0897t != null) {
                c0897t.y(d4);
            }
        }
        this.f11285A = f4;
        if (this.f11235k) {
            return;
        }
        y0(new j0(E0(), this));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x0055 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:41:0x0064 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x0020 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:46:0x0020 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:49:0x005e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [V.p] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [V.p] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // p069s0.Q, p069s0.G
    public final Object j() {
        D d4 = this.f11290o;
        if (!d4.f11148y.f(64)) {
            return null;
        }
        V0();
        Object objM0 = null;
        for (p pVar = (n0) d4.f11148y.f2109e; pVar != null; pVar = pVar.f3693h) {
            if ((pVar.f3691f & 64) != 0) {
                ?? F3 = pVar;
                ?? dVar = 0;
                while (F3 != 0) {
                    if (F3 instanceof i0) {
                        objM0 = ((i0) F3).m0(objM0);
                    } else if ((F3.f3691f & 64) != 0 && (F3 instanceof AbstractC0815n)) {
                        p pVar2 = ((AbstractC0815n) F3).f11357r;
                        int i4 = 0;
                        F3 = F3;
                        dVar = dVar;
                        while (pVar2 != null) {
                            if ((pVar2.f3691f & 64) != 0) {
                                i4++;
                                dVar = dVar;
                                if (i4 == 1) {
                                    F3 = pVar2;
                                } else {
                                    if (dVar == 0) {
                                        dVar = new L.d(new p[16]);
                                    }
                                    if (F3 != 0) {
                                        dVar.c(F3);
                                        F3 = 0;
                                    }
                                    dVar.c(pVar2);
                                }
                            }
                            pVar2 = pVar2.f3694i;
                            F3 = F3;
                            dVar = dVar;
                        }
                        if (i4 == 1) {
                        }
                    }
                    F3 = AbstractC0807f.f(dVar);
                }
            }
        }
        return objM0;
    }

    public final void j1(b bVar, boolean z3, boolean z4) {
        e0 e0Var = this.f11289G;
        if (e0Var != null) {
            if (this.f11294s) {
                if (z4) {
                    long jU0 = U0();
                    float fE = f.e(jU0) / 2.0f;
                    float fB = f.b(jU0) / 2.0f;
                    long j4 = this.f10626f;
                    bVar.a(-fE, -fB, ((int) (j4 >> 32)) + fE, ((int) (j4 & 4294967295L)) + fB);
                } else if (z3) {
                    long j5 = this.f10626f;
                    bVar.a(0.0f, 0.0f, (int) (j5 >> 32), (int) (j5 & 4294967295L));
                }
                if (bVar.b()) {
                    return;
                }
            }
            e0Var.k(bVar, false);
        }
        long j6 = this.f11301z;
        float f4 = (int) (j6 >> 32);
        bVar.f7056a += f4;
        bVar.f7058c += f4;
        float f5 = (int) (j6 & 4294967295L);
        bVar.f7057b += f5;
        bVar.f7059d += f5;
    }

    @Override // p069s0.r
    public final r k() {
        if (V0().f3701p) {
            e1();
            return ((Z) this.f11290o.f11148y.f2108d).f11292q;
        }
        p013d1.r.r("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    @Override // p069s0.r
    public final void k0(r rVar, float[] fArr) {
        Z zM1 = m1(rVar);
        zM1.e1();
        Z zR0 = R0(zM1);
        D.d(fArr);
        zM1.p1(zR0, fArr);
        o1(zR0, fArr);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:52:0x00a7 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:82:0x00b6 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:85:0x0073 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:87:0x0073 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:90:0x00b0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [V.p] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [V.p] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final void k1(I i4) {
        Z z3;
        I i5 = this.f11299x;
        if (i4 != i5) {
            this.f11299x = i4;
            D d4 = this.f11290o;
            if (i5 == null || i4.k() != i5.k() || i4.d() != i5.d()) {
                int iK = i4.k();
                int iD = i4.d();
                e0 e0Var = this.f11289G;
                if (e0Var != null) {
                    e0Var.c(d.f(iK, iD));
                } else if (d4.E() && (z3 = this.f11292q) != null) {
                    z3.b1();
                }
                t0(d.f(iK, iD));
                if (this.f11295t != null) {
                    r1(false);
                }
                boolean zH = a0.h(4);
                p pVarV0 = V0();
                if (zH || (pVarV0 = pVarV0.f3693h) != null) {
                    for (p pVarX0 = X0(zH); pVarX0 != null && (pVarX0.f3692g & 4) != 0; pVarX0 = pVarX0.f3694i) {
                        if ((pVarX0.f3691f & 4) != 0) {
                            ?? F3 = pVarX0;
                            ?? dVar = 0;
                            while (F3 != 0) {
                                if (F3 instanceof InterfaceC0816o) {
                                    ((InterfaceC0816o) F3).n0();
                                } else if ((F3.f3691f & 4) != 0 && (F3 instanceof AbstractC0815n)) {
                                    p pVar = ((AbstractC0815n) F3).f11357r;
                                    int i6 = 0;
                                    F3 = F3;
                                    dVar = dVar;
                                    while (pVar != null) {
                                        if ((pVar.f3691f & 4) != 0) {
                                            i6++;
                                            dVar = dVar;
                                            if (i6 == 1) {
                                                F3 = pVar;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new L.d(new p[16]);
                                                }
                                                if (F3 != 0) {
                                                    dVar.c(F3);
                                                    F3 = 0;
                                                }
                                                dVar.c(pVar);
                                            }
                                        }
                                        pVar = pVar.f3694i;
                                        F3 = F3;
                                        dVar = dVar;
                                    }
                                    if (i6 == 1) {
                                    }
                                }
                                F3 = AbstractC0807f.f(dVar);
                            }
                        }
                        if (pVarX0 == pVarV0) {
                            break;
                        }
                    }
                }
                C0897t c0897t = d4.f11135l;
                if (c0897t != null) {
                    c0897t.y(d4);
                }
            }
            LinkedHashMap linkedHashMap = this.f11300y;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && i4.l().isEmpty()) || l.a(i4.l(), this.f11300y)) {
                return;
            }
            d4.f11149z.f11223r.f11201v.f();
            LinkedHashMap linkedHashMap2 = this.f11300y;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.f11300y = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(i4.l());
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x005f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:0x006e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:57:0x0027 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:59:0x0027 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:62:0x0068 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [V.p] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [V.p] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void l1(p pVar, C0805d c0805d, long j4, r rVar, boolean z3, boolean z4, float f4) {
        boolean z5;
        if (pVar == null) {
            a1(c0805d, j4, rVar, z3, z4);
            return;
        }
        switch (c0805d.f11309d) {
            case 1:
                ?? dVar = 0;
                ?? F3 = pVar;
                while (true) {
                    int i4 = 0;
                    if (F3 == 0) {
                        z5 = false;
                    } else {
                        if (F3 instanceof k0) {
                            if (((k0) F3).q0()) {
                                z5 = true;
                            }
                            break;
                        } else if ((F3.f3691f & 16) != 0 && (F3 instanceof AbstractC0815n)) {
                            p pVar2 = ((AbstractC0815n) F3).f11357r;
                            F3 = F3;
                            dVar = dVar;
                            while (pVar2 != null) {
                                if ((pVar2.f3691f & 16) != 0) {
                                    i4++;
                                    dVar = dVar;
                                    if (i4 == 1) {
                                        F3 = pVar2;
                                    } else {
                                        if (dVar == 0) {
                                            dVar = new L.d(new p[16]);
                                        }
                                        if (F3 != 0) {
                                            dVar.c(F3);
                                            F3 = 0;
                                        }
                                        dVar.c(pVar2);
                                    }
                                }
                                pVar2 = pVar2.f3694i;
                                F3 = F3;
                                dVar = dVar;
                            }
                            if (i4 == 1) {
                            }
                        }
                        F3 = AbstractC0807f.f(dVar);
                    }
                    break;
                }
                break;
            default:
                z5 = false;
                break;
        }
        if (!z5) {
            l1(AbstractC0807f.e(pVar, c0805d.a()), c0805d, j4, rVar, z3, z4, f4);
            return;
        }
        Y y3 = new Y(this, pVar, c0805d, j4, rVar, z3, z4, f4, 1);
        if (rVar.f11368f == m.t(rVar)) {
            rVar.g(pVar, f4, z4, y3);
            if (rVar.f11368f + 1 == m.t(rVar)) {
                rVar.h();
                return;
            }
            return;
        }
        long jA = rVar.a();
        int i5 = rVar.f11368f;
        rVar.f11368f = m.t(rVar);
        rVar.g(pVar, f4, z4, y3);
        if (rVar.f11368f + 1 < m.t(rVar) && AbstractC0807f.h(jA, rVar.a()) > 0) {
            int i6 = rVar.f11368f + 1;
            int i7 = i5 + 1;
            Object[] objArr = rVar.f11366d;
            p067r2.k.y(i7, i6, rVar.f11369g, objArr, objArr);
            long[] jArr = rVar.f11367e;
            System.arraycopy(jArr, i6, jArr, i7, rVar.f11369g - i6);
            rVar.f11368f = ((rVar.f11369g + i5) - rVar.f11368f) - 1;
        }
        rVar.h();
        rVar.f11368f = i5;
    }

    public final long n1(long j4, boolean z3) {
        e0 e0Var = this.f11289G;
        if (e0Var != null) {
            j4 = e0Var.b(j4, false);
        }
        if (!z3 && this.f11233i) {
            return j4;
        }
        long j5 = this.f11301z;
        return a.P(p005b0.c.d(j4) + ((int) (j5 >> 32)), p005b0.c.e(j4) + ((int) (j5 & 4294967295L)));
    }

    public final void o1(Z z3, float[] fArr) {
        if (l.a(z3, this)) {
            return;
        }
        Z z4 = this.f11292q;
        l.b(z4);
        z4.o1(z3, fArr);
        if (!h.a(this.f11301z, 0L)) {
            float[] fArr2 = f11282J;
            D.d(fArr2);
            long j4 = this.f11301z;
            D.h(fArr2, -((int) (j4 >> 32)), -((int) (j4 & 4294967295L)), 0.0f);
            D.g(fArr, fArr2);
        }
        e0 e0Var = this.f11289G;
        if (e0Var != null) {
            e0Var.f(fArr);
        }
    }

    @Override // P0.b
    public final float p() {
        return this.f11290o.f11143t.p();
    }

    public final void p1(Z z3, float[] fArr) {
        Z z4 = this;
        while (!z4.equals(z3)) {
            e0 e0Var = z4.f11289G;
            if (e0Var != null) {
                e0Var.d(fArr);
            }
            long j4 = z4.f11301z;
            if (!h.a(j4, 0L)) {
                float[] fArr2 = f11282J;
                D.d(fArr2);
                D.h(fArr2, (int) (j4 >> 32), (int) (j4 & 4294967295L), 0.0f);
                D.g(fArr, fArr2);
            }
            z4 = z4.f11292q;
            l.b(z4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    public final void q1(c cVar, boolean z3) {
        C0897t c0897t;
        Reference referencePoll;
        L.d dVar;
        Object obj;
        C0883l0 q4;
        D d4 = this.f11290o;
        boolean z4 = (!z3 && this.f11295t == cVar && l.a(this.f11296u, d4.f11143t) && this.f11297v == d4.f11144u) ? false : true;
        this.f11296u = d4.f11143t;
        this.f11297v = d4.f11144u;
        boolean zD = d4.D();
        K k4 = this.E;
        if (!zD || cVar == null) {
            this.f11295t = null;
            e0 e0Var = this.f11289G;
            if (e0Var != null) {
                e0Var.g();
                d4.f11122C = true;
                k4.a();
                if (V0().f3701p && (c0897t = d4.f11135l) != null) {
                    c0897t.y(d4);
                }
            }
            this.f11289G = null;
            this.f11288F = false;
            return;
        }
        this.f11295t = cVar;
        if (this.f11289G != null) {
            if (z4) {
                r1(true);
                return;
            }
            return;
        }
        C0897t c0897t2 = (C0897t) G.a(d4);
        C0042a c0042a = this.D;
        do {
            A.A a3 = c0897t2.r0;
            referencePoll = ((ReferenceQueue) a3.f2f).poll();
            dVar = (L.d) a3.f1e;
            if (referencePoll != null) {
                dVar.n(referencePoll);
            }
        } while (referencePoll != null);
        do {
            if (!dVar.m()) {
                obj = null;
                break;
            }
            obj = ((Reference) dVar.o(dVar.f2478f - 1)).get();
        } while (obj == null);
        e0 p4 = (e0) obj;
        if (p4 != null) {
            p4.j(c0042a, k4);
        } else if (c0897t2.isHardwareAccelerated() && Build.VERSION.SDK_INT != 28) {
            p4 = new C0889o0(c0897t2.getGraphicsContext().b(), c0897t2.getGraphicsContext(), c0897t2, c0042a, k4);
        } else if (c0897t2.isHardwareAccelerated() && c0897t2.f12031T) {
            try {
                p4 = new C0(c0897t2, c0042a, k4);
            } catch (Throwable unused) {
                c0897t2.f12031T = false;
                if (c0897t2.f12018G == null) {
                    if (!P0.f11799v) {
                        p081v0.K.w(new View(c0897t2.getContext()));
                    }
                    if (P0.f11800w) {
                        q4 = new C0883l0(c0897t2.getContext());
                    } else {
                        q4 = new Q0(c0897t2.getContext());
                    }
                    c0897t2.f12018G = q4;
                    c0897t2.addView(q4, -1);
                }
                C0883l0 c0883l0 = c0897t2.f12018G;
                l.b(c0883l0);
                p4 = new P0(c0897t2, c0883l0, c0042a, k4);
            }
        } else {
            if (c0897t2.f12018G == null) {
                if (!P0.f11799v) {
                    p081v0.K.w(new View(c0897t2.getContext()));
                }
                if (P0.f11800w) {
                    q4 = new C0883l0(c0897t2.getContext());
                } else {
                    q4 = new Q0(c0897t2.getContext());
                }
                c0897t2.f12018G = q4;
                c0897t2.addView(q4, -1);
            }
            C0883l0 c0883l1 = c0897t2.f12018G;
            l.b(c0883l1);
            p4 = new P0(c0897t2, c0883l1, c0042a, k4);
        }
        p4.c(this.f10626f);
        p4.h(this.f11301z);
        this.f11289G = p4;
        r1(true);
        d4.f11122C = true;
        k4.a();
    }

    public final void r1(boolean z3) {
        C0897t c0897t;
        e0 e0Var = this.f11289G;
        if (e0Var == null) {
            if (this.f11295t == null) {
                return;
            }
            p013d1.r.r("null layer with a non-null layerBlock");
            throw null;
        }
        c cVar = this.f11295t;
        if (cVar == null) {
            p013d1.r.s("updateLayerParameters requires a non-null layerBlock");
            throw null;
        }
        M m4 = f11280H;
        m4.j(1.0f);
        m4.k(1.0f);
        m4.c(1.0f);
        m4.B(0.0f);
        m4.F(0.0f);
        m4.l(0.0f);
        long j4 = A.f7193a;
        m4.d(j4);
        m4.v(j4);
        if (m4.f7220m != 0.0f) {
            m4.f7211d |= 256;
            m4.f7220m = 0.0f;
        }
        if (m4.f7221n != 0.0f) {
            m4.f7211d |= 512;
            m4.f7221n = 0.0f;
        }
        m4.i(0.0f);
        if (m4.f7223p != 8.0f) {
            m4.f7211d |= 2048;
            m4.f7223p = 8.0f;
        }
        m4.z(U.f7257b);
        m4.u(AbstractC0514p.f7286a);
        m4.e(false);
        m4.h(null);
        if (!AbstractC0514p.p(m4.f7227t, 0)) {
            m4.f7211d |= 32768;
            m4.f7227t = 0;
        }
        m4.f7228u = 9205357640488583168L;
        m4.f7232y = null;
        m4.f7211d = 0;
        D d4 = this.f11290o;
        m4.f7229v = d4.f11143t;
        m4.f7230w = d4.f11144u;
        m4.f7228u = d.R(this.f10626f);
        ((C0897t) G.a(d4)).getSnapshotObserver().a(this, C0806e.f11315i, new K(8, cVar));
        C0821u c0821u = this.f11287C;
        if (c0821u == null) {
            c0821u = new C0821u();
            this.f11287C = c0821u;
        }
        c0821u.f11374a = m4.f7212e;
        c0821u.f11375b = m4.f7213f;
        c0821u.f11376c = m4.f7215h;
        c0821u.f11377d = m4.f7216i;
        c0821u.f11378e = m4.f7220m;
        c0821u.f11379f = m4.f7221n;
        c0821u.f11380g = m4.f7222o;
        c0821u.f11381h = m4.f7223p;
        c0821u.f11382i = m4.f7224q;
        e0Var.a(m4);
        this.f11294s = m4.f7226s;
        this.f11298w = m4.f7214g;
        if (!z3 || (c0897t = d4.f11135l) == null) {
            return;
        }
        c0897t.y(d4);
    }

    @Override // p069s0.r
    public final p005b0.d u(r rVar, boolean z3) {
        if (!V0().f3701p) {
            p013d1.r.r("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        if (!rVar.U()) {
            p013d1.r.r("LayoutCoordinates " + rVar + " is not attached!");
            throw null;
        }
        Z zM1 = m1(rVar);
        zM1.e1();
        Z zR0 = R0(zM1);
        b bVar = this.f11286B;
        if (bVar == null) {
            bVar = new b();
            bVar.f7056a = 0.0f;
            bVar.f7057b = 0.0f;
            bVar.f7058c = 0.0f;
            bVar.f7059d = 0.0f;
            this.f11286B = bVar;
        }
        bVar.f7056a = 0.0f;
        bVar.f7057b = 0.0f;
        bVar.f7058c = (int) (rVar.Y() >> 32);
        bVar.f7059d = (int) (rVar.Y() & 4294967295L);
        while (zM1 != zR0) {
            zM1.j1(bVar, z3, false);
            if (bVar.b()) {
                return p005b0.d.f7061e;
            }
            zM1 = zM1.f11292q;
            l.b(zM1);
        }
        J0(zR0, bVar, z3);
        return new p005b0.d(bVar.f7056a, bVar.f7057b, bVar.f7058c, bVar.f7059d);
    }
}
