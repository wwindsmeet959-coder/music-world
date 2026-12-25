package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f6479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f6480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f6481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6482h;

    public /* synthetic */ g(Object obj, String str, long j4, long j5, int i4) {
        this.f6478d = i4;
        this.f6482h = obj;
        this.f6479e = str;
        this.f6480f = j4;
        this.f6481g = j5;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.video.VideoRendererEventListener.EventDispatcher.a(androidx.media3.exoplayer.video.VideoRendererEventListener$EventDispatcher, java.lang.String, long, long):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6478d) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) this.f6482h).lambda$decoderInitialized$1(this.f6479e, this.f6480f, this.f6481g);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.f6482h).lambda$decoderInitialized$1(this.f6479e, this.f6480f, this.f6481g);
                break;
        }
    }
}
