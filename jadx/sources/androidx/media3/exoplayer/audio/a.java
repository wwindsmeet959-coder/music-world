package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.DecoderCounters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f6461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f6462f;

    public /* synthetic */ a(AudioRendererEventListener.EventDispatcher eventDispatcher, DecoderCounters decoderCounters, int i4) {
        this.f6460d = i4;
        this.f6461e = eventDispatcher;
        this.f6462f = decoderCounters;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6460d) {
            case 0:
                this.f6461e.lambda$enabled$0(this.f6462f);
                break;
            default:
                this.f6461e.lambda$disabled$6(this.f6462f);
                break;
        }
    }
}
