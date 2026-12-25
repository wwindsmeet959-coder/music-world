package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;

/* JADX INFO: renamed from: androidx.media3.session.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0466l0 implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6884d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaLibraryServiceLegacyStub f6885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f6886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MediaSession.ControllerInfo f6887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat.Result f6888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Bundle f6889i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0466l0(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, MediaSession.ControllerInfo controllerInfo, MediaBrowserServiceCompat.Result result, Bundle bundle, String str) {
        this.f6885e = mediaLibraryServiceLegacyStub;
        this.f6887g = controllerInfo;
        this.f6888h = result;
        this.f6889i = bundle;
        this.f6886f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6884d) {
            case 0:
                this.f6885e.lambda$onSearch$5(this.f6887g, this.f6888h, this.f6886f, this.f6889i);
                break;
            case 1:
                this.f6885e.lambda$onCustomAction$6(this.f6886f, this.f6887g, this.f6888h, this.f6889i);
                break;
            default:
                this.f6885e.lambda$onLoadChildren$3(this.f6887g, this.f6888h, this.f6889i, this.f6886f);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0466l0(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, MediaSession.ControllerInfo controllerInfo, MediaBrowserServiceCompat.Result result, String str, Bundle bundle) {
        this.f6885e = mediaLibraryServiceLegacyStub;
        this.f6887g = controllerInfo;
        this.f6888h = result;
        this.f6886f = str;
        this.f6889i = bundle;
    }

    public /* synthetic */ RunnableC0466l0(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, String str, MediaSession.ControllerInfo controllerInfo, MediaBrowserServiceCompat.Result result, Bundle bundle) {
        this.f6885e = mediaLibraryServiceLegacyStub;
        this.f6886f = str;
        this.f6887g = controllerInfo;
        this.f6888h = result;
        this.f6889i = bundle;
    }
}
