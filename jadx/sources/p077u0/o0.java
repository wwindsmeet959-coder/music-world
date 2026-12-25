package p077u0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o0 f11359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o0 f11360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o0 f11361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o0[] f11362g;

    static {
        o0 o0Var = new o0("ContinueTraversal", 0);
        f11359d = o0Var;
        o0 o0Var2 = new o0("SkipSubtreeAndContinueTraversal", 1);
        f11360e = o0Var2;
        o0 o0Var3 = new o0("CancelTraversal", 2);
        f11361f = o0Var3;
        f11362g = new o0[]{o0Var, o0Var2, o0Var3};
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f11362g.clone();
    }
}
