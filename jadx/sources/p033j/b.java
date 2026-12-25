package p033j;

import p013d1.S;

/* JADX INFO: loaded from: classes.dex */
public final class b extends S {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile b f8581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f8582c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f8583a = new d();

    public static b u() {
        if (f8581b != null) {
            return f8581b;
        }
        synchronized (b.class) {
            try {
                if (f8581b == null) {
                    f8581b = new b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f8581b;
    }
}
