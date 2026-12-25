package O0;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f2707c = new n(p3.l.M(0), p3.l.M(0));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2709b;

    public n(long j4, long j5) {
        this.f2708a = j4;
        this.f2709b = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return P0.m.a(this.f2708a, nVar.f2708a) && P0.m.a(this.f2709b, nVar.f2709b);
    }

    public final int hashCode() {
        P0.n[] nVarArr = P0.m.f2775b;
        return Long.hashCode(this.f2709b) + (Long.hashCode(this.f2708a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) P0.m.d(this.f2708a)) + ", restLine=" + ((Object) P0.m.d(this.f2709b)) + ')';
    }
}
