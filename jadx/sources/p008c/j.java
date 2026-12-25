package p008c;

import E2.l;
import F.t;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.ar.music.app.MainActivity;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class j implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7133d = SystemClock.uptimeMillis() + ((long) 10000);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f7134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MainActivity f7136g;

    public j(MainActivity mainActivity) {
        this.f7136g = mainActivity;
    }

    public final void a(View view) {
        if (this.f7135f) {
            return;
        }
        this.f7135f = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        l.e("runnable", runnable);
        this.f7134e = runnable;
        View decorView = this.f7136g.getWindow().getDecorView();
        l.d("window.decorView", decorView);
        if (!this.f7135f) {
            decorView.postOnAnimation(new t(7, this));
        } else if (l.a(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z3;
        Runnable runnable = this.f7134e;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f7133d) {
                this.f7135f = false;
                this.f7136g.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f7134e = null;
        r rVar = (r) this.f7136g.f7152j.getValue();
        synchronized (rVar.f7167b) {
            z3 = rVar.f7168c;
        }
        if (z3) {
            this.f7135f = false;
            this.f7136g.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7136g.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
