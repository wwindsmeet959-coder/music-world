package G1;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p027h0.b f1344a;

    public g(p027h0.b bVar) {
        this.f1344a = bVar;
    }

    @Override // G1.i
    public final p027h0.b a() {
        return this.f1344a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && E2.l.a(this.f1344a, ((g) obj).f1344a);
    }

    public final int hashCode() {
        p027h0.b bVar = this.f1344a;
        if (bVar == null) {
            return 0;
        }
        return bVar.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.f1344a + ')';
    }
}
