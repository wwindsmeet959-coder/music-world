package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f6368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Pair f6369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f6370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f6371h;

    public /* synthetic */ F(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i4) {
        this.f6367d = i4;
        this.f6368e = forwardingEventListener;
        this.f6369f = pair;
        this.f6370g = loadEventInfo;
        this.f6371h = mediaLoadData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6367d) {
            case 0:
                this.f6368e.lambda$onLoadCanceled$2(this.f6369f, this.f6370g, this.f6371h);
                break;
            case 1:
                this.f6368e.lambda$onLoadStarted$0(this.f6369f, this.f6370g, this.f6371h);
                break;
            default:
                this.f6368e.lambda$onLoadCompleted$1(this.f6369f, this.f6370g, this.f6371h);
                break;
        }
    }
}
