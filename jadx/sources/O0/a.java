package O0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2682a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Float.compare(this.f2682a, ((a) obj).f2682a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2682a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f2682a + ')';
    }
}
