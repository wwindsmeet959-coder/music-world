package X0;

import P1.n;
import android.os.Build;
import android.os.Trace;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.support.v4.media.session.b f5240a;

    static {
        l.q("TypefaceCompat static init");
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            f5240a = new h();
        } else if (i4 >= 28) {
            f5240a = new g();
        } else {
            f5240a = new f();
        }
        new n(3);
        Trace.endSection();
    }
}
