package B0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f253a;

    public static final boolean a(int i4, int i5) {
        return i4 == i5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f253a == ((f) obj).f253a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f253a);
    }

    public final String toString() {
        int i4 = this.f253a;
        if (a(i4, 0)) {
            return "Button";
        }
        if (a(i4, 1)) {
            return "Checkbox";
        }
        if (a(i4, 2)) {
            return "Switch";
        }
        if (a(i4, 3)) {
            return "RadioButton";
        }
        if (a(i4, 4)) {
            return "Tab";
        }
        if (a(i4, 5)) {
            return "Image";
        }
        return a(i4, 6) ? "DropdownList" : "Unknown";
    }
}
