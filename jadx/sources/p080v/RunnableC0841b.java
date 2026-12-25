package p080v;

import J.A0;
import L.d;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;

/* JADX INFO: renamed from: v.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0841b implements S, A0, Runnable, Choreographer.FrameCallback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static long f11590j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f11591d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11593f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11595h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f11596i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f11592e = new d(new P[16]);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Choreographer f11594g = Choreographer.getInstance();

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    public RunnableC0841b(View view) {
        float refreshRate;
        this.f11591d = view;
        if (f11590j == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            f11590j = (long) (1000000000 / refreshRate);
        }
    }

    @Override // J.A0
    public final void a() {
        this.f11595h = true;
    }

    @Override // J.A0
    public final void c() {
    }

    @Override // J.A0
    public final void d() {
        this.f11595h = false;
        this.f11591d.removeCallbacks(this);
        this.f11594g.removeFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j4) {
        if (this.f11595h) {
            this.f11596i = j4;
            this.f11591d.post(this);
        }
    }

    @Override // p080v.S
    public final void e(P p4) {
        this.f11592e.c(p4);
        if (this.f11593f) {
            return;
        }
        this.f11593f = true;
        this.f11591d.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = this.f11592e;
        if (dVar.l() || !this.f11593f || !this.f11595h || this.f11591d.getWindowVisibility() != 0) {
            this.f11593f = false;
            return;
        }
        C0840a c0840a = new C0840a(this.f11596i + f11590j);
        boolean z3 = false;
        while (dVar.m() && !z3) {
            if (c0840a.a() <= 0 || ((P) dVar.f2476d[0]).b(c0840a)) {
                z3 = true;
            } else {
                dVar.o(0);
            }
        }
        if (z3) {
            this.f11594g.postFrameCallback(this);
        } else {
            this.f11593f = false;
        }
    }
}
