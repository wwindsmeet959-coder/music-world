package G1;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p027h0.b f1345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P1.p f1346b;

    public h(p027h0.b bVar, P1.p pVar) {
        this.f1345a = bVar;
        this.f1346b = pVar;
    }

    @Override // G1.i
    public final p027h0.b a() {
        return this.f1345a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return E2.l.a(this.f1345a, hVar.f1345a) && E2.l.a(this.f1346b, hVar.f1346b);
    }

    public final int hashCode() {
        return this.f1346b.hashCode() + (this.f1345a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(painter=" + this.f1345a + ", result=" + this.f1346b + ')';
    }
}
