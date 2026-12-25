package androidx.media3.exoplayer.audio;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f6471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AudioSink.AudioTrackConfig f6472f;

    public /* synthetic */ d(AudioRendererEventListener.EventDispatcher eventDispatcher, AudioSink.AudioTrackConfig audioTrackConfig, int i4) {
        this.f6470d = i4;
        this.f6471e = eventDispatcher;
        this.f6472f = audioTrackConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6470d) {
            case 0:
                this.f6471e.lambda$audioTrackInitialized$10(this.f6472f);
                break;
            default:
                this.f6471e.lambda$audioTrackReleased$11(this.f6472f);
                break;
        }
    }
}
