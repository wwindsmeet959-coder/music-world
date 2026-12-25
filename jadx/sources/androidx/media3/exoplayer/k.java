package androidx.media3.exoplayer;

import androidx.media3.exoplayer.trackselection.TrackSelector;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Y1.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TrackSelector f6530e;

    public /* synthetic */ k(TrackSelector trackSelector, int i4) {
        this.f6529d = i4;
        this.f6530e = trackSelector;
    }

    @Override // Y1.j
    public final Object get() {
        switch (this.f6529d) {
            case 0:
                return ExoPlayer.Builder.lambda$new$10(this.f6530e);
            default:
                return ExoPlayer.Builder.lambda$setTrackSelector$18(this.f6530e);
        }
    }
}
