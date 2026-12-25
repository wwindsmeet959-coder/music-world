package P1;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q1.h f2802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q1.f f2803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R1.b f2804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q1.d f2805d;

    public d(Q1.h hVar, Q1.f fVar, R1.b bVar, Q1.d dVar) {
        this.f2802a = hVar;
        this.f2803b = fVar;
        this.f2804c = bVar;
        this.f2805d = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            dVar.getClass();
            if (E2.l.a(null, null) && E2.l.a(this.f2802a, dVar.f2802a) && this.f2803b == dVar.f2803b && E2.l.a(null, null) && E2.l.a(null, null) && E2.l.a(null, null) && E2.l.a(null, null) && E2.l.a(this.f2804c, dVar.f2804c) && this.f2805d == dVar.f2805d && E2.l.a(null, null) && E2.l.a(null, null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Q1.h hVar = this.f2802a;
        int iHashCode = (hVar != null ? hVar.hashCode() : 0) * 31;
        Q1.f fVar = this.f2803b;
        int iHashCode2 = (iHashCode + (fVar != null ? fVar.hashCode() : 0)) * 28629151;
        R1.b bVar = this.f2804c;
        int iHashCode3 = (iHashCode2 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        Q1.d dVar = this.f2805d;
        return (iHashCode3 + (dVar != null ? dVar.hashCode() : 0)) * 887503681;
    }
}
