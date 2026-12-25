package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0474p0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaLibrarySessionImpl f6913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.common.util.concurrent.A f6914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MediaSession.ControllerInfo f6915g;

    public /* synthetic */ RunnableC0474p0(MediaLibrarySessionImpl mediaLibrarySessionImpl, com.google.common.util.concurrent.A a3, MediaSession.ControllerInfo controllerInfo, int i4) {
        this.f6912d = i4;
        this.f6913e = mediaLibrarySessionImpl;
        this.f6914f = a3;
        this.f6915g = controllerInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6912d) {
            case 0:
                this.f6913e.lambda$onGetItemOnHandler$1(this.f6914f, this.f6915g);
                break;
            default:
                this.f6913e.lambda$onSearchOnHandler$5(this.f6914f, this.f6915g);
                break;
        }
    }
}
