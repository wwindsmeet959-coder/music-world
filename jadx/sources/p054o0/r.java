package p054o0;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9487a;

    public static final boolean a(long j4, long j5) {
        return j4 == j5;
    }

    public static String b(long j4) {
        return "PointerId(value=" + j4 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f9487a == ((r) obj).f9487a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9487a);
    }

    public final String toString() {
        return b(this.f9487a);
    }
}
