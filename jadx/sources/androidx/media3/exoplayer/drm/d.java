package androidx.media3.exoplayer.drm;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6500e;

    public /* synthetic */ d(int i4, Object obj) {
        this.f6499d = i4;
        this.f6500e = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6499d) {
            case 0:
                ((DefaultDrmSessionManager.PreacquiredSessionReference) this.f6500e).lambda$release$1();
                break;
            default:
                ((DefaultDrmSession) this.f6500e).release(null);
                break;
        }
    }
}
