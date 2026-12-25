package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.source.MediaPeriod;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6613f;

    public /* synthetic */ h(Object obj, Object obj2, int i4) {
        this.f6611d = i4;
        this.f6612e = obj;
        this.f6613f = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6611d) {
            case 0:
                ((PreloadMediaSource.PreloadMediaPeriodCallback) this.f6612e).lambda$onPrepared$0((MediaPeriod) this.f6613f);
                break;
            case 1:
                ((PreloadMediaSource.PreloadMediaPeriodCallback) this.f6612e).lambda$onContinueLoadingRequested$1((MediaPeriod) this.f6613f);
                break;
            default:
                ((PreloadMediaSource) this.f6612e).lambda$onChildSourceInfoRefreshed$2((Timeline) this.f6613f);
                break;
        }
    }
}
