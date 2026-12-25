package Q1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f2899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f2900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f2901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f2902g;

    static {
        d dVar = new d("EXACT", 0);
        f2899d = dVar;
        d dVar2 = new d("INEXACT", 1);
        f2900e = dVar2;
        d dVar3 = new d("AUTOMATIC", 2);
        f2901f = dVar3;
        f2902g = new d[]{dVar, dVar2, dVar3};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f2902g.clone();
    }
}
