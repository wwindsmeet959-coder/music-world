package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.source.MediaLoadData;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f6355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Pair f6356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f6357g;

    public /* synthetic */ C(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, MediaLoadData mediaLoadData, int i4) {
        this.f6354d = i4;
        this.f6355e = forwardingEventListener;
        this.f6356f = pair;
        this.f6357g = mediaLoadData;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6354d) {
            case 0:
                this.f6355e.lambda$onUpstreamDiscarded$4(this.f6356f, this.f6357g);
                break;
            default:
                this.f6355e.lambda$onDownstreamFormatChanged$5(this.f6356f, this.f6357g);
                break;
        }
    }
}
