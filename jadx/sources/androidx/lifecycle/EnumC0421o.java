package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0421o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC0421o f6247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC0421o f6248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC0421o f6249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC0421o f6250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC0421o f6251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ EnumC0421o[] f6252i;

    static {
        EnumC0421o enumC0421o = new EnumC0421o("DESTROYED", 0);
        f6247d = enumC0421o;
        EnumC0421o enumC0421o2 = new EnumC0421o("INITIALIZED", 1);
        f6248e = enumC0421o2;
        EnumC0421o enumC0421o3 = new EnumC0421o("CREATED", 2);
        f6249f = enumC0421o3;
        EnumC0421o enumC0421o4 = new EnumC0421o("STARTED", 3);
        f6250g = enumC0421o4;
        EnumC0421o enumC0421o5 = new EnumC0421o("RESUMED", 4);
        f6251h = enumC0421o5;
        f6252i = new EnumC0421o[]{enumC0421o, enumC0421o2, enumC0421o3, enumC0421o4, enumC0421o5};
    }

    public static EnumC0421o valueOf(String str) {
        return (EnumC0421o) Enum.valueOf(EnumC0421o.class, str);
    }

    public static EnumC0421o[] values() {
        return (EnumC0421o[]) f6252i.clone();
    }
}
