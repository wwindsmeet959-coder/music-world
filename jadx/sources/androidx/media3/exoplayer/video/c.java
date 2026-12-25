package androidx.media3.exoplayer.video;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PlaybackVideoGraphWrapper.InputVideoSink f6640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ VideoSink.Listener f6641f;

    public /* synthetic */ c(PlaybackVideoGraphWrapper.InputVideoSink inputVideoSink, VideoSink.Listener listener, int i4) {
        this.f6639d = i4;
        this.f6640e = inputVideoSink;
        this.f6641f = listener;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.video.PlaybackVideoGraphWrapper.InputVideoSink.c(androidx.media3.exoplayer.video.PlaybackVideoGraphWrapper$InputVideoSink, androidx.media3.exoplayer.video.VideoSink$Listener):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6639d) {
            case 0:
                this.f6640e.lambda$onFirstFrameRendered$0(this.f6641f);
                break;
            default:
                this.f6640e.lambda$onFrameDropped$1(this.f6641f);
                break;
        }
    }
}
