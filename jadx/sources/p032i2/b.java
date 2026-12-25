package p032i2;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Thread f8571a;

    public static void a() {
        if (!b()) {
            throw new IllegalStateException("Must be called on the Main thread.");
        }
    }

    public static boolean b() {
        if (f8571a == null) {
            f8571a = Looper.getMainLooper().getThread();
        }
        return Thread.currentThread() == f8571a;
    }
}
