package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0396o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0395n f6114a = new C0395n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0395n f6115b;

    static {
        C0395n c0395n = null;
        try {
            c0395n = (C0395n) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f6115b = c0395n;
    }
}
