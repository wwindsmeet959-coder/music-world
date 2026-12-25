package p025g2;

import E2.l;
import android.content.Context;
import p021f2.a;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f7970a = new b();

    private b() {
    }

    public static final <T> T a(Context context, Class<T> cls) {
        l.e("context", context);
        l.e("entryPoint", cls);
        return (T) a.a(p032i2.a.a(context.getApplicationContext()), cls);
    }
}
