package B;

import D0.C0043b;
import D0.J;
import D0.s;
import I0.InterfaceC0094k;
import androidx.media3.common.util.Log;
import p067r2.t;
import p090y.X;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J f187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC0094k f188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f192g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public P0.b f194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0043b f195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f196k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f198m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public s f199n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public P0.k f200o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f193h = a.f158a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f197l = p3.d.f(0, 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f201p = p3.l.B(0, 0, 0, 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f202q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f203r = -1;

    public e(String str, J j4, InterfaceC0094k interfaceC0094k, int i4, boolean z3, int i5, int i6) {
        this.f186a = str;
        this.f187b = j4;
        this.f188c = interfaceC0094k;
        this.f189d = i4;
        this.f190e = z3;
        this.f191f = i5;
        this.f192g = i6;
    }

    public final int a(int i4, P0.k kVar) {
        int i5 = this.f202q;
        int i6 = this.f203r;
        if (i4 == i5 && i5 != -1) {
            return i6;
        }
        int iN = X.n(b(p3.l.d(0, i4, 0, Log.LOG_LEVEL_OFF), kVar).b());
        this.f202q = i4;
        this.f203r = iN;
        return iN;
    }

    public final C0043b b(long j4, P0.k kVar) {
        int i4;
        s sVarD = d(kVar);
        long jK = p046m0.d.K(sVarD.c(), this.f189d, j4, this.f190e);
        boolean z3 = this.f190e;
        int i5 = this.f189d;
        int i6 = this.f191f;
        if (z3 || !G2.a.r(i5, 2)) {
            if (i6 < 1) {
                i6 = 1;
            }
            i4 = i6;
        } else {
            i4 = 1;
        }
        return new C0043b((L0.d) sVarD, i4, G2.a.r(this.f189d, 2), jK);
    }

    public final void c(P0.b bVar) {
        long jA;
        P0.b bVar2 = this.f194i;
        if (bVar != null) {
            int i4 = a.f159b;
            jA = a.a(bVar.a(), bVar.p());
        } else {
            jA = a.f158a;
        }
        if (bVar2 == null) {
            this.f194i = bVar;
            this.f193h = jA;
            return;
        }
        if (bVar == null || this.f193h != jA) {
            this.f194i = bVar;
            this.f193h = jA;
            this.f195j = null;
            this.f199n = null;
            this.f200o = null;
            this.f202q = -1;
            this.f203r = -1;
            this.f201p = p3.l.B(0, 0, 0, 0);
            this.f197l = p3.d.f(0, 0);
            this.f196k = false;
        }
    }

    public final s d(P0.k kVar) {
        s dVar = this.f199n;
        if (dVar == null || kVar != this.f200o || dVar.b()) {
            this.f200o = kVar;
            String str = this.f186a;
            J jO = p3.d.O(this.f187b, kVar);
            P0.b bVar = this.f194i;
            E2.l.b(bVar);
            InterfaceC0094k interfaceC0094k = this.f188c;
            t tVar = t.f10570d;
            dVar = new L0.d(str, jO, tVar, tVar, interfaceC0094k, bVar);
        }
        this.f199n = dVar;
        return dVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.f195j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        long j4 = this.f193h;
        int i4 = a.f159b;
        sb.append((Object) ("InlineDensity(density=" + Float.intBitsToFloat((int) (j4 >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j4 & 4294967295L)) + ')'));
        sb.append(')');
        return sb.toString();
    }
}
