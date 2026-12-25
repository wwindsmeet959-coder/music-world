package androidx.media3.exoplayer.audio;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f6474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Exception f6475f;

    public /* synthetic */ e(AudioRendererEventListener.EventDispatcher eventDispatcher, Exception exc, int i4) {
        this.f6473d = i4;
        this.f6474e = eventDispatcher;
        this.f6475f = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6473d) {
            case 0:
                this.f6474e.lambda$audioCodecError$9(this.f6475f);
                break;
            default:
                this.f6474e.lambda$audioSinkError$8(this.f6475f);
                break;
        }
    }
}
