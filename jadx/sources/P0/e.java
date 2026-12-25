package P0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2761d;

    public static final boolean a(float f4, float f5) {
        return Float.compare(f4, f5) == 0;
    }

    public static String b(float f4) {
        if (Float.isNaN(f4)) {
            return "Dp.Unspecified";
        }
        return f4 + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f2761d, ((e) obj).f2761d);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return Float.compare(this.f2761d, ((e) obj).f2761d) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2761d);
    }

    public final String toString() {
        return b(this.f2761d);
    }
}
