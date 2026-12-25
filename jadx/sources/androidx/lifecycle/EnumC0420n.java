package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.lifecycle.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0420n {
    private static final /* synthetic */ EnumC0420n[] $VALUES;
    public static final C0418l Companion;
    public static final EnumC0420n ON_ANY;
    public static final EnumC0420n ON_CREATE;
    public static final EnumC0420n ON_DESTROY;
    public static final EnumC0420n ON_PAUSE;
    public static final EnumC0420n ON_RESUME;
    public static final EnumC0420n ON_START;
    public static final EnumC0420n ON_STOP;

    static {
        EnumC0420n enumC0420n = new EnumC0420n("ON_CREATE", 0);
        ON_CREATE = enumC0420n;
        EnumC0420n enumC0420n2 = new EnumC0420n("ON_START", 1);
        ON_START = enumC0420n2;
        EnumC0420n enumC0420n3 = new EnumC0420n("ON_RESUME", 2);
        ON_RESUME = enumC0420n3;
        EnumC0420n enumC0420n4 = new EnumC0420n("ON_PAUSE", 3);
        ON_PAUSE = enumC0420n4;
        EnumC0420n enumC0420n5 = new EnumC0420n("ON_STOP", 4);
        ON_STOP = enumC0420n5;
        EnumC0420n enumC0420n6 = new EnumC0420n("ON_DESTROY", 5);
        ON_DESTROY = enumC0420n6;
        EnumC0420n enumC0420n7 = new EnumC0420n("ON_ANY", 6);
        ON_ANY = enumC0420n7;
        $VALUES = new EnumC0420n[]{enumC0420n, enumC0420n2, enumC0420n3, enumC0420n4, enumC0420n5, enumC0420n6, enumC0420n7};
        Companion = new C0418l();
    }

    public static EnumC0420n valueOf(String str) {
        return (EnumC0420n) Enum.valueOf(EnumC0420n.class, str);
    }

    public static EnumC0420n[] values() {
        return (EnumC0420n[]) $VALUES.clone();
    }

    public final EnumC0421o a() {
        switch (AbstractC0419m.f6246a[ordinal()]) {
            case 1:
            case 2:
                return EnumC0421o.f6249f;
            case 3:
            case 4:
                return EnumC0421o.f6250g;
            case 5:
                return EnumC0421o.f6251h;
            case 6:
                return EnumC0421o.f6247d;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
