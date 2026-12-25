package androidx.media3.exoplayer.source;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProgressiveMediaPeriod f6595e;

    public /* synthetic */ j(ProgressiveMediaPeriod progressiveMediaPeriod, int i4) {
        this.f6594d = i4;
        this.f6595e = progressiveMediaPeriod;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.ProgressiveMediaPeriod.c(androidx.media3.exoplayer.source.ProgressiveMediaPeriod):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6594d) {
            case 0:
                this.f6595e.lambda$onLengthKnown$2();
                break;
            case 1:
                this.f6595e.maybeFinishPrepare();
                break;
            default:
                this.f6595e.lambda$new$0();
                break;
        }
    }
}
