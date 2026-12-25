package androidx.media3.common;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Y1.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f6306e;

    public /* synthetic */ k(SimpleBasePlayer.State state, int i4) {
        this.f6305d = i4;
        this.f6306e = state;
    }

    @Override // Y1.j
    public final Object get() {
        switch (this.f6305d) {
            case 0:
                return SimpleBasePlayer.lambda$setVideoSurface$17(this.f6306e);
            case 1:
                return SimpleBasePlayer.lambda$increaseDeviceVolume$25(this.f6306e);
            case 2:
                return SimpleBasePlayer.lambda$decreaseDeviceVolume$26(this.f6306e);
            case 3:
                return SimpleBasePlayer.lambda$release$13(this.f6306e);
            case 4:
                return SimpleBasePlayer.lambda$clearVideoOutput$21(this.f6306e);
            case 5:
                return SimpleBasePlayer.lambda$increaseDeviceVolume$24(this.f6306e);
            case 6:
                return SimpleBasePlayer.lambda$prepare$7(this.f6306e);
            default:
                return SimpleBasePlayer.lambda$decreaseDeviceVolume$27(this.f6306e);
        }
    }
}
