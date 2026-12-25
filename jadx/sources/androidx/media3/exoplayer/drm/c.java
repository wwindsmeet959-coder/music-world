package androidx.media3.exoplayer.drm;

import androidx.media3.common.Format;
import com.google.common.util.concurrent.G;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6498f;

    public /* synthetic */ c(Object obj, Object obj2, int i4) {
        this.f6496d = i4;
        this.f6497e = obj;
        this.f6498f = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.drm.DefaultDrmSessionManager.PreacquiredSessionReference.b(androidx.media3.exoplayer.drm.DefaultDrmSessionManager$PreacquiredSessionReference, androidx.media3.common.Format):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6496d) {
            case 0:
                ((DefaultDrmSessionManager.PreacquiredSessionReference) this.f6497e).lambda$acquire$0((Format) this.f6498f);
                break;
            default:
                ((OfflineLicenseHelper) this.f6497e).lambda$releaseManagerOnHandlerThread$4((G) this.f6498f);
                break;
        }
    }
}
