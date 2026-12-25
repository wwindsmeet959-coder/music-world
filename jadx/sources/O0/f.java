package O0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f2692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f2693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f[] f2694f;

    static {
        f fVar = new f("Ltr", 0);
        f2692d = fVar;
        f fVar2 = new f("Rtl", 1);
        f2693e = fVar2;
        f2694f = new f[]{fVar, fVar2};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f2694f.clone();
    }
}
