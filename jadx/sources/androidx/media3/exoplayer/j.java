package androidx.media3.exoplayer;

import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Y1.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BandwidthMeter f6528e;

    public /* synthetic */ j(BandwidthMeter bandwidthMeter, int i4) {
        this.f6527d = i4;
        this.f6528e = bandwidthMeter;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.ExoPlayer.Builder.i(androidx.media3.exoplayer.upstream.BandwidthMeter):androidx.media3.exoplayer.upstream.BandwidthMeter */
    @Override // Y1.j
    public final Object get() {
        switch (this.f6527d) {
            case 0:
                return ExoPlayer.Builder.lambda$setBandwidthMeter$20(this.f6528e);
            default:
                return ExoPlayer.Builder.lambda$new$12(this.f6528e);
        }
    }
}
