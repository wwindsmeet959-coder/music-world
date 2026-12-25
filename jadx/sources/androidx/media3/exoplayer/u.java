package androidx.media3.exoplayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6625f;

    public /* synthetic */ u(Object obj, Object obj2, int i4) {
        this.f6623d = i4;
        this.f6624e = obj;
        this.f6625f = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.ExoPlayerImpl.x(androidx.media3.exoplayer.ExoPlayerImpl, androidx.media3.exoplayer.ExoPlayerImplInternal$PlaybackInfoUpdate):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6623d) {
            case 0:
                ((ExoPlayerImpl) this.f6624e).lambda$new$1((ExoPlayerImplInternal.PlaybackInfoUpdate) this.f6625f);
                break;
            default:
                ((ExoPlayerImplInternal) this.f6624e).lambda$sendMessageToTargetThread$2((PlayerMessage) this.f6625f);
                break;
        }
    }
}
