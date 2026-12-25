package p047m1;

import B.j;
import F.t;
import I0.E;
import N1.h;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import androidx.media3.common.util.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p002a1.b;
import p002a1.c;
import p013d1.L;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class n implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f8981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f8982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f8984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ThreadPoolExecutor f8985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f8986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public L f8987h;

    public n(Context context, c cVar) {
        E e4 = o.f8988d;
        this.f8983d = new Object();
        l.w("Context cannot be null", context);
        this.f8980a = context.getApplicationContext();
        this.f8981b = cVar;
        this.f8982c = e4;
    }

    @Override // p047m1.g
    public final void a(L l4) {
        synchronized (this.f8983d) {
            this.f8987h = l4;
        }
        synchronized (this.f8983d) {
            try {
                if (this.f8987h == null) {
                    return;
                }
                if (this.f8985f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new d("emojiCompat", 2));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f8986g = threadPoolExecutor;
                    this.f8985f = threadPoolExecutor;
                }
                this.f8985f.execute(new t(10, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f8983d) {
            try {
                this.f8987h = null;
                Handler handler = this.f8984e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f8984e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f8986g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f8985f = null;
                this.f8986g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final p002a1.d c() {
        try {
            E e4 = this.f8982c;
            Context context = this.f8980a;
            c cVar = this.f8981b;
            e4.getClass();
            Object[] objArr = {cVar};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            h hVarA = b.a(context, Collections.unmodifiableList(arrayList));
            int i4 = hVarA.f2611e;
            if (i4 != 0) {
                throw new RuntimeException(j.j("fetchFonts failed (", ")", i4));
            }
            p002a1.d[] dVarArr = (p002a1.d[]) ((List) hVarA.f2612f).get(0);
            if (dVarArr == null || dVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return dVarArr[0];
        } catch (PackageManager.NameNotFoundException e5) {
            throw new RuntimeException("provider not found", e5);
        }
    }
}
