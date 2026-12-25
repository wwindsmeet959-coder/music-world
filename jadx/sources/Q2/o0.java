package Q2;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f2979a = new ThreadLocal();

    public static M a() {
        ThreadLocal threadLocal = f2979a;
        M m4 = (M) threadLocal.get();
        if (m4 != null) {
            return m4;
        }
        C0160d c0160d = new C0160d(Thread.currentThread());
        threadLocal.set(c0160d);
        return c0160d;
    }
}
