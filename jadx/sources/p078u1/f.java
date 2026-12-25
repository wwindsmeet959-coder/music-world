package p078u1;

import android.content.Context;
import androidx.media3.exoplayer.offline.a;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f11416e;

    public /* synthetic */ f(Context context, int i4) {
        this.f11415d = i4;
        this.f11416e = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f11415d) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new f(this.f11416e, 1));
                break;
            default:
                e.s(this.f11416e, new a(), e.f11405a, false);
                break;
        }
    }
}
