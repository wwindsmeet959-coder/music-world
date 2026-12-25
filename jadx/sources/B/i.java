package B;

import A.G;
import A.z;
import B0.q;
import B0.s;
import B0.t;
import D0.B;
import D0.C0048g;
import D0.J;
import D0.n;
import I0.InterfaceC0094k;
import V.p;
import androidx.media3.common.util.Log;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.O;
import p009c0.r;
import p069s0.AbstractC0754c;
import p069s0.I;
import p069s0.Q;
import p077u0.AbstractC0807f;
import p077u0.F;
import p077u0.InterfaceC0816o;
import p077u0.InterfaceC0823w;
import p077u0.N;
import p077u0.m0;
import p090y.X;

/* JADX INFO: loaded from: classes.dex */
public final class i extends p implements InterfaceC0823w, InterfaceC0816o, m0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public G f212A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public D2.c f213B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Map f214C;
    public d D;
    public g E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public f f215F;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0048g f216q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public J f217r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public InterfaceC0094k f218s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public D2.c f219t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f220u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f221v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f222w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f223x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public List f224y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public D2.c f225z;

    @Override // p077u0.m0
    public final void B(B0.i iVar) {
        g gVar = this.E;
        if (gVar == null) {
            gVar = new g(this, 0);
            this.E = gVar;
        }
        C0048g c0048g = this.f216q;
        L2.e[] eVarArr = s.f344a;
        iVar.g(q.f336t, p016e1.f.l(c0048g));
        f fVar = this.f215F;
        if (fVar != null) {
            C0048g c0048g2 = fVar.f205b;
            t tVar = q.f337u;
            L2.e[] eVarArr2 = s.f344a;
            L2.e eVar = eVarArr2[14];
            tVar.a(iVar, c0048g2);
            boolean z3 = fVar.f206c;
            t tVar2 = q.f338v;
            L2.e eVar2 = eVarArr2[15];
            tVar2.a(iVar, Boolean.valueOf(z3));
        }
        iVar.g(B0.h.f267j, new B0.a(null, new g(this, 1)));
        iVar.g(B0.h.f268k, new B0.a(null, new g(this, 2)));
        iVar.g(B0.h.f269l, new B0.a(null, new z(2, this)));
        s.c(iVar, gVar);
    }

    @Override // p077u0.InterfaceC0823w
    public final int H(N n4, p069s0.G g4, int i4) {
        return J0(n4).a(i4, n4.getLayoutDirection());
    }

    public final d I0() {
        if (this.D == null) {
            this.D = new d(this.f216q, this.f217r, this.f218s, this.f220u, this.f221v, this.f222w, this.f223x, this.f224y);
        }
        d dVar = this.D;
        E2.l.b(dVar);
        return dVar;
    }

    public final d J0(P0.b bVar) {
        d dVar;
        f fVar = this.f215F;
        if (fVar != null && fVar.f206c && (dVar = fVar.f207d) != null) {
            dVar.c(bVar);
            return dVar;
        }
        d dVarI0 = I0();
        dVarI0.c(bVar);
        return dVarI0;
    }

    @Override // p077u0.InterfaceC0823w
    public final int V(N n4, p069s0.G g4, int i4) {
        return J0(n4).a(i4, n4.getLayoutDirection());
    }

    @Override // p077u0.InterfaceC0816o
    public final void d(F f4) {
        if (this.f3701p) {
            r rVarJ = f4.f11158d.f7680e.j();
            D0.G g4 = J0(f4).f183n;
            if (g4 == null) {
                throw new IllegalStateException("You must call layoutWithConstraints first");
            }
            long j4 = g4.f617c;
            float f5 = (int) (j4 >> 32);
            n nVar = g4.f616b;
            boolean z3 = true;
            boolean z4 = ((f5 > nVar.f680d ? 1 : (f5 == nVar.f680d ? 0 : -1)) < 0 || nVar.f679c || (((float) ((int) (j4 & 4294967295L))) > nVar.f681e ? 1 : (((float) ((int) (j4 & 4294967295L))) == nVar.f681e ? 0 : -1)) < 0) && !G2.a.r(this.f220u, 3);
            if (z4) {
                p005b0.d dVarK = android.support.v4.media.session.b.k(0L, p3.d.m((int) (j4 >> 32), (int) (j4 & 4294967295L)));
                rVarJ.n();
                r.c(rVarJ, dVarK);
            }
            try {
                B b4 = this.f217r.f629a;
                O0.h hVar = b4.f595m;
                if (hVar == null) {
                    hVar = O0.h.f2696b;
                }
                O0.h hVar2 = hVar;
                O o4 = b4.f596n;
                if (o4 == null) {
                    o4 = O.f7235d;
                }
                O o5 = o4;
                p015e0.c cVar = b4.f597o;
                if (cVar == null) {
                    cVar = p015e0.f.f7684b;
                }
                p015e0.c cVar2 = cVar;
                AbstractC0514p abstractC0514pC = b4.f583a.c();
                if (abstractC0514pC != null) {
                    n.h(nVar, rVarJ, abstractC0514pC, this.f217r.f629a.f583a.a(), o5, hVar2, cVar2);
                } else {
                    G g5 = this.f212A;
                    long jP = g5 != null ? g5.p() : C0518u.f7299h;
                    if (jP == 16) {
                        jP = this.f217r.c() != 16 ? this.f217r.c() : C0518u.f7293b;
                    }
                    n.g(nVar, rVarJ, jP, o5, hVar2, cVar2);
                }
                if (z4) {
                    rVarJ.l();
                }
                f fVar = this.f215F;
                if (!((fVar == null || !fVar.f206c) ? p3.l.Q(this.f216q) : false)) {
                    List list = this.f224y;
                    if (list != null && !list.isEmpty()) {
                        z3 = false;
                    }
                    if (z3) {
                        return;
                    }
                }
                f4.c();
            } catch (Throwable th) {
                if (z4) {
                    rVarJ.l();
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    @Override // p077u0.InterfaceC0823w
    public final I e(p069s0.J j4, p069s0.G g4, long j5) {
        d dVarJ0 = J0(j4);
        P0.k layoutDirection = j4.getLayoutDirection();
        boolean z3 = true;
        if (dVarJ0.f176g > 1) {
            b bVar = dVarJ0.f178i;
            J j6 = dVarJ0.f171b;
            P0.b bVar2 = dVarJ0.f180k;
            E2.l.b(bVar2);
            b bVarY = p3.d.y(bVar, layoutDirection, j6, bVar2, dVarJ0.f172c);
            dVarJ0.f178i = bVarY;
            j5 = bVarY.a(dVarJ0.f176g, j5);
        }
        D0.G g5 = dVarJ0.f183n;
        if (g5 == null) {
            dVarJ0.f183n = dVarJ0.e(layoutDirection, j5, dVarJ0.b(j5, layoutDirection));
        } else {
            n nVar = g5.f616b;
            if (nVar.f677a.b()) {
                dVarJ0.f183n = dVarJ0.e(layoutDirection, j5, dVarJ0.b(j5, layoutDirection));
            } else {
                D0.F f4 = g5.f615a;
                if (layoutDirection != f4.f612h) {
                    dVarJ0.f183n = dVarJ0.e(layoutDirection, j5, dVarJ0.b(j5, layoutDirection));
                } else {
                    long j7 = f4.f614j;
                    if (!P0.a.b(j5, j7) && (P0.a.h(j5) != P0.a.h(j7) || P0.a.g(j5) < nVar.f681e || nVar.f679c)) {
                        dVarJ0.f183n = dVarJ0.e(layoutDirection, j5, dVarJ0.b(j5, layoutDirection));
                    } else {
                        D0.G g6 = dVarJ0.f183n;
                        E2.l.b(g6);
                        if (P0.a.b(j5, g6.f615a.f614j)) {
                            z3 = false;
                        } else {
                            D0.G g7 = dVarJ0.f183n;
                            E2.l.b(g7);
                            dVarJ0.f183n = dVarJ0.e(layoutDirection, j5, g7.f616b);
                        }
                    }
                }
            }
        }
        D0.G g8 = dVarJ0.f183n;
        if (g8 == null) {
            throw new IllegalStateException("You must call layoutWithConstraints first");
        }
        g8.f616b.f677a.b();
        if (z3) {
            AbstractC0807f.t(this, 2).b1();
            D2.c cVar = this.f219t;
            if (cVar != null) {
                cVar.invoke(g8);
            }
            Map linkedHashMap = this.f214C;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(AbstractC0754c.f10648a, Integer.valueOf(Math.round(g8.f618d)));
            linkedHashMap.put(AbstractC0754c.f10649b, Integer.valueOf(Math.round(g8.f619e)));
            this.f214C = linkedHashMap;
        }
        D2.c cVar2 = this.f225z;
        if (cVar2 != null) {
            cVar2.invoke(g8.f620f);
        }
        long j8 = g8.f617c;
        int i4 = (int) (j8 >> 32);
        int i5 = (int) (j8 & 4294967295L);
        int iMin = Math.min(i4, 262142);
        int iMin2 = Log.LOG_LEVEL_OFF;
        int iMin3 = i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i4, 262142);
        int iO = p3.l.o(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
        if (i5 != Integer.MAX_VALUE) {
            iMin2 = Math.min(iO, i5);
        }
        Q qC = g4.c(p3.l.d(iMin, iMin3, Math.min(iO, i5), iMin2));
        Map map = this.f214C;
        E2.l.b(map);
        return j4.R(i4, i5, map, new h(qC, 0));
    }

    @Override // p077u0.InterfaceC0823w
    public final int k0(N n4, p069s0.G g4, int i4) {
        return X.n(J0(n4).d(n4.getLayoutDirection()).c());
    }

    @Override // p077u0.InterfaceC0823w
    public final int u(N n4, p069s0.G g4, int i4) {
        return X.n(J0(n4).d(n4.getLayoutDirection()).a());
    }
}
