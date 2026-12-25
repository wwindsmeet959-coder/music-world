package J;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f1937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1938b;

    public Q(Integer num, Object obj) {
        this.f1937a = num;
        this.f1938b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q4 = (Q) obj;
        return this.f1937a.equals(q4.f1937a) && E2.l.a(this.f1938b, q4.f1938b);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.f1937a.hashCode() * 31;
        Object obj = this.f1938b;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        return iHashCode + iHashCode2;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f1937a + ", right=" + this.f1938b + ')';
    }
}
