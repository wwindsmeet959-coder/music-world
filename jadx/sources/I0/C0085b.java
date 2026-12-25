package I0;

import android.content.Context;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: I0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0085b implements p047m1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1726a;

    public C0085b(Context context, int i4) {
        switch (i4) {
            case 1:
                this.f1726a = context.getApplicationContext();
                break;
            default:
                this.f1726a = context.getApplicationContext();
                break;
        }
    }

    @Override // p047m1.g
    public void a(p013d1.L l4) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new androidx.media3.common.util.d("EmojiCompatInitializer", 2));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new androidx.media3.common.util.c(this, l4, threadPoolExecutor, 5));
    }

    public Typeface b(C0084a c0084a) {
        if (!(c0084a instanceof C0084a)) {
            return null;
        }
        c0084a.getClass();
        if (!(c0084a instanceof C0084a)) {
            c0084a = null;
        }
        if (c0084a == null) {
            return null;
        }
        if (!c0084a.f1722d && c0084a.f1723e == null) {
            c0084a.f1723e = G.f1709a.a(c0084a.f1724f, c0084a.f1725g, this.f1726a, c0084a.f1719a);
        }
        c0084a.f1722d = true;
        return c0084a.f1723e;
    }
}
