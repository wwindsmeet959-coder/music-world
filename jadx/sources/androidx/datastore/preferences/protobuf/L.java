package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K f6009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final K f6010b;

    static {
        K k4 = null;
        try {
            k4 = (K) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f6009a = k4;
        f6010b = new K();
    }
}
