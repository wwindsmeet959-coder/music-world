package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.source.preload.PreloadMediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f6464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6465f;

    public /* synthetic */ b(Object obj, long j4, int i4) {
        this.f6463d = i4;
        this.f6465f = obj;
        this.f6464e = j4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.audio.AudioRendererEventListener.EventDispatcher.e(androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher, long):void */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.preload.PreloadMediaSource.e(androidx.media3.exoplayer.source.preload.PreloadMediaSource, long):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6463d) {
            case 0:
                ((AudioRendererEventListener.EventDispatcher) this.f6465f).lambda$positionAdvancing$3(this.f6464e);
                break;
            default:
                ((PreloadMediaSource) this.f6465f).lambda$preload$0(this.f6464e);
                break;
        }
    }
}
