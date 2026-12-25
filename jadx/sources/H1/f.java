package H1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f1464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f1465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f1466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f1467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ f[] f1468h;

    static {
        f fVar = new f("MEMORY_CACHE", 0);
        f1464d = fVar;
        f fVar2 = new f("MEMORY", 1);
        f1465e = fVar2;
        f fVar3 = new f("DISK", 2);
        f1466f = fVar3;
        f fVar4 = new f("NETWORK", 3);
        f1467g = fVar4;
        f1468h = new f[]{fVar, fVar2, fVar3, fVar4};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f1468h.clone();
    }
}
