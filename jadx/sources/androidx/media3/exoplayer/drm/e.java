package androidx.media3.exoplayer.drm;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener.EventDispatcher f6502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener f6503f;

    public /* synthetic */ e(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, int i4) {
        this.f6501d = i4;
        this.f6502e = eventDispatcher;
        this.f6503f = drmSessionEventListener;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.drm.DrmSessionEventListener.EventDispatcher.b(androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher, androidx.media3.exoplayer.drm.DrmSessionEventListener):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6501d) {
            case 0:
                this.f6502e.lambda$drmKeysRemoved$4(this.f6503f);
                break;
            case 1:
                this.f6502e.lambda$drmKeysRestored$3(this.f6503f);
                break;
            case 2:
                this.f6502e.lambda$drmKeysLoaded$1(this.f6503f);
                break;
            default:
                this.f6502e.lambda$drmSessionReleased$5(this.f6503f);
                break;
        }
    }
}
