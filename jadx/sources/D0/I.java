package D0;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f625b = p046m0.d.p(0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f626c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f627a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.A.s(java.util.List):J0.w, J0.j.c():D0.I, J0.w.<init>(D0.g, long, D0.I):void, y.b0.<init>(y.l0, J.s0, v0.I0):void, y.b0.e(long):void, y.b0.f(long):void] */
    public /* synthetic */ I(long j4) {
        this.f627a = j4;
    }

    public static final boolean a(long j4, long j5) {
        return j4 == j5;
    }

    public static final boolean b(long j4) {
        return ((int) (j4 >> 32)) == ((int) (j4 & 4294967295L));
    }

    public static final int c(long j4) {
        return d(j4) - e(j4);
    }

    public static final int d(long j4) {
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        return i4 > i5 ? i4 : i5;
    }

    public static final int e(long j4) {
        int i4 = (int) (j4 >> 32);
        int i5 = (int) (j4 & 4294967295L);
        return i4 > i5 ? i5 : i4;
    }

    public static final boolean f(long j4) {
        return ((int) (j4 >> 32)) > ((int) (j4 & 4294967295L));
    }

    public static String g(long j4) {
        StringBuilder sb = new StringBuilder("TextRange(");
        sb.append((int) (j4 >> 32));
        sb.append(", ");
        return B.j.l(sb, (int) (j4 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof I) {
            return this.f627a == ((I) obj).f627a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f627a);
    }

    public final String toString() {
        return g(this.f627a);
    }
}
