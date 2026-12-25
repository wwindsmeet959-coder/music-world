package p058p0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9991b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f9990a == aVar.f9990a && Float.compare(this.f9991b, aVar.f9991b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9991b) + (Long.hashCode(this.f9990a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataPointAtTime(time=");
        sb.append(this.f9990a);
        sb.append(", dataPoint=");
        return p046m0.a.f(sb, this.f9991b, ')');
    }
}
