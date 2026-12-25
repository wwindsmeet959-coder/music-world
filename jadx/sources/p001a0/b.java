package p001a0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5554a;

    public static final boolean a(int i4, int i5) {
        return i4 == i5;
    }

    public static String b(int i4) {
        if (a(i4, 1)) {
            return "Next";
        }
        if (a(i4, 2)) {
            return "Previous";
        }
        if (a(i4, 3)) {
            return "Left";
        }
        if (a(i4, 4)) {
            return "Right";
        }
        if (a(i4, 5)) {
            return "Up";
        }
        if (a(i4, 6)) {
            return "Down";
        }
        if (a(i4, 7)) {
            return "Enter";
        }
        return a(i4, 8) ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f5554a == ((b) obj).f5554a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5554a);
    }

    public final String toString() {
        return b(this.f5554a);
    }
}
