package J0;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2254a;

    public static final boolean a(int i4, int i5) {
        return i4 == i5;
    }

    public static String b(int i4) {
        if (a(i4, 0)) {
            return "Unspecified";
        }
        if (a(i4, 1)) {
            return "Text";
        }
        if (a(i4, 2)) {
            return "Ascii";
        }
        if (a(i4, 3)) {
            return "Number";
        }
        if (a(i4, 4)) {
            return "Phone";
        }
        if (a(i4, 5)) {
            return "Uri";
        }
        if (a(i4, 6)) {
            return "Email";
        }
        if (a(i4, 7)) {
            return "Password";
        }
        if (a(i4, 8)) {
            return "NumberPassword";
        }
        return a(i4, 9) ? "Decimal" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f2254a == ((o) obj).f2254a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2254a);
    }

    public final String toString() {
        return b(this.f2254a);
    }
}
