package P0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f2757e;

    public c(float f4, float f5) {
        this.f2756d = f4;
        this.f2757e = f5;
    }

    @Override // P0.b
    public final float a() {
        return this.f2756d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f2756d, cVar.f2756d) == 0 && Float.compare(this.f2757e, cVar.f2757e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2757e) + (Float.hashCode(this.f2756d) * 31);
    }

    @Override // P0.b
    public final float p() {
        return this.f2757e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.f2756d);
        sb.append(", fontScale=");
        return p046m0.a.f(sb, this.f2757e, ')');
    }
}
