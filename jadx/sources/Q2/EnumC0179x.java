package Q2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Q2.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0179x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC0179x f2996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC0179x f2997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC0179x f2998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC0179x f2999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ EnumC0179x[] f3000h;

    static {
        EnumC0179x enumC0179x = new EnumC0179x("DEFAULT", 0);
        f2996d = enumC0179x;
        EnumC0179x enumC0179x2 = new EnumC0179x("LAZY", 1);
        f2997e = enumC0179x2;
        EnumC0179x enumC0179x3 = new EnumC0179x("ATOMIC", 2);
        f2998f = enumC0179x3;
        EnumC0179x enumC0179x4 = new EnumC0179x("UNDISPATCHED", 3);
        f2999g = enumC0179x4;
        f3000h = new EnumC0179x[]{enumC0179x, enumC0179x2, enumC0179x3, enumC0179x4};
    }

    public static EnumC0179x valueOf(String str) {
        return (EnumC0179x) Enum.valueOf(EnumC0179x.class, str);
    }

    public static EnumC0179x[] values() {
        return (EnumC0179x[]) f3000h.clone();
    }
}
