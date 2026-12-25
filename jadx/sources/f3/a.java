package f3;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f7904a;

    static {
        Object objB;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            E2.l.d("getProperty(...)", property);
            objB = N2.v.t0(property);
        } catch (Throwable th) {
            objB = p064q2.a.b(th);
        }
        if (objB instanceof p064q2.k) {
            objB = null;
        }
        Integer num = (Integer) objB;
        f7904a = num != null ? num.intValue() : 2097152;
    }
}
