package I0;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1763a;

    public static final boolean a(int i4, int i5) {
        return i4 == i5;
    }

    public static String b(int i4) {
        if (a(i4, 0)) {
            return "Normal";
        }
        return a(i4, 1) ? "Italic" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            return this.f1763a == ((s) obj).f1763a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1763a);
    }

    public final String toString() {
        return b(this.f1763a);
    }
}
