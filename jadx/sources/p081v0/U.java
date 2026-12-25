package p081v0;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class U implements Choreographer.FrameCallback, Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V f11826d;

    public U(V v4) {
        this.f11826d = v4;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j4) {
        this.f11826d.f11832g.removeCallbacks(this);
        V.V(this.f11826d);
        V v4 = this.f11826d;
        synchronized (v4.f11833h) {
            if (v4.f11838m) {
                v4.f11838m = false;
                ArrayList arrayList = v4.f11835j;
                v4.f11835j = v4.f11836k;
                v4.f11836k = arrayList;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((Choreographer.FrameCallback) arrayList.get(i4)).doFrame(j4);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        V.V(this.f11826d);
        V v4 = this.f11826d;
        synchronized (v4.f11833h) {
            if (v4.f11835j.isEmpty()) {
                v4.f11831f.removeFrameCallback(this);
                v4.f11838m = false;
            }
        }
    }
}
