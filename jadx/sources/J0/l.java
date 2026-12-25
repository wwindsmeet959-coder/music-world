package J0;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2245a;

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
            return "Default";
        }
        if (a(i4, 2)) {
            return "Go";
        }
        if (a(i4, 3)) {
            return "Search";
        }
        if (a(i4, 4)) {
            return "Send";
        }
        if (a(i4, 5)) {
            return "Previous";
        }
        if (a(i4, 6)) {
            return "Next";
        }
        return a(i4, 7) ? "Done" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f2245a == ((l) obj).f2245a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2245a);
    }

    public final String toString() {
        return b(this.f2245a);
    }
}
