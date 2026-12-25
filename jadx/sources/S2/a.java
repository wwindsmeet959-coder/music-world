package S2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f3183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f3184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f3185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f3186g;

    static {
        a aVar = new a("SUSPEND", 0);
        f3183d = aVar;
        a aVar2 = new a("DROP_OLDEST", 1);
        f3184e = aVar2;
        a aVar3 = new a("DROP_LATEST", 2);
        f3185f = aVar3;
        f3186g = new a[]{aVar, aVar2, aVar3};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f3186g.clone();
    }
}
