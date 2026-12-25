package B;

import D0.C0048g;
import D0.F;
import D0.G;
import D0.J;
import D0.n;
import D0.p;
import I0.InterfaceC0094k;
import androidx.media3.common.util.Log;
import java.util.List;
import p067r2.t;
import p090y.X;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0048g f170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J f171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC0094k f172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f178i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public P0.b f180k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f181l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public P0.k f182m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public G f183n;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f179j = a.f158a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f184o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f185p = -1;

    public d(C0048g c0048g, J j4, InterfaceC0094k interfaceC0094k, int i4, boolean z3, int i5, int i6, List list) {
        this.f170a = c0048g;
        this.f171b = j4;
        this.f172c = interfaceC0094k;
        this.f173d = i4;
        this.f174e = z3;
        this.f175f = i5;
        this.f176g = i6;
        this.f177h = list;
    }

    public final int a(int i4, P0.k kVar) {
        int i5 = this.f184o;
        int i6 = this.f185p;
        if (i4 == i5 && i5 != -1) {
            return i6;
        }
        int iN = X.n(b(p3.l.d(0, i4, 0, Log.LOG_LEVEL_OFF), kVar).f681e);
        this.f184o = i4;
        this.f185p = iN;
        return iN;
    }

    public final n b(long j4, P0.k kVar) {
        p pVarD = d(kVar);
        long jK = p046m0.d.K(pVarD.c(), this.f173d, j4, this.f174e);
        boolean z3 = this.f174e;
        int i4 = this.f173d;
        int i5 = this.f175f;
        int i6 = 1;
        if (z3 || !G2.a.r(i4, 2)) {
            if (i5 < 1) {
                i5 = 1;
            }
            i6 = i5;
        }
        return new n(pVarD, jK, i6, G2.a.r(this.f173d, 2));
    }

    public final void c(P0.b bVar) {
        long jA;
        P0.b bVar2 = this.f180k;
        if (bVar != null) {
            int i4 = a.f159b;
            jA = a.a(bVar.a(), bVar.p());
        } else {
            jA = a.f158a;
        }
        if (bVar2 == null) {
            this.f180k = bVar;
            this.f179j = jA;
        } else if (bVar == null || this.f179j != jA) {
            this.f180k = bVar;
            this.f179j = jA;
            this.f181l = null;
            this.f183n = null;
            this.f185p = -1;
            this.f184o = -1;
        }
    }

    public final p d(P0.k kVar) {
        p pVar = this.f181l;
        if (pVar == null || kVar != this.f182m || pVar.b()) {
            this.f182m = kVar;
            C0048g c0048g = this.f170a;
            J jO = p3.d.O(this.f171b, kVar);
            P0.b bVar = this.f180k;
            E2.l.b(bVar);
            InterfaceC0094k interfaceC0094k = this.f172c;
            List list = this.f177h;
            if (list == null) {
                list = t.f10570d;
            }
            pVar = new p(c0048g, jO, list, bVar, interfaceC0094k);
        }
        this.f181l = pVar;
        return pVar;
    }

    public final G e(P0.k kVar, long j4, n nVar) {
        float fMin = Math.min(nVar.f677a.c(), nVar.f680d);
        C0048g c0048g = this.f170a;
        J j5 = this.f171b;
        List list = this.f177h;
        if (list == null) {
            list = t.f10570d;
        }
        int i4 = this.f175f;
        boolean z3 = this.f174e;
        int i5 = this.f173d;
        P0.b bVar = this.f180k;
        E2.l.b(bVar);
        return new G(new F(c0048g, j5, list, i4, z3, i5, bVar, kVar, this.f172c, j4), nVar, p3.l.x(j4, p3.d.f(X.n(fMin), X.n(nVar.f681e))));
    }
}
