package J;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: J.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0135t0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC0135t0 f2114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC0135t0 f2115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC0135t0 f2116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC0135t0 f2117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC0135t0 f2118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC0135t0 f2119i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ EnumC0135t0[] f2120j;

    static {
        EnumC0135t0 enumC0135t0 = new EnumC0135t0("ShutDown", 0);
        f2114d = enumC0135t0;
        EnumC0135t0 enumC0135t1 = new EnumC0135t0("ShuttingDown", 1);
        f2115e = enumC0135t1;
        EnumC0135t0 enumC0135t2 = new EnumC0135t0("Inactive", 2);
        f2116f = enumC0135t2;
        EnumC0135t0 enumC0135t3 = new EnumC0135t0("InactivePendingWork", 3);
        f2117g = enumC0135t3;
        EnumC0135t0 enumC0135t4 = new EnumC0135t0("Idle", 4);
        f2118h = enumC0135t4;
        EnumC0135t0 enumC0135t5 = new EnumC0135t0("PendingWork", 5);
        f2119i = enumC0135t5;
        f2120j = new EnumC0135t0[]{enumC0135t0, enumC0135t1, enumC0135t2, enumC0135t3, enumC0135t4, enumC0135t5};
    }

    public static EnumC0135t0 valueOf(String str) {
        return (EnumC0135t0) Enum.valueOf(EnumC0135t0.class, str);
    }

    public static EnumC0135t0[] values() {
        return (EnumC0135t0[]) f2120j.clone();
    }
}
