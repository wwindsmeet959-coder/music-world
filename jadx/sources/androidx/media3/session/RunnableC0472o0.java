package androidx.media3.session;

/* JADX INFO: renamed from: androidx.media3.session.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0472o0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaLibrarySessionImpl f6905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.common.util.concurrent.A f6906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MediaSession.ControllerInfo f6907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f6908h;

    public /* synthetic */ RunnableC0472o0(MediaLibrarySessionImpl mediaLibrarySessionImpl, com.google.common.util.concurrent.A a3, MediaSession.ControllerInfo controllerInfo, int i4, int i5) {
        this.f6904d = i5;
        this.f6905e = mediaLibrarySessionImpl;
        this.f6906f = a3;
        this.f6907g = controllerInfo;
        this.f6908h = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6904d) {
            case 0:
                this.f6905e.lambda$onGetChildrenOnHandler$0(this.f6906f, this.f6907g, this.f6908h);
                break;
            default:
                this.f6905e.lambda$onGetSearchResultOnHandler$6(this.f6906f, this.f6907g, this.f6908h);
                break;
        }
    }
}
