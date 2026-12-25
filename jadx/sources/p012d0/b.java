package p012d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f7410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f7411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f7412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f7413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f7414e = 0;

    static {
        long j4 = 3;
        long j5 = j4 << 32;
        f7410a = (((long) 0) & 4294967295L) | j5;
        f7411b = (((long) 1) & 4294967295L) | j5;
        f7412c = j5 | (((long) 2) & 4294967295L);
        f7413d = (j4 & 4294967295L) | (((long) 4) << 32);
    }

    public static final boolean a(long j4, long j5) {
        return j4 == j5;
    }

    public static String b(long j4) {
        if (a(j4, f7410a)) {
            return "Rgb";
        }
        if (a(j4, f7411b)) {
            return "Xyz";
        }
        if (a(j4, f7412c)) {
            return "Lab";
        }
        return a(j4, f7413d) ? "Cmyk" : "Unknown";
    }
}
