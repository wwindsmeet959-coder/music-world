package D0;

import I0.AbstractC0095l;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.O;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.l f583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I0.y f585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I0.s f586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I0.t f587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC0095l f588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f589g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f590h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final O0.a f591i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final O0.m f592j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final K0.b f593k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f594l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final O0.h f595m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final O f596n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p015e0.c f597o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public B(long j4, long j5, I0.y yVar, I0.s sVar, I0.t tVar, AbstractC0095l abstractC0095l, String str, long j6, O0.a aVar, O0.m mVar, K0.b bVar, long j7, O0.h hVar, O o4, p015e0.c cVar) {
        this(j4 != 16 ? new O0.c(j4) : O0.j.f2701a, j5, yVar, sVar, tVar, abstractC0095l, str, j6, aVar, mVar, bVar, j7, hVar, o4, cVar);
    }

    public final boolean a(B b4) {
        if (this == b4) {
            return true;
        }
        return P0.m.a(this.f584b, b4.f584b) && E2.l.a(this.f585c, b4.f585c) && E2.l.a(this.f586d, b4.f586d) && E2.l.a(this.f587e, b4.f587e) && E2.l.a(this.f588f, b4.f588f) && E2.l.a(this.f589g, b4.f589g) && P0.m.a(this.f590h, b4.f590h) && E2.l.a(this.f591i, b4.f591i) && E2.l.a(this.f592j, b4.f592j) && E2.l.a(this.f593k, b4.f593k) && C0518u.d(this.f594l, b4.f594l) && E2.l.a(null, null);
    }

    public final boolean b(B b4) {
        return E2.l.a(this.f583a, b4.f583a) && E2.l.a(this.f595m, b4.f595m) && E2.l.a(this.f596n, b4.f596n) && E2.l.a(this.f597o, b4.f597o);
    }

    public final B c(B b4) {
        if (b4 == null) {
            return this;
        }
        O0.l lVar = b4.f583a;
        return D.a(this, lVar.b(), lVar.c(), lVar.a(), b4.f584b, b4.f585c, b4.f586d, b4.f587e, b4.f588f, b4.f589g, b4.f590h, b4.f591i, b4.f592j, b4.f593k, b4.f594l, b4.f595m, b4.f596n, b4.f597o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b4 = (B) obj;
        return a(b4) && b(b4);
    }

    public final int hashCode() {
        O0.l lVar = this.f583a;
        long jB = lVar.b();
        int i4 = C0518u.f7300i;
        int iHashCode = Long.hashCode(jB) * 31;
        AbstractC0514p abstractC0514pC = lVar.c();
        int iHashCode2 = (Float.hashCode(lVar.a()) + ((iHashCode + (abstractC0514pC != null ? abstractC0514pC.hashCode() : 0)) * 31)) * 31;
        P0.n[] nVarArr = P0.m.f2775b;
        int iC = p046m0.a.c(iHashCode2, this.f584b, 31);
        I0.y yVar = this.f585c;
        int i5 = (iC + (yVar != null ? yVar.f1776d : 0)) * 31;
        I0.s sVar = this.f586d;
        int iHashCode3 = (i5 + (sVar != null ? Integer.hashCode(sVar.f1763a) : 0)) * 31;
        I0.t tVar = this.f587e;
        int iHashCode4 = (iHashCode3 + (tVar != null ? Integer.hashCode(tVar.f1764a) : 0)) * 31;
        AbstractC0095l abstractC0095l = this.f588f;
        int iHashCode5 = (iHashCode4 + (abstractC0095l != null ? abstractC0095l.hashCode() : 0)) * 31;
        String str = this.f589g;
        int iC2 = p046m0.a.c((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, this.f590h, 31);
        O0.a aVar = this.f591i;
        int iHashCode6 = (iC2 + (aVar != null ? Float.hashCode(aVar.f2682a) : 0)) * 31;
        O0.m mVar = this.f592j;
        int iHashCode7 = (iHashCode6 + (mVar != null ? mVar.hashCode() : 0)) * 31;
        K0.b bVar = this.f593k;
        int iC3 = p046m0.a.c((iHashCode7 + (bVar != null ? bVar.f2384d.hashCode() : 0)) * 31, this.f594l, 31);
        O0.h hVar = this.f595m;
        int i6 = (iC3 + (hVar != null ? hVar.f2699a : 0)) * 31;
        O o4 = this.f596n;
        int iHashCode8 = (i6 + (o4 != null ? o4.hashCode() : 0)) * 961;
        p015e0.c cVar = this.f597o;
        return iHashCode8 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        O0.l lVar = this.f583a;
        sb.append((Object) C0518u.j(lVar.b()));
        sb.append(", brush=");
        sb.append(lVar.c());
        sb.append(", alpha=");
        sb.append(lVar.a());
        sb.append(", fontSize=");
        sb.append((Object) P0.m.d(this.f584b));
        sb.append(", fontWeight=");
        sb.append(this.f585c);
        sb.append(", fontStyle=");
        sb.append(this.f586d);
        sb.append(", fontSynthesis=");
        sb.append(this.f587e);
        sb.append(", fontFamily=");
        sb.append(this.f588f);
        sb.append(", fontFeatureSettings=");
        sb.append(this.f589g);
        sb.append(", letterSpacing=");
        sb.append((Object) P0.m.d(this.f590h));
        sb.append(", baselineShift=");
        sb.append(this.f591i);
        sb.append(", textGeometricTransform=");
        sb.append(this.f592j);
        sb.append(", localeList=");
        sb.append(this.f593k);
        sb.append(", background=");
        p046m0.a.i(this.f594l, ", textDecoration=", sb);
        sb.append(this.f595m);
        sb.append(", shadow=");
        sb.append(this.f596n);
        sb.append(", platformStyle=null, drawStyle=");
        sb.append(this.f597o);
        sb.append(')');
        return sb.toString();
    }

    public B(O0.l lVar, long j4, I0.y yVar, I0.s sVar, I0.t tVar, AbstractC0095l abstractC0095l, String str, long j5, O0.a aVar, O0.m mVar, K0.b bVar, long j6, O0.h hVar, O o4, p015e0.c cVar) {
        this.f583a = lVar;
        this.f584b = j4;
        this.f585c = yVar;
        this.f586d = sVar;
        this.f587e = tVar;
        this.f588f = abstractC0095l;
        this.f589g = str;
        this.f590h = j5;
        this.f591i = aVar;
        this.f592j = mVar;
        this.f593k = bVar;
        this.f594l = j6;
        this.f595m = hVar;
        this.f596n = o4;
        this.f597o = cVar;
    }

    public B(long j4, long j5, I0.y yVar, I0.s sVar, I0.t tVar, AbstractC0095l abstractC0095l, String str, long j6, O0.a aVar, O0.m mVar, K0.b bVar, long j7, O0.h hVar, O o4, int i4) {
        this((i4 & 1) != 0 ? C0518u.f7299h : j4, (i4 & 2) != 0 ? P0.m.f2776c : j5, (i4 & 4) != 0 ? null : yVar, (i4 & 8) != 0 ? null : sVar, (i4 & 16) != 0 ? null : tVar, (i4 & 32) != 0 ? null : abstractC0095l, (i4 & 64) != 0 ? null : str, (i4 & 128) != 0 ? P0.m.f2776c : j6, (i4 & 256) != 0 ? null : aVar, (i4 & 512) != 0 ? null : mVar, (i4 & 1024) != 0 ? null : bVar, (i4 & 2048) != 0 ? C0518u.f7299h : j7, (i4 & 4096) != 0 ? null : hVar, (i4 & 8192) != 0 ? null : o4, (p015e0.c) null);
    }
}
