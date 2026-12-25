package androidx.media3.exoplayer.drm;

import com.google.common.util.concurrent.G;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OfflineLicenseHelper f6511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DrmSession f6512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ G f6513g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ k(DrmSession drmSession, OfflineLicenseHelper offlineLicenseHelper, G g4) {
        this.f6510d = 1;
        this.f6511e = offlineLicenseHelper;
        this.f6512f = drmSession;
        this.f6513g = g4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.drm.OfflineLicenseHelper.c(androidx.media3.exoplayer.drm.DrmSession, androidx.media3.exoplayer.drm.OfflineLicenseHelper, com.google.common.util.concurrent.G):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6510d) {
            case 0:
                this.f6511e.lambda$getLicenseDurationRemainingSec$0(this.f6513g, this.f6512f);
                break;
            case 1:
                this.f6511e.lambda$acquireFirstSessionOnHandlerThread$3(this.f6512f, this.f6513g);
                break;
            default:
                this.f6511e.lambda$acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread$1(this.f6513g, this.f6512f);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ k(OfflineLicenseHelper offlineLicenseHelper, G g4, DrmSession drmSession, int i4) {
        this.f6510d = i4;
        this.f6511e = offlineLicenseHelper;
        this.f6513g = g4;
        this.f6512f = drmSession;
    }
}
