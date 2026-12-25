package p052n2;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static <T> T a(T t4) {
        t4.getClass();
        return t4;
    }

    public static void b(boolean z3, String str, Object... objArr) {
        if (!z3) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }
}
