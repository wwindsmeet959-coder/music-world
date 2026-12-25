package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6575f;

    public /* synthetic */ c(Object obj, Object obj2, int i4) {
        this.f6573d = i4;
        this.f6574e = obj;
        this.f6575f = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6573d) {
            case 0:
                ((AdsMediaSource.AdPrepareListener) this.f6574e).lambda$onPrepareComplete$0((MediaSource.MediaPeriodId) this.f6575f);
                break;
            default:
                ((AdsMediaSource.ComponentListener) this.f6574e).lambda$onAdPlaybackState$0((AdPlaybackState) this.f6575f);
                break;
        }
    }
}
