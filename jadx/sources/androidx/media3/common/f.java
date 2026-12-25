package androidx.media3.common;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Y1.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f6287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6288f;

    public /* synthetic */ f(SimpleBasePlayer.State state, int i4, int i5) {
        this.f6286d = i5;
        this.f6287e = state;
        this.f6288f = i4;
    }

    @Override // Y1.j
    public final Object get() {
        switch (this.f6286d) {
            case 0:
                return SimpleBasePlayer.lambda$setDeviceVolume$22(this.f6287e, this.f6288f);
            case 1:
                return SimpleBasePlayer.lambda$setDeviceVolume$23(this.f6287e, this.f6288f);
            default:
                return SimpleBasePlayer.lambda$setRepeatMode$8(this.f6287e, this.f6288f);
        }
    }
}
