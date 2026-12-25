package androidx.media3.exoplayer;

/* JADX INFO: renamed from: androidx.media3.exoplayer.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0441h implements Y1.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RenderersFactory f6524e;

    public /* synthetic */ C0441h(RenderersFactory renderersFactory, int i4) {
        this.f6523d = i4;
        this.f6524e = renderersFactory;
    }

    @Override // Y1.j
    public final Object get() {
        switch (this.f6523d) {
            case 0:
                return ExoPlayer.Builder.lambda$setRenderersFactory$16(this.f6524e);
            case 1:
                return ExoPlayer.Builder.lambda$new$6(this.f6524e);
            case 2:
                return ExoPlayer.Builder.lambda$new$2(this.f6524e);
            default:
                return ExoPlayer.Builder.lambda$new$8(this.f6524e);
        }
    }
}
