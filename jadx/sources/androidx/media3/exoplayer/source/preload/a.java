package androidx.media3.exoplayer.source.preload;

import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BasePreloadManager f6601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MediaSource f6602f;

    public /* synthetic */ a(BasePreloadManager basePreloadManager, MediaSource mediaSource, int i4) {
        this.f6600d = i4;
        this.f6601e = basePreloadManager;
        this.f6602f = mediaSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6600d) {
            case 0:
                this.f6601e.lambda$onPreloadCompleted$2(this.f6602f);
                break;
            default:
                this.f6601e.lambda$onPreloadSkipped$5(this.f6602f);
                break;
        }
    }
}
