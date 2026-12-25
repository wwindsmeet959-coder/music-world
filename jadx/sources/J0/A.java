package J0;

import android.view.Choreographer;
import androidx.media3.common.util.HandlerWrapper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Executor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2201e;

    public /* synthetic */ A(int i4, Object obj) {
        this.f2200d = i4;
        this.f2201e = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f2200d) {
            case 0:
                ((Choreographer) this.f2201e).postFrameCallback(new B(runnable, 0));
                break;
            default:
                ((HandlerWrapper) this.f2201e).post(runnable);
                break;
        }
    }
}
