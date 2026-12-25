package androidx.media3.session;

import androidx.media3.session.legacy.MediaBrowserServiceCompat;

/* JADX INFO: renamed from: androidx.media3.session.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0464k0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.common.util.concurrent.A f6879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.Result f6880f;

    public /* synthetic */ RunnableC0464k0(com.google.common.util.concurrent.A a3, MediaBrowserServiceCompat.Result result, int i4) {
        this.f6878d = i4;
        this.f6879e = a3;
        this.f6880f = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6878d) {
            case 0:
                MediaLibraryServiceLegacyStub.lambda$sendLibraryResultWithMediaItemWhenReady$8(this.f6879e, this.f6880f);
                break;
            case 1:
                MediaLibraryServiceLegacyStub.lambda$sendCustomActionResultWhenReady$7(this.f6879e, this.f6880f);
                break;
            default:
                MediaLibraryServiceLegacyStub.lambda$sendLibraryResultWithMediaItemsWhenReady$9(this.f6879e, this.f6880f);
                break;
        }
    }
}
