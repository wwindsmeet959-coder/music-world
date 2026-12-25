package T2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final H f3425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final H f3426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final H f3427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ H[] f3428g;

    static {
        H h4 = new H("START", 0);
        f3425d = h4;
        H h5 = new H("STOP", 1);
        f3426e = h5;
        H h6 = new H("STOP_AND_RESET_REPLAY_CACHE", 2);
        f3427f = h6;
        f3428g = new H[]{h4, h5, h6};
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f3428g.clone();
    }
}
