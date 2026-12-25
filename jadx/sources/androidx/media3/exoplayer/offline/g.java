package androidx.media3.exoplayer.offline;

import androidx.media3.datasource.cache.CacheWriter;
import androidx.media3.exoplayer.scheduler.RequirementsWatcher;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements RequirementsWatcher.Listener, CacheWriter.ProgressListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6549a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.media3.exoplayer.offline.DownloadManager.<init>(android.content.Context, androidx.media3.exoplayer.offline.WritableDownloadIndex, androidx.media3.exoplayer.offline.DownloaderFactory):void, androidx.media3.exoplayer.offline.ProgressiveDownloader.<init>(androidx.media3.common.MediaItem, androidx.media3.datasource.cache.CacheDataSource$Factory, java.util.concurrent.Executor):void] */
    public /* synthetic */ g(Object obj) {
        this.f6549a = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.offline.ProgressiveDownloader.a(androidx.media3.exoplayer.offline.ProgressiveDownloader, long, long, long):void */
    @Override // androidx.media3.datasource.cache.CacheWriter.ProgressListener
    public void onProgress(long j4, long j5, long j6) {
        ((ProgressiveDownloader) this.f6549a).onProgress(j4, j5, j6);
    }

    @Override // androidx.media3.exoplayer.scheduler.RequirementsWatcher.Listener
    public void onRequirementsStateChanged(RequirementsWatcher requirementsWatcher, int i4) {
        ((DownloadManager) this.f6549a).onRequirementsStateChanged(requirementsWatcher, i4);
    }
}
