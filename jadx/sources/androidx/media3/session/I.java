package androidx.media3.session;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6723e;

    public /* synthetic */ I(int i4, Object obj) {
        this.f6722d = i4;
        this.f6723e = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6722d) {
            case 0:
                ((MediaControllerImplBase) this.f6723e).lambda$release$4();
                break;
            case 1:
                ((SequencedFutureManager) this.f6723e).release();
                break;
            case 2:
                ((MediaController) this.f6723e).release();
                break;
            case 3:
                ((MediaSessionService) this.f6723e).lambda$onForegroundServiceStartNotAllowedException$3();
                break;
            default:
                ((HandlerThread) this.f6723e).quit();
                break;
        }
    }
}
