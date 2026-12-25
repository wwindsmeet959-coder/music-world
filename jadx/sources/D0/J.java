package D0;

import I0.AbstractC0095l;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import p009c0.C0518u;
import p009c0.O;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final J f628d = new J(0, 0, null, null, null, 0, 0, 0, 16777215);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f631c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public J(B b4, t tVar, w wVar) {
        this.f629a = b4;
        this.f630b = tVar;
        this.f631c = wVar;
    }

    public static J a(J j4, p009c0.C c4) {
        B b4 = j4.f629a;
        float fA = b4.f583a.a();
        long j5 = b4.f584b;
        I0.y yVar = b4.f585c;
        I0.s sVar = b4.f586d;
        I0.t tVar = b4.f587e;
        AbstractC0095l abstractC0095l = b4.f588f;
        String str = b4.f589g;
        long j6 = b4.f590h;
        O0.a aVar = b4.f591i;
        O0.m mVar = b4.f592j;
        K0.b bVar = b4.f593k;
        long j7 = b4.f594l;
        O0.h hVar = b4.f595m;
        O o4 = b4.f596n;
        p015e0.c cVar = b4.f597o;
        t tVar2 = j4.f630b;
        int i4 = tVar2.f702a;
        int i5 = tVar2.f703b;
        long j8 = tVar2.f704c;
        O0.n nVar = tVar2.f705d;
        O0.e eVar = tVar2.f707f;
        int i6 = tVar2.f708g;
        int i7 = tVar2.f709h;
        O0.o oVar = tVar2.f710i;
        B b5 = new B(new O0.b(c4, fA), j5, yVar, sVar, tVar, abstractC0095l, str, j6, aVar, mVar, bVar, j7, hVar, o4, cVar);
        w wVar = j4.f631c;
        return new J(b5, new t(i4, i5, j8, nVar, wVar != null ? wVar.f713a : null, eVar, i6, i7, oVar), wVar);
    }

    public static J b(J j4, long j5, long j6, I0.y yVar, I0.s sVar, AbstractC0095l abstractC0095l, long j7, long j8, w wVar, O0.e eVar, int i4) {
        O0.l cVar;
        long jB = (i4 & 1) != 0 ? j4.f629a.f583a.b() : j5;
        long j9 = (i4 & 2) != 0 ? j4.f629a.f584b : j6;
        I0.y yVar2 = (i4 & 4) != 0 ? j4.f629a.f585c : yVar;
        I0.s sVar2 = (i4 & 8) != 0 ? j4.f629a.f586d : sVar;
        B b4 = j4.f629a;
        I0.t tVar = b4.f587e;
        AbstractC0095l abstractC0095l2 = (i4 & 32) != 0 ? b4.f588f : abstractC0095l;
        String str = b4.f589g;
        long j10 = (i4 & 128) != 0 ? b4.f590h : j7;
        O0.a aVar = b4.f591i;
        O0.m mVar = b4.f592j;
        K0.b bVar = b4.f593k;
        long j11 = j10;
        long j12 = b4.f594l;
        O0.h hVar = b4.f595m;
        O o4 = b4.f596n;
        p015e0.c cVar2 = b4.f597o;
        t tVar2 = j4.f630b;
        int i5 = tVar2.f702a;
        int i6 = tVar2.f703b;
        long j13 = (i4 & 131072) != 0 ? tVar2.f704c : j8;
        O0.n nVar = tVar2.f705d;
        w wVar2 = (524288 & i4) != 0 ? j4.f631c : wVar;
        O0.e eVar2 = (i4 & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? tVar2.f707f : eVar;
        int i7 = tVar2.f708g;
        O0.e eVar3 = eVar2;
        int i8 = tVar2.f709h;
        O0.o oVar = tVar2.f710i;
        if (C0518u.d(jB, b4.f583a.b())) {
            cVar = b4.f583a;
        } else {
            cVar = jB != 16 ? new O0.c(jB) : O0.j.f2701a;
        }
        return new J(new B(cVar, j9, yVar2, sVar2, tVar, abstractC0095l2, str, j11, aVar, mVar, bVar, j12, hVar, o4, cVar2), new t(i5, i6, j13, nVar, wVar2 != null ? wVar2.f713a : null, eVar3, i7, i8, oVar), wVar2);
    }

    public static J e(J j4, long j5, long j6, I0.y yVar, I0.s sVar, AbstractC0095l abstractC0095l, long j7, O0.h hVar, int i4, long j8, int i5) {
        long j9 = (i5 & 2) != 0 ? P0.m.f2776c : j6;
        I0.y yVar2 = (i5 & 4) != 0 ? null : yVar;
        I0.s sVar2 = (i5 & 8) != 0 ? null : sVar;
        AbstractC0095l abstractC0095l2 = (i5 & 32) != 0 ? null : abstractC0095l;
        long j10 = (i5 & 128) != 0 ? P0.m.f2776c : j7;
        long j11 = C0518u.f7299h;
        O0.h hVar2 = (i5 & 4096) != 0 ? null : hVar;
        int i6 = (32768 & i5) != 0 ? Integer.MIN_VALUE : i4;
        long j12 = (i5 & 131072) != 0 ? P0.m.f2776c : j8;
        B bA = D.a(j4.f629a, j5, null, Float.NaN, j9, yVar2, sVar2, null, abstractC0095l2, null, j10, null, null, null, j11, hVar2, null, null);
        t tVarA = u.a(j4.f630b, i6, Integer.MIN_VALUE, j12, null, null, null, 0, Integer.MIN_VALUE, null);
        return (j4.f629a == bA && j4.f630b == tVarA) ? j4 : new J(bA, tVarA);
    }

    public final long c() {
        return this.f629a.f583a.b();
    }

    public final boolean d(J j4) {
        if (this != j4) {
            if (!E2.l.a(this.f630b, j4.f630b) || !this.f629a.a(j4.f629a)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j4 = (J) obj;
        return E2.l.a(this.f629a, j4.f629a) && E2.l.a(this.f630b, j4.f630b) && E2.l.a(this.f631c, j4.f631c);
    }

    public final int hashCode() {
        int iHashCode = (this.f630b.hashCode() + (this.f629a.hashCode() * 31)) * 31;
        w wVar = this.f631c;
        return iHashCode + (wVar != null ? wVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) C0518u.j(c()));
        sb.append(", brush=");
        B b4 = this.f629a;
        sb.append(b4.f583a.c());
        sb.append(", alpha=");
        sb.append(b4.f583a.a());
        sb.append(", fontSize=");
        sb.append((Object) P0.m.d(b4.f584b));
        sb.append(", fontWeight=");
        sb.append(b4.f585c);
        sb.append(", fontStyle=");
        sb.append(b4.f586d);
        sb.append(", fontSynthesis=");
        sb.append(b4.f587e);
        sb.append(", fontFamily=");
        sb.append(b4.f588f);
        sb.append(", fontFeatureSettings=");
        sb.append(b4.f589g);
        sb.append(", letterSpacing=");
        sb.append((Object) P0.m.d(b4.f590h));
        sb.append(", baselineShift=");
        sb.append(b4.f591i);
        sb.append(", textGeometricTransform=");
        sb.append(b4.f592j);
        sb.append(", localeList=");
        sb.append(b4.f593k);
        sb.append(", background=");
        p046m0.a.i(b4.f594l, ", textDecoration=", sb);
        sb.append(b4.f595m);
        sb.append(", shadow=");
        sb.append(b4.f596n);
        sb.append(", drawStyle=");
        sb.append(b4.f597o);
        sb.append(", textAlign=");
        t tVar = this.f630b;
        sb.append((Object) O0.g.b(tVar.f702a));
        sb.append(", textDirection=");
        sb.append((Object) O0.i.b(tVar.f703b));
        sb.append(", lineHeight=");
        sb.append((Object) P0.m.d(tVar.f704c));
        sb.append(", textIndent=");
        sb.append(tVar.f705d);
        sb.append(", platformStyle=");
        sb.append(this.f631c);
        sb.append(", lineHeightStyle=");
        sb.append(tVar.f707f);
        sb.append(", lineBreak=");
        sb.append((Object) p3.l.a0(tVar.f708g));
        sb.append(", hyphens=");
        sb.append((Object) android.support.v4.media.session.b.a0(tVar.f709h));
        sb.append(", textMotion=");
        sb.append(tVar.f710i);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public J(B b4, t tVar) {
        b4.getClass();
        v vVar = tVar.f706e;
        this(b4, tVar, vVar == null ? null : new w(vVar));
    }

    public J(long j4, long j5, I0.y yVar, I0.s sVar, AbstractC0095l abstractC0095l, long j6, int i4, long j7, int i5) {
        this(new B((i5 & 1) != 0 ? C0518u.f7299h : j4, (i5 & 2) != 0 ? P0.m.f2776c : j5, (i5 & 4) != 0 ? null : yVar, (i5 & 8) != 0 ? null : sVar, (I0.t) null, (i5 & 32) != 0 ? null : abstractC0095l, (String) null, (i5 & 128) != 0 ? P0.m.f2776c : j6, (O0.a) null, (O0.m) null, (K0.b) null, C0518u.f7299h, (O0.h) null, (O) null, (p015e0.c) null), new t((32768 & i5) != 0 ? Integer.MIN_VALUE : i4, Integer.MIN_VALUE, (i5 & 131072) != 0 ? P0.m.f2776c : j7, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }
}
