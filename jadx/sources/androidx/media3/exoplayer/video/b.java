package androidx.media3.exoplayer.video;

import androidx.media3.common.Format;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.DecoderReuseEvaluation;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6638g;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i4) {
        this.f6635d = i4;
        this.f6636e = obj;
        this.f6637f = obj2;
        this.f6638g = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6635d) {
            case 0:
                ((PlaybackVideoGraphWrapper.InputVideoSink) this.f6636e).lambda$onVideoSizeChanged$2((VideoSink.Listener) this.f6637f, (VideoSize) this.f6638g);
                break;
            case 1:
                ((PlaybackVideoGraphWrapper.InputVideoSink) this.f6636e).lambda$onError$3((VideoSink.Listener) this.f6637f, (VideoFrameProcessingException) this.f6638g);
                break;
            default:
                ((VideoRendererEventListener.EventDispatcher) this.f6636e).lambda$inputFormatChanged$2((Format) this.f6637f, (DecoderReuseEvaluation) this.f6638g);
                break;
        }
    }
}
