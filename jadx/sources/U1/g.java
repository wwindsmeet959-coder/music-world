package U1;

import V1.A;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.FrameMetrics;
import android.view.Window;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final f Companion = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f3561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f3562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p067r2.j f3563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f3566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3571k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f3572l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f3573m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e f3574n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public A f3575o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final d f3576p;

    /* JADX WARN: Type inference failed for: r2v4, types: [U1.d] */
    public g(Activity activity) {
        E2.l.e("activity", activity);
        this.f3561a = activity;
        this.f3562b = new Handler(Looper.getMainLooper());
        p067r2.j jVar = new p067r2.j();
        jVar.f10567e = new Object[600];
        this.f3563c = jVar;
        this.f3570j = 60.0f;
        this.f3576p = new Window.OnFrameMetricsAvailableListener() { // from class: U1.d
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i4) {
                long metric = frameMetrics.getMetric(8);
                if (metric <= 0) {
                    return;
                }
                long jNanoTime = System.nanoTime();
                g gVar = this.f3559a;
                long j4 = gVar.f3572l;
                gVar.f3572l = jNanoTime;
                gVar.f3569i++;
                if (j4 == 0 || jNanoTime - j4 > 250000000) {
                    gVar.b(jNanoTime);
                } else {
                    gVar.a(jNanoTime, metric / 1000000.0f, b.METRICS);
                }
            }
        };
    }

    public final void a(long j4, float f4, b bVar) {
        Object objB;
        if (this.f3564d == 0) {
            b(j4);
        }
        float fY = 1000.0f / E1.b.y(this.f3570j, 30.0f);
        this.f3566f++;
        if (f4 > 1.15f * fY) {
            this.f3567g++;
        }
        if (f4 > fY * 2.0f) {
            this.f3568h++;
        }
        p067r2.j jVar = this.f3563c;
        if (jVar.f10568f >= 600) {
            jVar.removeFirst();
        }
        jVar.addLast(Float.valueOf(f4));
        if (j4 - this.f3565e >= 4000000000L) {
            try {
                Display display = this.f3561a.getDisplay();
                objB = Float.valueOf(display != null ? display.getRefreshRate() : this.f3570j);
            } catch (Throwable th) {
                objB = p064q2.a.b(th);
            }
            Object objValueOf = Float.valueOf(this.f3570j);
            if (objB instanceof p064q2.k) {
                objB = objValueOf;
            }
            this.f3570j = ((Number) objB).floatValue();
            double d4 = (j4 - this.f3564d) / 1.0E9d;
            if (d4 < 0.001d) {
                d4 = 0.001d;
            }
            List listS = p067r2.l.S(jVar);
            float fFloatValue = listS.isEmpty() ? 0.0f : ((Number) listS.get(E1.b.C((int) ((listS.size() - 1) * 0.95f), 0, listS.size() - 1))).floatValue();
            Float f5 = (Float) p067r2.l.O(listS);
            float fFloatValue2 = f5 != null ? f5.floatValue() : 0.0f;
            long j5 = this.f3566f;
            c cVar = new c(j5, this.f3567g, this.f3568h, (float) (j5 / d4), fFloatValue, fFloatValue2, this.f3570j, (float) d4, bVar);
            A a3 = this.f3575o;
            if (a3 != null) {
                a3.invoke(cVar);
            }
            b(j4);
        }
    }

    public final void b(long j4) {
        this.f3564d = j4;
        this.f3565e = j4;
        this.f3566f = 0L;
        this.f3567g = 0L;
        this.f3568h = 0L;
        this.f3563c.clear();
    }
}
