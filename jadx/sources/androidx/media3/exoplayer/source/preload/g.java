package androidx.media3.exoplayer.source.preload;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PreloadMediaSource f6610e;

    public /* synthetic */ g(PreloadMediaSource preloadMediaSource, int i4) {
        this.f6609d = i4;
        this.f6610e = preloadMediaSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6609d) {
            case 0:
                this.f6610e.lambda$releasePreloadMediaSource$3();
                break;
            case 1:
                this.f6610e.lambda$clear$1();
                break;
            default:
                this.f6610e.checkForPreloadError();
                break;
        }
    }
}
