package p049n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f9062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f9063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f9064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ l[] f9065g;

    static {
        l lVar = new l("PreEnter", 0);
        f9062d = lVar;
        l lVar2 = new l("Visible", 1);
        f9063e = lVar2;
        l lVar3 = new l("PostExit", 2);
        f9064f = lVar3;
        f9065g = new l[]{lVar, lVar2, lVar3};
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f9065g.clone();
    }
}
