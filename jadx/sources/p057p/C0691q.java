package p057p;

import E2.l;
import p009c0.C0505g;
import p009c0.I;
import p009c0.r;
import p015e0.b;

/* JADX INFO: renamed from: p.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0691q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0505g f9943a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f9944b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f9945c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I f9946d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0691q)) {
            return false;
        }
        C0691q c0691q = (C0691q) obj;
        return l.a(this.f9943a, c0691q.f9943a) && l.a(this.f9944b, c0691q.f9944b) && l.a(this.f9945c, c0691q.f9945c) && l.a(this.f9946d, c0691q.f9946d);
    }

    public final int hashCode() {
        C0505g c0505g = this.f9943a;
        int iHashCode = (c0505g == null ? 0 : c0505g.hashCode()) * 31;
        r rVar = this.f9944b;
        int iHashCode2 = (iHashCode + (rVar == null ? 0 : rVar.hashCode())) * 31;
        b bVar = this.f9945c;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        I i4 = this.f9946d;
        return iHashCode3 + (i4 != null ? i4.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f9943a + ", canvas=" + this.f9944b + ", canvasDrawScope=" + this.f9945c + ", borderPath=" + this.f9946d + ')';
    }
}
