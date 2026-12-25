package androidx.media3.exoplayer.source.ads;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource f6567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource.ComponentListener f6568f;

    public /* synthetic */ a(AdsMediaSource adsMediaSource, AdsMediaSource.ComponentListener componentListener, int i4) {
        this.f6566d = i4;
        this.f6567e = adsMediaSource;
        this.f6568f = componentListener;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.ads.AdsMediaSource.c(androidx.media3.exoplayer.source.ads.AdsMediaSource, androidx.media3.exoplayer.source.ads.AdsMediaSource$ComponentListener):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6566d) {
            case 0:
                this.f6567e.lambda$prepareSourceInternal$0(this.f6568f);
                break;
            default:
                this.f6567e.lambda$releaseSourceInternal$1(this.f6568f);
                break;
        }
    }
}
