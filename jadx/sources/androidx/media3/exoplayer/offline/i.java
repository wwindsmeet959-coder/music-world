package androidx.media3.exoplayer.offline;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6552f;

    public /* synthetic */ i(Object obj, Object obj2, int i4) {
        this.f6550d = i4;
        this.f6551e = obj;
        this.f6552f = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.offline.DownloadHelper.e(androidx.media3.exoplayer.offline.DownloadHelper, androidx.media3.exoplayer.offline.DownloadHelper$Callback):void */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.offline.DownloadService.DownloadManagerHelper.a(androidx.media3.exoplayer.offline.DownloadService$DownloadManagerHelper, androidx.media3.exoplayer.offline.DownloadService):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6550d) {
            case 0:
                ((DownloadService.DownloadManagerHelper) this.f6551e).lambda$attachService$0((DownloadService) this.f6552f);
                break;
            case 1:
                ((DownloadHelper) this.f6551e).lambda$onMediaPreparationFailed$5((IOException) this.f6552f);
                break;
            default:
                ((DownloadHelper) this.f6551e).lambda$prepare$3((DownloadHelper.Callback) this.f6552f);
                break;
        }
    }
}
