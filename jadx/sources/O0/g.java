package O0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2695a;

    public static final boolean a(int i4, int i5) {
        return i4 == i5;
    }

    public static String b(int i4) {
        if (a(i4, 1)) {
            return "Left";
        }
        if (a(i4, 2)) {
            return "Right";
        }
        if (a(i4, 3)) {
            return "Center";
        }
        if (a(i4, 4)) {
            return "Justify";
        }
        if (a(i4, 5)) {
            return "Start";
        }
        if (a(i4, 6)) {
            return "End";
        }
        return a(i4, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f2695a == ((g) obj).f2695a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2695a);
    }

    public final String toString() {
        return b(this.f2695a);
    }
}
