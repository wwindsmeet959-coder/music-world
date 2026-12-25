package J;

import android.os.Looper;

/* JADX INFO: renamed from: J.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0099b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f1986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f1987b = 0;

    static {
        long id;
        p064q2.a.d(C0097a.f1983f);
        try {
            id = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id = -1;
        }
        f1986a = id;
    }
}
