package J0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f2276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f2277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y f2278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y f2279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ y[] f2280h;

    static {
        y yVar = new y("StartInput", 0);
        f2276d = yVar;
        y yVar2 = new y("StopInput", 1);
        f2277e = yVar2;
        y yVar3 = new y("ShowKeyboard", 2);
        f2278f = yVar3;
        y yVar4 = new y("HideKeyboard", 3);
        f2279g = yVar4;
        f2280h = new y[]{yVar, yVar2, yVar3, yVar4};
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f2280h.clone();
    }
}
