package androidx.datastore.preferences.protobuf;

import java.util.Collections;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0394m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile C0394m f6111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0394m f6112b;

    static {
        C0394m c0394m = new C0394m();
        Collections.emptyMap();
        f6112b = c0394m;
    }

    public static C0394m a() {
        C0394m c0394m = f6111a;
        if (c0394m == null) {
            synchronized (C0394m.class) {
                try {
                    c0394m = f6111a;
                    if (c0394m == null) {
                        Class cls = AbstractC0393l.f6109a;
                        C0394m c0394m2 = null;
                        if (cls != null) {
                            try {
                                c0394m2 = (C0394m) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (c0394m2 == null) {
                            c0394m2 = f6112b;
                        }
                        f6111a = c0394m2;
                        c0394m = c0394m2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c0394m;
    }
}
