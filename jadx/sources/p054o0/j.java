package p054o0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f9473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f9474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j f9475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j[] f9476g;

    static {
        j jVar = new j("Initial", 0);
        f9473d = jVar;
        j jVar2 = new j("Main", 1);
        f9474e = jVar2;
        j jVar3 = new j("Final", 2);
        f9475f = jVar3;
        f9476g = new j[]{jVar, jVar2, jVar3};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f9476g.clone();
    }
}
