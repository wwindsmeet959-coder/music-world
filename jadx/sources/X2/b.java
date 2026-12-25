package X2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f5264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f5265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f5266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f5267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f5268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ b[] f5269i;

    static {
        b bVar = new b("CPU_ACQUIRED", 0);
        f5264d = bVar;
        b bVar2 = new b("BLOCKING", 1);
        f5265e = bVar2;
        b bVar3 = new b("PARKING", 2);
        f5266f = bVar3;
        b bVar4 = new b("DORMANT", 3);
        f5267g = bVar4;
        b bVar5 = new b("TERMINATED", 4);
        f5268h = bVar5;
        f5269i = new b[]{bVar, bVar2, bVar3, bVar4, bVar5};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f5269i.clone();
    }
}
