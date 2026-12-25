package N1;

import A.A;
import A.G;
import E2.l;
import I0.E;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f2593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2595d;

    public a(Context context) {
        this.f2592a = context;
        Bitmap.Config config = S1.e.f3160a;
        double d4 = 0.2d;
        try {
            Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
            l.b(systemService);
            if (((ActivityManager) systemService).isLowRamDevice()) {
                d4 = 0.15d;
            }
        } catch (Exception unused) {
        }
        this.f2593b = d4;
        this.f2594c = true;
        this.f2595d = true;
    }

    public final d a() {
        G g4;
        i a3;
        int largeMemoryClass;
        int i4 = 0;
        j hVar = this.f2595d ? new h(0) : new E(3);
        if (this.f2594c) {
            double d4 = this.f2593b;
            if (d4 > 0.0d) {
                Context context = this.f2592a;
                Bitmap.Config config = S1.e.f3160a;
                try {
                    Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
                    l.b(systemService);
                    ActivityManager activityManager = (ActivityManager) systemService;
                    largeMemoryClass = (context.getApplicationInfo().flags & ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                } catch (Exception unused) {
                    largeMemoryClass = 256;
                }
                double d5 = 1024;
                i4 = (int) (d4 * ((double) largeMemoryClass) * d5 * d5);
            }
            if (i4 > 0) {
                a3 = new A(i4, hVar);
            } else {
                g4 = new G(13, hVar);
            }
            return new d(a3, hVar);
        }
        g4 = new G(13, hVar);
        a3 = g4;
        return new d(a3, hVar);
    }
}
