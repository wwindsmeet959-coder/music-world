package androidx.media3.exoplayer.source;

import androidx.media3.common.C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.upstream.Allocator;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class ClippingMediaSource extends WrappingMediaSource {
    private final boolean allowDynamicClippingUpdates;
    private IllegalClippingException clippingError;
    private ClippingTimeline clippingTimeline;
    private final boolean enableInitialDiscontinuity;
    private final long endUs;
    private final ArrayList<ClippingMediaPeriod> mediaPeriods;
    private long periodEndUs;
    private long periodStartUs;
    private final boolean relativeToDefaultPosition;
    private final long startUs;
    private final Timeline.Window window;

    public static final class ClippingTimeline extends ForwardingTimeline {
        private final long durationUs;
        private final long endUs;
        private final boolean isDynamic;
        private final long startUs;

        public ClippingTimeline(Timeline timeline, long j4, long j5) throws IllegalClippingException {
            super(timeline);
            boolean z3 = false;
            if (timeline.getPeriodCount() != 1) {
                throw new IllegalClippingException(0);
            }
            Timeline.Window window = timeline.getWindow(0, new Timeline.Window());
            long jMax = Math.max(0L, j4);
            if (!window.isPlaceholder && jMax != 0 && !window.isSeekable) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = j5 == Long.MIN_VALUE ? window.durationUs : Math.max(0L, j5);
            long j6 = window.durationUs;
            if (j6 != C.TIME_UNSET) {
                long j7 = jMax2 > j6 ? j6 : jMax2;
                if (jMax > j7) {
                    throw new IllegalClippingException(2, jMax, j7);
                }
                jMax2 = j7;
            }
            this.startUs = jMax;
            this.endUs = jMax2;
            this.durationUs = jMax2 == C.TIME_UNSET ? -9223372036854775807L : jMax2 - jMax;
            if (window.isDynamic && (jMax2 == C.TIME_UNSET || (j6 != C.TIME_UNSET && jMax2 == j6))) {
                z3 = true;
            }
            this.isDynamic = z3;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public Timeline.Period getPeriod(int i4, Timeline.Period period, boolean z3) {
            this.timeline.getPeriod(0, period, z3);
            long positionInWindowUs = period.getPositionInWindowUs() - this.startUs;
            long j4 = this.durationUs;
            return period.set(period.id, period.uid, 0, j4 == C.TIME_UNSET ? -9223372036854775807L : j4 - positionInWindowUs, positionInWindowUs);
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public Timeline.Window getWindow(int i4, Timeline.Window window, long j4) {
            this.timeline.getWindow(0, window, 0L);
            long j5 = window.positionInFirstPeriodUs;
            long j6 = this.startUs;
            window.positionInFirstPeriodUs = j5 + j6;
            window.durationUs = this.durationUs;
            window.isDynamic = this.isDynamic;
            long j7 = window.defaultPositionUs;
            if (j7 != C.TIME_UNSET) {
                long jMax = Math.max(j7, j6);
                window.defaultPositionUs = jMax;
                long j8 = this.endUs;
                if (j8 != C.TIME_UNSET) {
                    jMax = Math.min(jMax, j8);
                }
                window.defaultPositionUs = jMax - this.startUs;
            }
            long jUsToMs = Util.usToMs(this.startUs);
            long j9 = window.presentationStartTimeMs;
            if (j9 != C.TIME_UNSET) {
                window.presentationStartTimeMs = j9 + jUsToMs;
            }
            long j10 = window.windowStartTimeMs;
            if (j10 != C.TIME_UNSET) {
                window.windowStartTimeMs = j10 + jUsToMs;
            }
            return window;
        }
    }

    public static final class IllegalClippingException extends IOException {
        public static final int REASON_INVALID_PERIOD_COUNT = 0;
        public static final int REASON_NOT_SEEKABLE_TO_START = 1;
        public static final int REASON_START_EXCEEDS_END = 2;
        public final int reason;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Reason {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public IllegalClippingException(int i4) {
            this(i4, C.TIME_UNSET, C.TIME_UNSET);
        }

        private static String getReasonDescription(int i4, long j4, long j5) {
            if (i4 == 0) {
                return "invalid period count";
            }
            if (i4 == 1) {
                return "not seekable to start";
            }
            if (i4 != 2) {
                return "unknown";
            }
            Assertions.checkState((j4 == C.TIME_UNSET || j5 == C.TIME_UNSET) ? false : true);
            return "start exceeds end. Start time: " + j4 + ", End time: " + j5;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public IllegalClippingException(int i4, long j4, long j5) {
            super("Illegal clipping: " + getReasonDescription(i4, j4, j5));
            this.reason = i4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ClippingMediaSource(MediaSource mediaSource, long j4, long j5) {
        this(mediaSource, j4, j5, true, false, false);
    }

    private void refreshClippedTimeline(Timeline timeline) {
        long j4;
        long j5;
        timeline.getWindow(0, this.window);
        long positionInFirstPeriodUs = this.window.getPositionInFirstPeriodUs();
        if (this.clippingTimeline == null || this.mediaPeriods.isEmpty() || this.allowDynamicClippingUpdates) {
            long j6 = this.startUs;
            long j7 = this.endUs;
            if (this.relativeToDefaultPosition) {
                long defaultPositionUs = this.window.getDefaultPositionUs();
                j6 += defaultPositionUs;
                j7 += defaultPositionUs;
            }
            this.periodStartUs = positionInFirstPeriodUs + j6;
            this.periodEndUs = this.endUs != Long.MIN_VALUE ? positionInFirstPeriodUs + j7 : Long.MIN_VALUE;
            int size = this.mediaPeriods.size();
            for (int i4 = 0; i4 < size; i4++) {
                this.mediaPeriods.get(i4).updateClipping(this.periodStartUs, this.periodEndUs);
            }
            j4 = j6;
            j5 = j7;
        } else {
            long j8 = this.periodStartUs - positionInFirstPeriodUs;
            j5 = this.endUs != Long.MIN_VALUE ? this.periodEndUs - positionInFirstPeriodUs : Long.MIN_VALUE;
            j4 = j8;
        }
        try {
            ClippingTimeline clippingTimeline = new ClippingTimeline(timeline, j4, j5);
            this.clippingTimeline = clippingTimeline;
            refreshSourceInfo(clippingTimeline);
        } catch (IllegalClippingException e4) {
            this.clippingError = e4;
            for (int i5 = 0; i5 < this.mediaPeriods.size(); i5++) {
                this.mediaPeriods.get(i5).setClippingError(this.clippingError);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    public boolean canUpdateMediaItem(MediaItem mediaItem) {
        return getMediaItem().clippingConfiguration.equals(mediaItem.clippingConfiguration) && this.mediaSource.canUpdateMediaItem(mediaItem);
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    public MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j4) {
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(this.mediaSource.createPeriod(mediaPeriodId, allocator, j4), this.enableInitialDiscontinuity, this.periodStartUs, this.periodEndUs);
        this.mediaPeriods.add(clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws IllegalClippingException {
        IllegalClippingException illegalClippingException = this.clippingError;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    public void onChildSourceInfoRefreshed(Timeline timeline) {
        if (this.clippingError != null) {
            return;
        }
        refreshClippedTimeline(timeline);
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    public void releasePeriod(MediaPeriod mediaPeriod) {
        Assertions.checkState(this.mediaPeriods.remove(mediaPeriod));
        this.mediaSource.releasePeriod(((ClippingMediaPeriod) mediaPeriod).mediaPeriod);
        if (!this.mediaPeriods.isEmpty() || this.allowDynamicClippingUpdates) {
            return;
        }
        refreshClippedTimeline(((ClippingTimeline) Assertions.checkNotNull(this.clippingTimeline)).timeline);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.clippingError = null;
        this.clippingTimeline = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ClippingMediaSource(MediaSource mediaSource, long j4) {
        this(mediaSource, 0L, j4, true, false, true);
    }

    public ClippingMediaSource(MediaSource mediaSource, long j4, long j5, boolean z3, boolean z4, boolean z5) {
        super((MediaSource) Assertions.checkNotNull(mediaSource));
        Assertions.checkArgument(j4 >= 0);
        this.startUs = j4;
        this.endUs = j5;
        this.enableInitialDiscontinuity = z3;
        this.allowDynamicClippingUpdates = z4;
        this.relativeToDefaultPosition = z5;
        this.mediaPeriods = new ArrayList<>();
        this.window = new Timeline.Window();
    }
}
