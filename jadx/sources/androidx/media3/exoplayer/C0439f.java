package androidx.media3.exoplayer;

/* JADX INFO: renamed from: androidx.media3.exoplayer.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0439f implements Y1.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LoadControl f6520e;

    public /* synthetic */ C0439f(LoadControl loadControl, int i4) {
        this.f6519d = i4;
        this.f6520e = loadControl;
    }

    @Override // Y1.j
    public final Object get() {
        switch (this.f6519d) {
            case 0:
                return ExoPlayer.Builder.lambda$setLoadControl$19(this.f6520e);
            default:
                return ExoPlayer.Builder.lambda$new$11(this.f6520e);
        }
    }
}
