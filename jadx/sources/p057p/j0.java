package p057p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j0 f9892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j0 f9893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ j0[] f9894f;

    static {
        j0 j0Var = new j0("Default", 0);
        f9892d = j0Var;
        j0 j0Var2 = new j0("UserInput", 1);
        f9893e = j0Var2;
        f9894f = new j0[]{j0Var, j0Var2, new j0("PreventUserInput", 2)};
    }

    public static j0 valueOf(String str) {
        return (j0) Enum.valueOf(j0.class, str);
    }

    public static j0[] values() {
        return (j0[]) f9894f.clone();
    }
}
