package p042l0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8820a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f8820a == ((a) obj).f8820a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8820a);
    }

    public final String toString() {
        int i4 = this.f8820a;
        if (i4 == 1) {
            return "Touch";
        }
        return i4 == 2 ? "Keyboard" : "Error";
    }
}
