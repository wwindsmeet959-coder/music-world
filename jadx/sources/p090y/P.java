package p090y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final P f12354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final P f12355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final P f12356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ P[] f12357g;

    static {
        P p4 = new P("None", 0);
        f12354d = p4;
        P p5 = new P("Selection", 1);
        f12355e = p5;
        P p6 = new P("Cursor", 2);
        f12356f = p6;
        f12357g = new P[]{p4, p5, p6};
    }

    public static P valueOf(String str) {
        return (P) Enum.valueOf(P.class, str);
    }

    public static P[] values() {
        return (P[]) f12357g.clone();
    }
}
