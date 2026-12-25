package p009c0;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7194a;

    public static final boolean a(int i4, int i5) {
        return i4 == i5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof B) {
            return this.f7194a == ((B) obj).f7194a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7194a);
    }

    public final String toString() {
        int i4 = this.f7194a;
        if (a(i4, 0)) {
            return "Argb8888";
        }
        if (a(i4, 1)) {
            return "Alpha8";
        }
        if (a(i4, 2)) {
            return "Rgb565";
        }
        if (a(i4, 3)) {
            return "F16";
        }
        return a(i4, 4) ? "Gpu" : "Unknown";
    }
}
