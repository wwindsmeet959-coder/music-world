package androidx.media3.exoplayer.video;

import androidx.media3.common.VideoSize;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f6643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6644f;

    public /* synthetic */ e(VideoRendererEventListener.EventDispatcher eventDispatcher, Object obj, int i4) {
        this.f6642d = i4;
        this.f6643e = eventDispatcher;
        this.f6644f = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6642d) {
            case 0:
                this.f6643e.lambda$videoSizeChanged$5((VideoSize) this.f6644f);
                break;
            case 1:
                this.f6643e.lambda$videoCodecError$9((Exception) this.f6644f);
                break;
            default:
                this.f6643e.lambda$decoderReleased$7((String) this.f6644f);
                break;
        }
    }
}
