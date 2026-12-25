package androidx.media3.exoplayer.scheduler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RequirementsWatcher.NetworkCallback f6563e;

    public /* synthetic */ a(RequirementsWatcher.NetworkCallback networkCallback, int i4) {
        this.f6562d = i4;
        this.f6563e = networkCallback;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.scheduler.RequirementsWatcher.NetworkCallback.a(androidx.media3.exoplayer.scheduler.RequirementsWatcher$NetworkCallback):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6562d) {
            case 0:
                this.f6563e.lambda$postCheckRequirements$0();
                break;
            default:
                this.f6563e.lambda$postRecheckNotMetNetworkRequirements$1();
                break;
        }
    }
}
