package androidx.media3.exoplayer.video;

import androidx.media3.exoplayer.DecoderCounters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f6653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f6654f;

    public /* synthetic */ h(VideoRendererEventListener.EventDispatcher eventDispatcher, DecoderCounters decoderCounters, int i4) {
        this.f6652d = i4;
        this.f6653e = eventDispatcher;
        this.f6654f = decoderCounters;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6652d) {
            case 0:
                this.f6653e.lambda$enabled$0(this.f6654f);
                break;
            default:
                this.f6653e.lambda$disabled$8(this.f6654f);
                break;
        }
    }
}
