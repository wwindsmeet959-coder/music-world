package O0;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f2710c = new o(2, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f2711d = new o(1, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2713b;

    public o(int i4, boolean z3) {
        this.f2712a = i4;
        this.f2713b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f2712a == oVar.f2712a && this.f2713b == oVar.f2713b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2713b) + (Integer.hashCode(this.f2712a) * 31);
    }

    public final String toString() {
        if (equals(f2710c)) {
            return "TextMotion.Static";
        }
        return equals(f2711d) ? "TextMotion.Animated" : "Invalid";
    }
}
