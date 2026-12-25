package androidx.media3.common;

/* JADX INFO: renamed from: androidx.media3.common.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0432c implements Y1.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f6278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f6279f;

    public /* synthetic */ C0432c(SimpleBasePlayer.State state, boolean z3, int i4) {
        this.f6277d = i4;
        this.f6278e = state;
        this.f6279f = z3;
    }

    @Override // Y1.j
    public final Object get() {
        switch (this.f6277d) {
            case 0:
                return SimpleBasePlayer.lambda$setPlayWhenReady$1(this.f6278e, this.f6279f);
            case 1:
                return SimpleBasePlayer.lambda$setShuffleModeEnabled$9(this.f6278e, this.f6279f);
            case 2:
                return SimpleBasePlayer.lambda$setDeviceMuted$28(this.f6278e, this.f6279f);
            default:
                return SimpleBasePlayer.lambda$setDeviceMuted$29(this.f6278e, this.f6279f);
        }
    }
}
