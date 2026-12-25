package V1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class C1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1 f3757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1 f3758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1 f3759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1 f3760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1 f3761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ C1[] f3762i;

    static {
        C1 c4 = new C1("LIKED", 0);
        f3757d = c4;
        C1 c5 = new C1("PLAYLISTS", 1);
        f3758e = c5;
        C1 c6 = new C1("ALBUMS", 2);
        f3759f = c6;
        C1 c7 = new C1("ARTISTS", 3);
        f3760g = c7;
        C1 c8 = new C1("DOWNLOADS", 4);
        f3761h = c8;
        f3762i = new C1[]{c4, c5, c6, c7, c8};
    }

    public static C1 valueOf(String str) {
        return (C1) Enum.valueOf(C1.class, str);
    }

    public static C1[] values() {
        return (C1[]) f3762i.clone();
    }
}
