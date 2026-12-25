package androidx.media3.exoplayer.offline;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface Downloader {

    public interface ProgressListener {
        void onProgress(long j4, long j5, float f4);
    }

    void cancel();

    void download(ProgressListener progressListener);

    void remove();
}
