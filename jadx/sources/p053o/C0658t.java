package p053o;

/* JADX INFO: renamed from: o.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0658t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f9410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f9411b;

    public C0658t(double d4, double d5) {
        this.f9410a = d4;
        this.f9411b = d5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0658t)) {
            return false;
        }
        C0658t c0658t = (C0658t) obj;
        return Double.compare(this.f9410a, c0658t.f9410a) == 0 && Double.compare(this.f9411b, c0658t.f9411b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f9411b) + (Double.hashCode(this.f9410a) * 31);
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.f9410a + ", _imaginary=" + this.f9411b + ')';
    }
}
