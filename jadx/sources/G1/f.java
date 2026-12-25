package G1;

/* JADX INFO: loaded from: classes.dex */
public final class f extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p027h0.b f1342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P1.e f1343b;

    public f(p027h0.b bVar, P1.e eVar) {
        this.f1342a = bVar;
        this.f1343b = eVar;
    }

    @Override // G1.i
    public final p027h0.b a() {
        return this.f1342a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return E2.l.a(this.f1342a, fVar.f1342a) && E2.l.a(this.f1343b, fVar.f1343b);
    }

    public final int hashCode() {
        p027h0.b bVar = this.f1342a;
        return this.f1343b.hashCode() + ((bVar == null ? 0 : bVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.f1342a + ", result=" + this.f1343b + ')';
    }
}
