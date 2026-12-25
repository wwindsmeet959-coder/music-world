package androidx.media3.exoplayer.source.preload;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Y1.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6607d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.exoplayer.source.preload.DefaultPreloadManager.SourcePreloadControl.onSourcePrepared(androidx.media3.exoplayer.source.preload.PreloadMediaSource):boolean, androidx.media3.exoplayer.source.preload.DefaultPreloadManager.SourcePreloadControl.onTracksSelected(androidx.media3.exoplayer.source.preload.PreloadMediaSource):boolean] */
    public /* synthetic */ e(int i4) {
        this.f6607d = i4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.preload.DefaultPreloadManager.SourcePreloadControl.c(androidx.media3.exoplayer.source.preload.DefaultPreloadManager$Status):boolean */
    @Override // Y1.f
    public final boolean apply(Object obj) {
        DefaultPreloadManager.Status status = (DefaultPreloadManager.Status) obj;
        switch (this.f6607d) {
            case 0:
                return DefaultPreloadManager.SourcePreloadControl.lambda$onTracksSelected$1(status);
            default:
                return DefaultPreloadManager.SourcePreloadControl.lambda$onSourcePrepared$0(status);
        }
    }
}
