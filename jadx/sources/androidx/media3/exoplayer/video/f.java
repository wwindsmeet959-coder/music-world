package androidx.media3.exoplayer.video;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6645d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f6646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f6647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6648g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ f(VideoRendererEventListener.EventDispatcher eventDispatcher, int i4, long j4) {
        this.f6646e = eventDispatcher;
        this.f6648g = i4;
        this.f6647f = j4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6645d) {
            case 0:
                this.f6646e.lambda$droppedFrames$3(this.f6648g, this.f6647f);
                break;
            default:
                this.f6646e.lambda$reportVideoFrameProcessingOffset$4(this.f6647f, this.f6648g);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ f(VideoRendererEventListener.EventDispatcher eventDispatcher, long j4, int i4) {
        this.f6646e = eventDispatcher;
        this.f6647f = j4;
        this.f6648g = i4;
    }
}
