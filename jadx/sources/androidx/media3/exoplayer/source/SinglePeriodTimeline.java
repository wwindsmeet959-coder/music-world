package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class SinglePeriodTimeline extends Timeline {
    private final long elapsedRealtimeEpochOffsetMs;
    private final boolean isDynamic;
    private final boolean isSeekable;
    private final MediaItem.LiveConfiguration liveConfiguration;
    private final Object manifest;
    private final MediaItem mediaItem;
    private final long periodDurationUs;
    private final long presentationStartTimeMs;
    private final boolean suppressPositionProjection;
    private final long windowDefaultStartPositionUs;
    private final long windowDurationUs;
    private final long windowPositionInPeriodUs;
    private final long windowStartTimeMs;
    private static final Object UID = new Object();
    private static final MediaItem MEDIA_ITEM = new MediaItem.Builder().setMediaId("SinglePeriodTimeline").setUri(Uri.EMPTY).build();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public SinglePeriodTimeline(long j4, boolean z3, boolean z4, boolean z5, Object obj, Object obj2) {
        this(j4, j4, 0L, 0L, z3, z4, z5, obj, obj2);
    }

    @Override // androidx.media3.common.Timeline
    public int getIndexOfPeriod(Object obj) {
        return UID.equals(obj) ? 0 : -1;
    }

    @Override // androidx.media3.common.Timeline
    public Timeline.Period getPeriod(int i4, Timeline.Period period, boolean z3) {
        Assertions.checkIndex(i4, 0, 1);
        return period.set(null, z3 ? UID : null, 0, this.periodDurationUs, -this.windowPositionInPeriodUs);
    }

    @Override // androidx.media3.common.Timeline
    public int getPeriodCount() {
        return 1;
    }

    @Override // androidx.media3.common.Timeline
    public Object getUidOfPeriod(int i4) {
        Assertions.checkIndex(i4, 0, 1);
        return UID;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.media3.common.Timeline
    public Timeline.Window getWindow(int i4, Timeline.Window window, long j4) {
        long j5;
        Assertions.checkIndex(i4, 0, 1);
        long j6 = this.windowDefaultStartPositionUs;
        boolean z3 = this.isDynamic;
        if (!z3 || this.suppressPositionProjection || j4 == 0) {
            j5 = j6;
        } else {
            long j7 = this.windowDurationUs;
            if (j7 != C.TIME_UNSET) {
                j6 += j4;
                if (j6 <= j7) {
                    j5 = j6;
                }
            }
            j5 = -9223372036854775807L;
        }
        return window.set(Timeline.Window.SINGLE_WINDOW_UID, this.mediaItem, this.manifest, this.presentationStartTimeMs, this.windowStartTimeMs, this.elapsedRealtimeEpochOffsetMs, this.isSeekable, z3, this.liveConfiguration, j5, this.windowDurationUs, 0, 0, this.windowPositionInPeriodUs);
    }

    @Override // androidx.media3.common.Timeline
    public int getWindowCount() {
        return 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SinglePeriodTimeline(long j4, boolean z3, boolean z4, boolean z5, Object obj, MediaItem mediaItem) {
        this(j4, j4, 0L, 0L, z3, z4, z5, obj, mediaItem);
    }

    @Deprecated
    public SinglePeriodTimeline(long j4, long j5, long j6, long j7, boolean z3, boolean z4, boolean z5, Object obj, Object obj2) {
        this(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, j4, j5, j6, j7, z3, z4, z5, obj, obj2);
    }

    public SinglePeriodTimeline(long j4, long j5, long j6, long j7, boolean z3, boolean z4, boolean z5, Object obj, MediaItem mediaItem) {
        this(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, j4, j5, j6, j7, z3, z4, false, obj, mediaItem, z5 ? mediaItem.liveConfiguration : null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public SinglePeriodTimeline(long j4, long j5, long j6, long j7, long j8, long j9, long j10, boolean z3, boolean z4, boolean z5, Object obj, Object obj2) {
        MediaItem mediaItem = MEDIA_ITEM;
        this(j4, j5, j6, j7, j8, j9, j10, z3, z4, false, obj, mediaItem.buildUpon().setTag(obj2).build(), z5 ? mediaItem.liveConfiguration : null);
    }

    @Deprecated
    public SinglePeriodTimeline(long j4, long j5, long j6, long j7, long j8, long j9, long j10, boolean z3, boolean z4, Object obj, MediaItem mediaItem, MediaItem.LiveConfiguration liveConfiguration) {
        this(j4, j5, j6, j7, j8, j9, j10, z3, z4, false, obj, mediaItem, liveConfiguration);
    }

    public SinglePeriodTimeline(long j4, long j5, long j6, long j7, long j8, long j9, long j10, boolean z3, boolean z4, boolean z5, Object obj, MediaItem mediaItem, MediaItem.LiveConfiguration liveConfiguration) {
        this.presentationStartTimeMs = j4;
        this.windowStartTimeMs = j5;
        this.elapsedRealtimeEpochOffsetMs = j6;
        this.periodDurationUs = j7;
        this.windowDurationUs = j8;
        this.windowPositionInPeriodUs = j9;
        this.windowDefaultStartPositionUs = j10;
        this.isSeekable = z3;
        this.isDynamic = z4;
        this.suppressPositionProjection = z5;
        this.manifest = obj;
        this.mediaItem = (MediaItem) Assertions.checkNotNull(mediaItem);
        this.liveConfiguration = liveConfiguration;
    }
}
