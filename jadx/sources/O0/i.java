package O0;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2700a;

    public static final boolean a(int i4, int i5) {
        return i4 == i5;
    }

    public static String b(int i4) {
        if (a(i4, 1)) {
            return "Ltr";
        }
        if (a(i4, 2)) {
            return "Rtl";
        }
        if (a(i4, 3)) {
            return "Content";
        }
        if (a(i4, 4)) {
            return "ContentOrLtr";
        }
        if (a(i4, 5)) {
            return "ContentOrRtl";
        }
        return a(i4, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f2700a == ((i) obj).f2700a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2700a);
    }

    public final String toString() {
        return b(this.f2700a);
    }
}
