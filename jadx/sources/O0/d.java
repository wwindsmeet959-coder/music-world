package O0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f2686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f2687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f2688c;

    static {
        a(0.0f);
        a(0.5f);
        f2686a = 0.5f;
        a(-1.0f);
        f2687b = -1.0f;
        a(1.0f);
        f2688c = 1.0f;
    }

    public static void a(float f4) {
        if ((0.0f > f4 || f4 > 1.0f) && f4 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }
}
