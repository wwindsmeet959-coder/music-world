package androidx.media3.exoplayer.offline;

import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.RunnableFutureTask;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheDataSource;
import androidx.media3.datasource.cache.CacheKeyFactory;
import androidx.media3.datasource.cache.CacheWriter;
import androidx.media3.exoplayer.offline.FilterableManifest;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public abstract class SegmentDownloader<M extends FilterableManifest<M>> implements Downloader {
    private static final int BUFFER_SIZE_BYTES = 131072;
    public static final long DEFAULT_MAX_MERGED_SEGMENT_START_TIME_DIFF_MS = 20000;
    private final ArrayList<RunnableFutureTask<?, ?>> activeRunnables;
    private final Cache cache;
    private final CacheDataSource.Factory cacheDataSourceFactory;
    private final CacheKeyFactory cacheKeyFactory;
    private final Executor executor;
    private volatile boolean isCanceled;
    private final DataSpec manifestDataSpec;
    private final ParsingLoadable.Parser<M> manifestParser;
    private final long maxMergedSegmentStartTimeDiffUs;
    private final PriorityTaskManager priorityTaskManager;
    private final ArrayList<StreamKey> streamKeys;

    public static final class ProgressNotifier implements CacheWriter.ProgressListener {
        private long bytesDownloaded;
        private final long contentLength;
        private final Downloader.ProgressListener progressListener;
        private int segmentsDownloaded;
        private final int totalSegments;

        public ProgressNotifier(Downloader.ProgressListener progressListener, long j4, int i4, long j5, int i5) {
            this.progressListener = progressListener;
            this.contentLength = j4;
            this.totalSegments = i4;
            this.bytesDownloaded = j5;
            this.segmentsDownloaded = i5;
        }

        private float getPercentDownloaded() {
            long j4 = this.contentLength;
            if (j4 != -1 && j4 != 0) {
                return (this.bytesDownloaded * 100.0f) / j4;
            }
            int i4 = this.totalSegments;
            if (i4 != 0) {
                return (this.segmentsDownloaded * 100.0f) / i4;
            }
            return -1.0f;
        }

        @Override // androidx.media3.datasource.cache.CacheWriter.ProgressListener
        public void onProgress(long j4, long j5, long j6) {
            long j7 = this.bytesDownloaded + j6;
            this.bytesDownloaded = j7;
            this.progressListener.onProgress(this.contentLength, j7, getPercentDownloaded());
        }

        public void onSegmentDownloaded() {
            this.segmentsDownloaded++;
            this.progressListener.onProgress(this.contentLength, this.bytesDownloaded, getPercentDownloaded());
        }
    }

    public static class Segment implements Comparable<Segment> {
        public final DataSpec dataSpec;
        public final long startTimeUs;

        public Segment(long j4, DataSpec dataSpec) {
            this.startTimeUs = j4;
            this.dataSpec = dataSpec;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
        @Override // java.lang.Comparable
        public int compareTo(Segment segment) {
            return Util.compareLong(this.startTimeUs, segment.startTimeUs);
        }
    }

    public static final class SegmentDownloadRunnable extends RunnableFutureTask<Void, IOException> {
        private final CacheWriter cacheWriter;
        public final CacheDataSource dataSource;
        private final ProgressNotifier progressNotifier;
        public final Segment segment;
        public final byte[] temporaryBuffer;

        public SegmentDownloadRunnable(Segment segment, CacheDataSource cacheDataSource, ProgressNotifier progressNotifier, byte[] bArr) {
            this.segment = segment;
            this.dataSource = cacheDataSource;
            this.progressNotifier = progressNotifier;
            this.temporaryBuffer = bArr;
            this.cacheWriter = new CacheWriter(cacheDataSource, segment.dataSpec, bArr, progressNotifier);
        }

        @Override // androidx.media3.common.util.RunnableFutureTask
        public void cancelWork() {
            this.cacheWriter.cancel();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: doWork()Ljava/lang/Object; */
        @Override // androidx.media3.common.util.RunnableFutureTask
        public Void doWork() throws InterruptedIOException {
            this.cacheWriter.cache();
            ProgressNotifier progressNotifier = this.progressNotifier;
            if (progressNotifier == null) {
                return null;
            }
            progressNotifier.onSegmentDownloaded();
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public SegmentDownloader(MediaItem mediaItem, ParsingLoadable.Parser<M> parser, CacheDataSource.Factory factory, Executor executor) {
        this(mediaItem, parser, factory, executor, 20000L);
    }

    private <T> void addActiveRunnable(RunnableFutureTask<T, ?> runnableFutureTask) {
        synchronized (this.activeRunnables) {
            try {
                if (this.isCanceled) {
                    throw new InterruptedException();
                }
                this.activeRunnables.add(runnableFutureTask);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean canMergeSegments(DataSpec dataSpec, DataSpec dataSpec2) {
        if (dataSpec.uri.equals(dataSpec2.uri)) {
            long j4 = dataSpec.length;
            if (j4 != -1 && dataSpec.position + j4 == dataSpec2.position && Util.areEqual(dataSpec.key, dataSpec2.key) && dataSpec.flags == dataSpec2.flags && dataSpec.httpMethod == dataSpec2.httpMethod && dataSpec.httpRequestHeaders.equals(dataSpec2.httpRequestHeaders)) {
                return true;
            }
        }
        return false;
    }

    public static DataSpec getCompressibleDataSpec(Uri uri) {
        return new DataSpec.Builder().setUri(uri).setFlags(1).build();
    }

    private static void mergeSegments(List<Segment> list, CacheKeyFactory cacheKeyFactory, long j4) {
        HashMap map = new HashMap();
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            Segment segment = list.get(i5);
            String strBuildCacheKey = cacheKeyFactory.buildCacheKey(segment.dataSpec);
            Integer num = (Integer) map.get(strBuildCacheKey);
            Segment segment2 = num == null ? null : list.get(num.intValue());
            if (segment2 == null || segment.startTimeUs > segment2.startTimeUs + j4 || !canMergeSegments(segment2.dataSpec, segment.dataSpec)) {
                map.put(strBuildCacheKey, Integer.valueOf(i4));
                list.set(i4, segment);
                i4++;
            } else {
                long j5 = segment.dataSpec.length;
                list.set(((Integer) Assertions.checkNotNull(num)).intValue(), new Segment(segment2.startTimeUs, segment2.dataSpec.subrange(0L, j5 != -1 ? segment2.dataSpec.length + j5 : -1L)));
            }
        }
        Util.removeRange(list, i4, list.size());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void removeActiveRunnable(RunnableFutureTask<?, ?> runnableFutureTask) {
        synchronized (this.activeRunnables) {
            this.activeRunnables.remove(runnableFutureTask);
        }
    }

    @Override // androidx.media3.exoplayer.offline.Downloader
    public void cancel() {
        synchronized (this.activeRunnables) {
            try {
                this.isCanceled = true;
                for (int i4 = 0; i4 < this.activeRunnables.size(); i4++) {
                    this.activeRunnables.get(i4).cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0034 */
    @Override // androidx.media3.exoplayer.offline.Downloader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void download(androidx.media3.exoplayer.offline.Downloader.ProgressListener r27) {
        /*
            r26 = this;
            r1 = r26
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r2.<init>()
            java.util.ArrayDeque r3 = new java.util.ArrayDeque
            r3.<init>()
            androidx.media3.common.PriorityTaskManager r0 = r1.priorityTaskManager
            r4 = -4000(0xfffffffffffff060, float:NaN)
            if (r0 == 0) goto L15
            r0.add(r4)
        L15:
            r5 = 1
            r6 = 0
            androidx.media3.datasource.cache.CacheDataSource$Factory r0 = r1.cacheDataSourceFactory     // Catch: java.lang.Throwable -> L34
            androidx.media3.datasource.cache.CacheDataSource r0 = r0.createDataSourceForDownloading()     // Catch: java.lang.Throwable -> L34
            androidx.media3.datasource.DataSpec r7 = r1.manifestDataSpec     // Catch: java.lang.Throwable -> L34
            androidx.media3.exoplayer.offline.FilterableManifest r7 = r1.getManifest(r0, r7, r6)     // Catch: java.lang.Throwable -> L34
            java.util.ArrayList<androidx.media3.common.StreamKey> r8 = r1.streamKeys     // Catch: java.lang.Throwable -> L34
            boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> L34
            if (r8 != 0) goto L37
            java.util.ArrayList<androidx.media3.common.StreamKey> r8 = r1.streamKeys     // Catch: java.lang.Throwable -> L34
            java.lang.Object r7 = r7.copy(r8)     // Catch: java.lang.Throwable -> L34
            androidx.media3.exoplayer.offline.FilterableManifest r7 = (androidx.media3.exoplayer.offline.FilterableManifest) r7     // Catch: java.lang.Throwable -> L34
            goto L37
        L34:
            r0 = move-exception
            goto L18f
        L37:
            java.util.List r0 = r1.getSegments(r0, r7, r6)     // Catch: java.lang.Throwable -> L34
            java.util.Collections.sort(r0)     // Catch: java.lang.Throwable -> L34
            androidx.media3.datasource.cache.CacheKeyFactory r7 = r1.cacheKeyFactory     // Catch: java.lang.Throwable -> L34
            long r8 = r1.maxMergedSegmentStartTimeDiffUs     // Catch: java.lang.Throwable -> L34
            mergeSegments(r0, r7, r8)     // Catch: java.lang.Throwable -> L34
            int r14 = r0.size()     // Catch: java.lang.Throwable -> L34
            int r7 = r0.size()     // Catch: java.lang.Throwable -> L34
            int r7 = r7 - r5
            r8 = 0
            r17 = r6
            r12 = r8
            r15 = r12
        L54:
            if (r7 < 0) goto Lab
            java.lang.Object r8 = r0.get(r7)     // Catch: java.lang.Throwable -> L34
            androidx.media3.exoplayer.offline.SegmentDownloader$Segment r8 = (androidx.media3.exoplayer.offline.SegmentDownloader.Segment) r8     // Catch: java.lang.Throwable -> L34
            androidx.media3.datasource.DataSpec r8 = r8.dataSpec     // Catch: java.lang.Throwable -> L34
            androidx.media3.datasource.cache.CacheKeyFactory r9 = r1.cacheKeyFactory     // Catch: java.lang.Throwable -> L34
            java.lang.String r9 = r9.buildCacheKey(r8)     // Catch: java.lang.Throwable -> L34
            long r10 = r8.length     // Catch: java.lang.Throwable -> L34
            r24 = -1
            int r18 = (r10 > r24 ? 1 : (r10 == r24 ? 0 : -1))
            if (r18 != 0) goto L7e
            androidx.media3.datasource.cache.Cache r6 = r1.cache     // Catch: java.lang.Throwable -> L34
            androidx.media3.datasource.cache.ContentMetadata r6 = r6.getContentMetadata(r9)     // Catch: java.lang.Throwable -> L34
            long r18 = androidx.media3.datasource.cache.ContentMetadata.getContentLength(r6)     // Catch: java.lang.Throwable -> L34
            int r6 = (r18 > r24 ? 1 : (r18 == r24 ? 0 : -1))
            if (r6 == 0) goto L7e
            long r10 = r8.position     // Catch: java.lang.Throwable -> L34
            long r10 = r18 - r10
        L7e:
            androidx.media3.datasource.cache.Cache r6 = r1.cache     // Catch: java.lang.Throwable -> L34
            long r4 = r8.position     // Catch: java.lang.Throwable -> L34
            r18 = r6
            r19 = r9
            r20 = r4
            r22 = r10
            long r4 = r18.getCachedBytes(r19, r20, r22)     // Catch: java.lang.Throwable -> L34
            long r15 = r15 + r4
            int r6 = (r10 > r24 ? 1 : (r10 == r24 ? 0 : -1))
            if (r6 == 0) goto La2
            int r4 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r4 != 0) goto L9c
            int r17 = r17 + 1
            r0.remove(r7)     // Catch: java.lang.Throwable -> L34
        L9c:
            int r4 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r4 == 0) goto La4
            long r12 = r12 + r10
            goto La4
        La2:
            r12 = r24
        La4:
            int r7 = r7 + (-1)
            r4 = -4000(0xfffffffffffff060, float:NaN)
            r5 = 1
            r6 = 0
            goto L54
        Lab:
            if (r27 == 0) goto Lb6
            androidx.media3.exoplayer.offline.SegmentDownloader$ProgressNotifier r4 = new androidx.media3.exoplayer.offline.SegmentDownloader$ProgressNotifier     // Catch: java.lang.Throwable -> L34
            r10 = r4
            r11 = r27
            r10.<init>(r11, r12, r14, r15, r17)     // Catch: java.lang.Throwable -> L34
            goto Lb7
        Lb6:
            r4 = 0
        Lb7:
            r2.addAll(r0)     // Catch: java.lang.Throwable -> L34
        Lba:
            boolean r0 = r1.isCanceled     // Catch: java.lang.Throwable -> L34
            if (r0 != 0) goto L152
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Throwable -> L34
            if (r0 != 0) goto L152
            androidx.media3.common.PriorityTaskManager r0 = r1.priorityTaskManager     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto Lcd
            r5 = -4000(0xfffffffffffff060, float:NaN)
            r0.proceed(r5)     // Catch: java.lang.Throwable -> L34
        Lcd:
            boolean r0 = r3.isEmpty()     // Catch: java.lang.Throwable -> L34
            if (r0 != 0) goto Lde
            java.lang.Object r0 = r3.removeFirst()     // Catch: java.lang.Throwable -> L34
            androidx.media3.exoplayer.offline.SegmentDownloader$SegmentDownloadRunnable r0 = (androidx.media3.exoplayer.offline.SegmentDownloader.SegmentDownloadRunnable) r0     // Catch: java.lang.Throwable -> L34
            androidx.media3.datasource.cache.CacheDataSource r5 = r0.dataSource     // Catch: java.lang.Throwable -> L34
            byte[] r0 = r0.temporaryBuffer     // Catch: java.lang.Throwable -> L34
            goto Le8
        Lde:
            androidx.media3.datasource.cache.CacheDataSource$Factory r0 = r1.cacheDataSourceFactory     // Catch: java.lang.Throwable -> L34
            androidx.media3.datasource.cache.CacheDataSource r5 = r0.createDataSourceForDownloading()     // Catch: java.lang.Throwable -> L34
            r0 = 131072(0x20000, float:1.83671E-40)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L34
        Le8:
            java.lang.Object r6 = r2.removeFirst()     // Catch: java.lang.Throwable -> L34
            androidx.media3.exoplayer.offline.SegmentDownloader$Segment r6 = (androidx.media3.exoplayer.offline.SegmentDownloader.Segment) r6     // Catch: java.lang.Throwable -> L34
            androidx.media3.exoplayer.offline.SegmentDownloader$SegmentDownloadRunnable r7 = new androidx.media3.exoplayer.offline.SegmentDownloader$SegmentDownloadRunnable     // Catch: java.lang.Throwable -> L34
            r7.<init>(r6, r5, r4, r0)     // Catch: java.lang.Throwable -> L34
            r1.addActiveRunnable(r7)     // Catch: java.lang.Throwable -> L34
            java.util.concurrent.Executor r0 = r1.executor     // Catch: java.lang.Throwable -> L34
            r0.execute(r7)     // Catch: java.lang.Throwable -> L34
            java.util.ArrayList<androidx.media3.common.util.RunnableFutureTask<?, ?>> r0 = r1.activeRunnables     // Catch: java.lang.Throwable -> L34
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L34
            r5 = 1
            int r0 = r0 - r5
            r5 = r0
        L104:
            if (r5 < 0) goto L14d
            java.util.ArrayList<androidx.media3.common.util.RunnableFutureTask<?, ?>> r0 = r1.activeRunnables     // Catch: java.lang.Throwable -> L34
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> L34
            r6 = r0
            androidx.media3.exoplayer.offline.SegmentDownloader$SegmentDownloadRunnable r6 = (androidx.media3.exoplayer.offline.SegmentDownloader.SegmentDownloadRunnable) r6     // Catch: java.lang.Throwable -> L34
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Throwable -> L34
            if (r0 != 0) goto L11b
            boolean r0 = r6.isDone()     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto L147
        L11b:
            r6.get()     // Catch: java.lang.Throwable -> L34 java.util.concurrent.ExecutionException -> L125
            r1.removeActiveRunnable(r5)     // Catch: java.lang.Throwable -> L34 java.util.concurrent.ExecutionException -> L125
            r3.addLast(r6)     // Catch: java.lang.Throwable -> L34 java.util.concurrent.ExecutionException -> L125
            goto L147
        L125:
            r0 = move-exception
            java.lang.Throwable r0 = r0.getCause()     // Catch: java.lang.Throwable -> L34
            java.lang.Object r0 = androidx.media3.common.util.Assertions.checkNotNull(r0)     // Catch: java.lang.Throwable -> L34
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: java.lang.Throwable -> L34
            boolean r8 = r0 instanceof androidx.media3.common.PriorityTaskManager.PriorityTooLowException     // Catch: java.lang.Throwable -> L34
            if (r8 == 0) goto L140
            androidx.media3.exoplayer.offline.SegmentDownloader$Segment r0 = r6.segment     // Catch: java.lang.Throwable -> L34
            r2.addFirst(r0)     // Catch: java.lang.Throwable -> L34
            r1.removeActiveRunnable(r5)     // Catch: java.lang.Throwable -> L34
            r3.addLast(r6)     // Catch: java.lang.Throwable -> L34
            goto L147
        L140:
            boolean r6 = r0 instanceof java.io.IOException     // Catch: java.lang.Throwable -> L34
            if (r6 != 0) goto L14a
            androidx.media3.common.util.Util.sneakyThrow(r0)     // Catch: java.lang.Throwable -> L34
        L147:
            int r5 = r5 + (-1)
            goto L104
        L14a:
            java.io.IOException r0 = (java.io.IOException) r0     // Catch: java.lang.Throwable -> L34
            throw r0     // Catch: java.lang.Throwable -> L34
        L14d:
            r7.blockUntilStarted()     // Catch: java.lang.Throwable -> L34
            goto Lba
        L152:
            r6 = 0
        L153:
            java.util.ArrayList<androidx.media3.common.util.RunnableFutureTask<?, ?>> r0 = r1.activeRunnables
            int r0 = r0.size()
            if (r6 >= r0) goto L16a
            java.util.ArrayList<androidx.media3.common.util.RunnableFutureTask<?, ?>> r0 = r1.activeRunnables
            java.lang.Object r0 = r0.get(r6)
            androidx.media3.common.util.RunnableFutureTask r0 = (androidx.media3.common.util.RunnableFutureTask) r0
            r2 = 1
            r0.cancel(r2)
            int r6 = r6 + 1
            goto L153
        L16a:
            r2 = 1
            java.util.ArrayList<androidx.media3.common.util.RunnableFutureTask<?, ?>> r0 = r1.activeRunnables
            int r0 = r0.size()
            int r0 = r0 - r2
        L172:
            if (r0 < 0) goto L185
            java.util.ArrayList<androidx.media3.common.util.RunnableFutureTask<?, ?>> r2 = r1.activeRunnables
            java.lang.Object r2 = r2.get(r0)
            androidx.media3.common.util.RunnableFutureTask r2 = (androidx.media3.common.util.RunnableFutureTask) r2
            r2.blockUntilFinished()
            r1.removeActiveRunnable(r0)
            int r0 = r0 + (-1)
            goto L172
        L185:
            androidx.media3.common.PriorityTaskManager r0 = r1.priorityTaskManager
            if (r0 == 0) goto L18e
            r2 = -4000(0xfffffffffffff060, float:NaN)
            r0.remove(r2)
        L18e:
            return
        L18f:
            r6 = 0
        L190:
            java.util.ArrayList<androidx.media3.common.util.RunnableFutureTask<?, ?>> r2 = r1.activeRunnables
            int r2 = r2.size()
            if (r6 >= r2) goto L1a7
            java.util.ArrayList<androidx.media3.common.util.RunnableFutureTask<?, ?>> r2 = r1.activeRunnables
            java.lang.Object r2 = r2.get(r6)
            androidx.media3.common.util.RunnableFutureTask r2 = (androidx.media3.common.util.RunnableFutureTask) r2
            r3 = 1
            r2.cancel(r3)
            int r6 = r6 + 1
            goto L190
        L1a7:
            r3 = 1
            java.util.ArrayList<androidx.media3.common.util.RunnableFutureTask<?, ?>> r2 = r1.activeRunnables
            int r2 = r2.size()
            int r2 = r2 - r3
        L1af:
            if (r2 < 0) goto L1c2
            java.util.ArrayList<androidx.media3.common.util.RunnableFutureTask<?, ?>> r3 = r1.activeRunnables
            java.lang.Object r3 = r3.get(r2)
            androidx.media3.common.util.RunnableFutureTask r3 = (androidx.media3.common.util.RunnableFutureTask) r3
            r3.blockUntilFinished()
            r1.removeActiveRunnable(r2)
            int r2 = r2 + (-1)
            goto L1af
        L1c2:
            androidx.media3.common.PriorityTaskManager r2 = r1.priorityTaskManager
            if (r2 == 0) goto L1cb
            r3 = -4000(0xfffffffffffff060, float:NaN)
            r2.remove(r3)
        L1cb:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.offline.SegmentDownloader.download(androidx.media3.exoplayer.offline.Downloader$ProgressListener):void");
    }

    public final <T> T execute(RunnableFutureTask<T, ?> runnableFutureTask, boolean z3) throws Throwable {
        if (z3) {
            runnableFutureTask.run();
            try {
                return runnableFutureTask.get();
            } catch (ExecutionException e4) {
                Throwable th = (Throwable) Assertions.checkNotNull(e4.getCause());
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                Util.sneakyThrow(e4);
            }
        }
        while (!this.isCanceled) {
            PriorityTaskManager priorityTaskManager = this.priorityTaskManager;
            if (priorityTaskManager != null) {
                priorityTaskManager.proceed(-4000);
            }
            addActiveRunnable(runnableFutureTask);
            this.executor.execute(runnableFutureTask);
            try {
                T t4 = runnableFutureTask.get();
                runnableFutureTask.blockUntilFinished();
                removeActiveRunnable((RunnableFutureTask<?, ?>) runnableFutureTask);
                return t4;
            } catch (ExecutionException e5) {
                try {
                    Throwable th2 = (Throwable) Assertions.checkNotNull(e5.getCause());
                    if (!(th2 instanceof PriorityTaskManager.PriorityTooLowException)) {
                        if (th2 instanceof IOException) {
                            throw ((IOException) th2);
                        }
                        Util.sneakyThrow(e5);
                    }
                    runnableFutureTask.blockUntilFinished();
                    removeActiveRunnable((RunnableFutureTask<?, ?>) runnableFutureTask);
                } catch (Throwable th3) {
                    runnableFutureTask.blockUntilFinished();
                    removeActiveRunnable((RunnableFutureTask<?, ?>) runnableFutureTask);
                    throw th3;
                }
            }
        }
        throw new InterruptedException();
    }

    /* JADX DEBUG: Type inference failed for r0v0. Raw type applied. Possible types: androidx.media3.common.util.RunnableFutureTask<M, java.io.IOException>, androidx.media3.common.util.RunnableFutureTask<T, ?> */
    public final M getManifest(final DataSource dataSource, final DataSpec dataSpec, boolean z3) {
        return (M) execute(new RunnableFutureTask<M, IOException>() { // from class: androidx.media3.exoplayer.offline.SegmentDownloader.1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: doWork()Ljava/lang/Object; */
            @Override // androidx.media3.common.util.RunnableFutureTask
            public M doWork() {
                return (M) ParsingLoadable.load(dataSource, SegmentDownloader.this.manifestParser, dataSpec, 4);
            }
        }, z3);
    }

    public abstract List<Segment> getSegments(DataSource dataSource, M m4, boolean z3);

    @Override // androidx.media3.exoplayer.offline.Downloader
    public final void remove() {
        CacheDataSource cacheDataSourceCreateDataSourceForRemovingDownload = this.cacheDataSourceFactory.createDataSourceForRemovingDownload();
        try {
            List<Segment> segments = getSegments(cacheDataSourceCreateDataSourceForRemovingDownload, getManifest(cacheDataSourceCreateDataSourceForRemovingDownload, this.manifestDataSpec, true), true);
            for (int i4 = 0; i4 < segments.size(); i4++) {
                this.cache.removeResource(this.cacheKeyFactory.buildCacheKey(segments.get(i4).dataSpec));
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (Exception unused2) {
        } finally {
            this.cache.removeResource(this.cacheKeyFactory.buildCacheKey(this.manifestDataSpec));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SegmentDownloader(MediaItem mediaItem, ParsingLoadable.Parser<M> parser, CacheDataSource.Factory factory, Executor executor, long j4) {
        Assertions.checkNotNull(mediaItem.localConfiguration);
        this.manifestDataSpec = getCompressibleDataSpec(mediaItem.localConfiguration.uri);
        this.manifestParser = parser;
        this.streamKeys = new ArrayList<>(mediaItem.localConfiguration.streamKeys);
        this.cacheDataSourceFactory = factory;
        this.executor = executor;
        this.cache = (Cache) Assertions.checkNotNull(factory.getCache());
        this.cacheKeyFactory = factory.getCacheKeyFactory();
        this.priorityTaskManager = factory.getUpstreamPriorityTaskManager();
        this.activeRunnables = new ArrayList<>();
        this.maxMergedSegmentStartTimeDiffUs = Util.msToUs(j4);
    }

    private void removeActiveRunnable(int i4) {
        synchronized (this.activeRunnables) {
            this.activeRunnables.remove(i4);
        }
    }
}
