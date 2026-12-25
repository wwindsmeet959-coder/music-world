package p090y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O f12350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O f12351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O f12352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ O[] f12353g;

    static {
        O o4 = new O("Cursor", 0);
        f12350d = o4;
        O o5 = new O("SelectionStart", 1);
        f12351e = o5;
        O o6 = new O("SelectionEnd", 2);
        f12352f = o6;
        f12353g = new O[]{o4, o5, o6};
    }

    public static O valueOf(String str) {
        return (O) Enum.valueOf(O.class, str);
    }

    public static O[] values() {
        return (O[]) f12353g.clone();
    }
}
