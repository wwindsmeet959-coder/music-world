package Q1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f2904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f2905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f[] f2906f;

    static {
        f fVar = new f("FILL", 0);
        f2904d = fVar;
        f fVar2 = new f("FIT", 1);
        f2905e = fVar2;
        f2906f = new f[]{fVar, fVar2};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f2906f.clone();
    }
}
