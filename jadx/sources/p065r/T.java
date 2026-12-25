package p065r;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final T f10318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final T f10319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ T[] f10320f;

    static {
        T t4 = new T("Vertical", 0);
        f10318d = t4;
        T t5 = new T("Horizontal", 1);
        f10319e = t5;
        f10320f = new T[]{t4, t5};
    }

    public static T valueOf(String str) {
        return (T) Enum.valueOf(T.class, str);
    }

    public static T[] values() {
        return (T[]) f10320f.clone();
    }
}
