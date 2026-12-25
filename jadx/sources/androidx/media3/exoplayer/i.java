package androidx.media3.exoplayer;

import androidx.media3.exoplayer.source.MediaSource;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Y1.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaSource.Factory f6526e;

    public /* synthetic */ i(MediaSource.Factory factory, int i4) {
        this.f6525d = i4;
        this.f6526e = factory;
    }

    @Override // Y1.j
    public final Object get() {
        switch (this.f6525d) {
            case 0:
                return ExoPlayer.Builder.lambda$new$7(this.f6526e);
            case 1:
                return ExoPlayer.Builder.lambda$new$9(this.f6526e);
            case 2:
                return ExoPlayer.Builder.lambda$new$5(this.f6526e);
            default:
                return ExoPlayer.Builder.lambda$setMediaSourceFactory$17(this.f6526e);
        }
    }
}
