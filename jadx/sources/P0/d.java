package P0;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Q0.a f2760f;

    public d(float f4, float f5, Q0.a aVar) {
        this.f2758d = f4;
        this.f2759e = f5;
        this.f2760f = aVar;
    }

    @Override // P0.b
    public final long A(float f4) {
        return p3.l.W(this.f2760f.a(f4), 4294967296L);
    }

    @Override // P0.b
    public final float L(long j4) {
        if (n.a(m.b(j4), 4294967296L)) {
            return this.f2760f.b(m.c(j4));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // P0.b
    public final float a() {
        return this.f2758d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f2758d, dVar.f2758d) == 0 && Float.compare(this.f2759e, dVar.f2759e) == 0 && E2.l.a(this.f2760f, dVar.f2760f);
    }

    public final int hashCode() {
        return this.f2760f.hashCode() + p046m0.a.a(this.f2759e, Float.hashCode(this.f2758d) * 31, 31);
    }

    @Override // P0.b
    public final float p() {
        return this.f2759e;
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f2758d + ", fontScale=" + this.f2759e + ", converter=" + this.f2760f + ')';
    }
}
