package P0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f2771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f2772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k[] f2773f;

    static {
        k kVar = new k("Ltr", 0);
        f2771d = kVar;
        k kVar2 = new k("Rtl", 1);
        f2772e = kVar2;
        f2773f = new k[]{kVar, kVar2};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f2773f.clone();
    }
}
