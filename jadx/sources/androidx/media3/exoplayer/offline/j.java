package androidx.media3.exoplayer.offline;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6554e;

    public /* synthetic */ j(int i4, Object obj) {
        this.f6553d = i4;
        this.f6554e = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6553d) {
            case 0:
                ((DownloadService.ForegroundNotificationUpdater) this.f6554e).update();
                break;
            default:
                ((DownloadHelper) this.f6554e).lambda$onMediaPrepared$4();
                break;
        }
    }
}
