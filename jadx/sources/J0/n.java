package J0;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2253a;

    public static final boolean a(int i4, int i5) {
        return i4 == i5;
    }

    public static String b(int i4) {
        if (a(i4, -1)) {
            return "Unspecified";
        }
        if (a(i4, 0)) {
            return "None";
        }
        if (a(i4, 1)) {
            return "Characters";
        }
        if (a(i4, 2)) {
            return "Words";
        }
        return a(i4, 3) ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f2253a == ((n) obj).f2253a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2253a);
    }

    public final String toString() {
        return b(this.f2253a);
    }
}
