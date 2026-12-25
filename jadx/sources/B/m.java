package B;

import A.G;
import A.z;
import B0.q;
import B0.s;
import B0.t;
import D0.B;
import D0.C0043b;
import D0.C0048g;
import D0.J;
import E0.A;
import I0.InterfaceC0094k;
import V.p;
import androidx.media3.common.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.O;
import p009c0.r;
import p069s0.AbstractC0754c;
import p069s0.C0765n;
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
public final class m extends p implements InterfaceC0823w, InterfaceC0816o, m0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public l f232A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public k f233B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f234q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public J f235r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public InterfaceC0094k f236s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f237t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f238u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f239v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f240w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public G f241x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map f242y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public e f243z;

    @Override // p077u0.m0
    public final void B(B0.i iVar) {
        l lVar = this.f232A;
        if (lVar == null) {
            lVar = new l(this, 0);
            this.f232A = lVar;
        }
        C0048g c0048g = new C0048g(this.f234q, null, 6);
        L2.e[] eVarArr = s.f344a;
        iVar.g(q.f336t, p016e1.f.l(c0048g));
        k kVar = this.f233B;
        if (kVar != null) {
            boolean z3 = kVar.f228c;
            t tVar = q.f338v;
            L2.e[] eVarArr2 = s.f344a;
            L2.e eVar = eVarArr2[15];
            tVar.a(iVar, Boolean.valueOf(z3));
            C0048g c0048g2 = new C0048g(kVar.f227b, null, 6);
            t tVar2 = q.f337u;
            L2.e eVar2 = eVarArr2[14];
            tVar2.a(iVar, c0048g2);
        }
        iVar.g(B0.h.f267j, new B0.a(null, new l(this, 1)));
        iVar.g(B0.h.f268k, new B0.a(null, new l(this, 2)));
        iVar.g(B0.h.f269l, new B0.a(null, new z(3, this)));
        s.c(iVar, lVar);
    }

    @Override // p077u0.InterfaceC0823w
    public final int H(N n4, p069s0.G g4, int i4) {
        return J0(n4).a(i4, n4.getLayoutDirection());
    }

    public final e I0() {
        if (this.f243z == null) {
            this.f243z = new e(this.f234q, this.f235r, this.f236s, this.f237t, this.f238u, this.f239v, this.f240w);
        }
        e eVar = this.f243z;
        E2.l.b(eVar);
        return eVar;
    }

    public final e J0(P0.b bVar) {
        e eVar;
        k kVar = this.f233B;
        if (kVar != null && kVar.f228c && (eVar = kVar.f229d) != null) {
            eVar.c(bVar);
            return eVar;
        }
        e eVarI0 = I0();
        eVarI0.c(bVar);
        return eVarI0;
    }

    @Override // p077u0.InterfaceC0823w
    public final int V(N n4, p069s0.G g4, int i4) {
        return J0(n4).a(i4, n4.getLayoutDirection());
    }

    @Override // p077u0.InterfaceC0816o
    public final void d(F f4) {
        if (this.f3701p) {
            e eVarJ0 = J0(f4);
            C0043b c0043b = eVarJ0.f195j;
            if (c0043b == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.f243z + ", textSubstitution=" + this.f233B + ')').toString());
            }
            r rVarJ = f4.f11158d.f7680e.j();
            boolean z3 = eVarJ0.f196k;
            if (z3) {
                long j4 = eVarJ0.f197l;
                rVarJ.n();
                rVarJ.i(0.0f, 0.0f, (int) (j4 >> 32), (int) (j4 & 4294967295L), 1);
            }
            try {
                B b4 = this.f235r.f629a;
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
                    c0043b.g(rVarJ, abstractC0514pC, this.f235r.f629a.f583a.a(), o5, hVar2, cVar2, 3);
                } else {
                    G g4 = this.f241x;
                    long jP = g4 != null ? g4.p() : C0518u.f7299h;
                    if (jP == 16) {
                        jP = this.f235r.c() != 16 ? this.f235r.c() : C0518u.f7293b;
                    }
                    c0043b.f(rVarJ, jP, o5, hVar2, cVar2, 3);
                }
            } finally {
                if (z3) {
                    rVarJ.l();
                }
            }
        }
    }

    @Override // p077u0.InterfaceC0823w
    public final I e(p069s0.J j4, p069s0.G g4, long j5) {
        long jA;
        boolean z3;
        D0.s sVar;
        e eVarJ0 = J0(j4);
        P0.k layoutDirection = j4.getLayoutDirection();
        if (eVarJ0.f192g > 1) {
            b bVar = eVarJ0.f198m;
            J j6 = eVarJ0.f187b;
            P0.b bVar2 = eVarJ0.f194i;
            E2.l.b(bVar2);
            b bVarY = p3.d.y(bVar, layoutDirection, j6, bVar2, eVarJ0.f188c);
            eVarJ0.f198m = bVarY;
            jA = bVarY.a(eVarJ0.f192g, j5);
        } else {
            jA = j5;
        }
        C0043b c0043b = eVarJ0.f195j;
        if (c0043b == null || (sVar = eVarJ0.f199n) == null || sVar.b() || layoutDirection != eVarJ0.f200o || (!P0.a.b(jA, eVarJ0.f201p) && (P0.a.h(jA) != P0.a.h(eVarJ0.f201p) || P0.a.g(jA) < c0043b.b() || c0043b.f639d.f765d))) {
            C0043b c0043bB = eVarJ0.b(jA, layoutDirection);
            eVarJ0.f201p = jA;
            long jX = p3.l.x(jA, p3.d.f(X.n(c0043bB.d()), X.n(c0043bB.b())));
            eVarJ0.f197l = jX;
            eVarJ0.f196k = !G2.a.r(eVarJ0.f189d, 3) && (((float) ((int) (jX >> 32))) < c0043bB.d() || ((float) ((int) (jX & 4294967295L))) < c0043bB.b());
            eVarJ0.f195j = c0043bB;
            z3 = true;
        } else {
            if (!P0.a.b(jA, eVarJ0.f201p)) {
                C0043b c0043b2 = eVarJ0.f195j;
                E2.l.b(c0043b2);
                long jX2 = p3.l.x(jA, p3.d.f(X.n(Math.min(c0043b2.f636a.f2501l.b(), c0043b2.d())), X.n(c0043b2.b())));
                eVarJ0.f197l = jX2;
                eVarJ0.f196k = !G2.a.r(eVarJ0.f189d, 3) && (((float) ((int) (jX2 >> 32))) < c0043b2.d() || ((float) ((int) (jX2 & 4294967295L))) < c0043b2.b());
                eVarJ0.f201p = jA;
            }
            z3 = false;
        }
        D0.s sVar2 = eVarJ0.f199n;
        if (sVar2 != null) {
            sVar2.b();
        }
        C0043b c0043b3 = eVarJ0.f195j;
        E2.l.b(c0043b3);
        long j7 = eVarJ0.f197l;
        if (z3) {
            AbstractC0807f.t(this, 2).b1();
            Map linkedHashMap = this.f242y;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            C0765n c0765n = AbstractC0754c.f10648a;
            A a3 = c0043b3.f639d;
            linkedHashMap.put(c0765n, Integer.valueOf(Math.round(a3.d(0))));
            linkedHashMap.put(AbstractC0754c.f10649b, Integer.valueOf(Math.round(a3.d(a3.f768g - 1))));
            this.f242y = linkedHashMap;
        }
        int i4 = (int) (j7 >> 32);
        int i5 = (int) (j7 & 4294967295L);
        int iMin = Math.min(i4, 262142);
        int iMin2 = Log.LOG_LEVEL_OFF;
        int iMin3 = i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i4, 262142);
        int iO = p3.l.o(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
        if (i5 != Integer.MAX_VALUE) {
            iMin2 = Math.min(iO, i5);
        }
        Q qC = g4.c(p3.l.d(iMin, iMin3, Math.min(iO, i5), iMin2));
        Map map = this.f242y;
        E2.l.b(map);
        return j4.R(i4, i5, map, new h(qC, 1));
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
