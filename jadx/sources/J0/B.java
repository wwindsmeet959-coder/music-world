package J0;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f2203e;

    public /* synthetic */ B(Runnable runnable, int i4) {
        this.f2202d = i4;
        this.f2203e = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j4) {
        switch (this.f2202d) {
            case 0:
                this.f2203e.run();
                break;
            default:
                this.f2203e.run();
                break;
        }
    }
}
