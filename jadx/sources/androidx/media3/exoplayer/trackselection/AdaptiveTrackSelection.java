package androidx.media3.exoplayer.trackselection;

import Z1.AbstractC0374y;
import Z1.V;
import Z1.W;
import Z1.Y;
import Z1.t0;
import Z1.u0;
import Z1.w0;
import Z1.z0;
import androidx.media3.common.C;
import androidx.media3.common.Format;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class AdaptiveTrackSelection extends BaseTrackSelection {
    public static final float DEFAULT_BANDWIDTH_FRACTION = 0.7f;
    public static final float DEFAULT_BUFFERED_FRACTION_TO_LIVE_EDGE_FOR_QUALITY_INCREASE = 0.75f;
    public static final int DEFAULT_MAX_DURATION_FOR_QUALITY_DECREASE_MS = 25000;
    public static final int DEFAULT_MAX_HEIGHT_TO_DISCARD = 719;
    public static final int DEFAULT_MAX_WIDTH_TO_DISCARD = 1279;
    public static final int DEFAULT_MIN_DURATION_FOR_QUALITY_INCREASE_MS = 10000;
    public static final int DEFAULT_MIN_DURATION_TO_RETAIN_AFTER_DISCARD_MS = 25000;
    private static final long MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS = 1000;
    private static final String TAG = "AdaptiveTrackSelection";
    private final Y adaptationCheckpoints;
    private final float bandwidthFraction;
    private final BandwidthMeter bandwidthMeter;
    private final float bufferedFractionToLiveEdgeForQualityIncrease;
    private final Clock clock;
    private MediaChunk lastBufferEvaluationMediaChunk;
    private long lastBufferEvaluationMs;
    private long latestBitrateEstimate;
    private final long maxDurationForQualityDecreaseUs;
    private final int maxHeightToDiscard;
    private final int maxWidthToDiscard;
    private final long minDurationForQualityIncreaseUs;
    private final long minDurationToRetainAfterDiscardUs;
    private float playbackSpeed;
    private int reason;
    private int selectedIndex;

    public static final class AdaptationCheckpoint {
        public final long allocatedBandwidth;
        public final long totalBandwidth;

        public AdaptationCheckpoint(long j4, long j5) {
            this.totalBandwidth = j4;
            this.allocatedBandwidth = j5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdaptationCheckpoint)) {
                return false;
            }
            AdaptationCheckpoint adaptationCheckpoint = (AdaptationCheckpoint) obj;
            return this.totalBandwidth == adaptationCheckpoint.totalBandwidth && this.allocatedBandwidth == adaptationCheckpoint.allocatedBandwidth;
        }

        public int hashCode() {
            return (((int) this.totalBandwidth) * 31) + ((int) this.allocatedBandwidth);
        }
    }

    public static class Factory implements ExoTrackSelection.Factory {
        private final float bandwidthFraction;
        private final float bufferedFractionToLiveEdgeForQualityIncrease;
        private final Clock clock;
        private final int maxDurationForQualityDecreaseMs;
        private final int maxHeightToDiscard;
        private final int maxWidthToDiscard;
        private final int minDurationForQualityIncreaseMs;
        private final int minDurationToRetainAfterDiscardMs;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Factory() {
            this(10000, 25000, 25000, 0.7f);
        }

        public AdaptiveTrackSelection createAdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, int i4, BandwidthMeter bandwidthMeter, Y y3) {
            return new AdaptiveTrackSelection(trackGroup, iArr, i4, bandwidthMeter, this.minDurationForQualityIncreaseMs, this.maxDurationForQualityDecreaseMs, this.minDurationToRetainAfterDiscardMs, this.maxWidthToDiscard, this.maxHeightToDiscard, this.bandwidthFraction, this.bufferedFractionToLiveEdgeForQualityIncrease, y3, this.clock);
        }

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection.Factory
        public final ExoTrackSelection[] createTrackSelections(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
            Y adaptationCheckpoints = AdaptiveTrackSelection.getAdaptationCheckpoints(definitionArr);
            ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
            for (int i4 = 0; i4 < definitionArr.length; i4++) {
                ExoTrackSelection.Definition definition = definitionArr[i4];
                if (definition != null) {
                    int[] iArr = definition.tracks;
                    if (iArr.length != 0) {
                        exoTrackSelectionArr[i4] = iArr.length == 1 ? new FixedTrackSelection(definition.group, iArr[0], definition.type) : createAdaptiveTrackSelection(definition.group, iArr, definition.type, bandwidthMeter, (Y) adaptationCheckpoints.get(i4));
                    }
                }
            }
            return exoTrackSelectionArr;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public Factory(int i4, int i5, int i6, float f4) {
            this(i4, i5, i6, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, f4, 0.75f, Clock.DEFAULT);
        }

        public Factory(int i4, int i5, int i6, int i7, int i8, float f4) {
            this(i4, i5, i6, i7, i8, f4, 0.75f, Clock.DEFAULT);
        }

        public Factory(int i4, int i5, int i6, float f4, float f5, Clock clock) {
            this(i4, i5, i6, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, f4, f5, clock);
        }

        public Factory(int i4, int i5, int i6, int i7, int i8, float f4, float f5, Clock clock) {
            this.minDurationForQualityIncreaseMs = i4;
            this.maxDurationForQualityDecreaseMs = i5;
            this.minDurationToRetainAfterDiscardMs = i6;
            this.maxWidthToDiscard = i7;
            this.maxHeightToDiscard = i8;
            this.bandwidthFraction = f4;
            this.bufferedFractionToLiveEdgeForQualityIncrease = f5;
            this.clock = clock;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, BandwidthMeter bandwidthMeter) {
        this(trackGroup, iArr, 0, bandwidthMeter, Renderer.DEFAULT_DURATION_TO_PROGRESS_US, 25000L, 25000L, DEFAULT_MAX_WIDTH_TO_DISCARD, DEFAULT_MAX_HEIGHT_TO_DISCARD, 0.7f, 0.75f, z0.f5540h, Clock.DEFAULT);
        W w3 = Y.f5444e;
    }

    private static void addCheckpoint(List<V> list, long[] jArr) {
        long j4 = 0;
        for (long j5 : jArr) {
            j4 += j5;
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            V v4 = list.get(i4);
            if (v4 != null) {
                v4.a(new AdaptationCheckpoint(j4, jArr[i4]));
            }
        }
    }

    private int determineIdealSelectedIndex(long j4, long j5) {
        long allocatedBandwidth = getAllocatedBandwidth(j5);
        int i4 = 0;
        for (int i5 = 0; i5 < this.length; i5++) {
            if (j4 == Long.MIN_VALUE || !isTrackExcluded(i5, j4)) {
                Format format = getFormat(i5);
                if (canSelectFormat(format, format.bitrate, allocatedBandwidth)) {
                    return i5;
                }
                i4 = i5;
            }
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Y getAdaptationCheckpoints(ExoTrackSelection.Definition[] definitionArr) {
        ArrayList arrayList = new ArrayList();
        for (ExoTrackSelection.Definition definition : definitionArr) {
            if (definition == null || definition.tracks.length <= 1) {
                arrayList.add(null);
            } else {
                V vN = Y.n();
                vN.c(new AdaptationCheckpoint(0L, 0L));
                arrayList.add(vN);
            }
        }
        long[][] sortedTrackBitrates = getSortedTrackBitrates(definitionArr);
        int[] iArr = new int[sortedTrackBitrates.length];
        long[] jArr = new long[sortedTrackBitrates.length];
        for (int i4 = 0; i4 < sortedTrackBitrates.length; i4++) {
            long[] jArr2 = sortedTrackBitrates[i4];
            jArr[i4] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        addCheckpoint(arrayList, jArr);
        Y switchOrder = getSwitchOrder(sortedTrackBitrates);
        for (int i5 = 0; i5 < switchOrder.size(); i5++) {
            int iIntValue = ((Integer) switchOrder.get(i5)).intValue();
            int i6 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i6;
            jArr[iIntValue] = sortedTrackBitrates[iIntValue][i6];
            addCheckpoint(arrayList, jArr);
        }
        for (int i7 = 0; i7 < definitionArr.length; i7++) {
            if (arrayList.get(i7) != null) {
                jArr[i7] = jArr[i7] * 2;
            }
        }
        addCheckpoint(arrayList, jArr);
        V vN2 = Y.n();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            V v4 = (V) arrayList.get(i8);
            vN2.c(v4 == null ? Y.r() : v4.h());
        }
        return vN2.h();
    }

    private long getAllocatedBandwidth(long j4) {
        long totalAllocatableBandwidth = getTotalAllocatableBandwidth(j4);
        if (this.adaptationCheckpoints.isEmpty()) {
            return totalAllocatableBandwidth;
        }
        int i4 = 1;
        while (i4 < this.adaptationCheckpoints.size() - 1 && ((AdaptationCheckpoint) this.adaptationCheckpoints.get(i4)).totalBandwidth < totalAllocatableBandwidth) {
            i4++;
        }
        AdaptationCheckpoint adaptationCheckpoint = (AdaptationCheckpoint) this.adaptationCheckpoints.get(i4 - 1);
        AdaptationCheckpoint adaptationCheckpoint2 = (AdaptationCheckpoint) this.adaptationCheckpoints.get(i4);
        long j5 = adaptationCheckpoint.totalBandwidth;
        float f4 = (totalAllocatableBandwidth - j5) / (adaptationCheckpoint2.totalBandwidth - j5);
        long j6 = adaptationCheckpoint.allocatedBandwidth;
        return j6 + ((long) (f4 * (adaptationCheckpoint2.allocatedBandwidth - j6)));
    }

    private long getLastChunkDurationUs(List<? extends MediaChunk> list) {
        if (list.isEmpty()) {
            return C.TIME_UNSET;
        }
        MediaChunk mediaChunk = (MediaChunk) AbstractC0374y.h(list);
        long j4 = mediaChunk.startTimeUs;
        if (j4 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        long j5 = mediaChunk.endTimeUs;
        return j5 != C.TIME_UNSET ? j5 - j4 : C.TIME_UNSET;
    }

    private long getNextChunkDurationUs(MediaChunkIterator[] mediaChunkIteratorArr, List<? extends MediaChunk> list) {
        int i4 = this.selectedIndex;
        if (i4 < mediaChunkIteratorArr.length && mediaChunkIteratorArr[i4].next()) {
            MediaChunkIterator mediaChunkIterator = mediaChunkIteratorArr[this.selectedIndex];
            return mediaChunkIterator.getChunkEndTimeUs() - mediaChunkIterator.getChunkStartTimeUs();
        }
        for (MediaChunkIterator mediaChunkIterator2 : mediaChunkIteratorArr) {
            if (mediaChunkIterator2.next()) {
                return mediaChunkIterator2.getChunkEndTimeUs() - mediaChunkIterator2.getChunkStartTimeUs();
            }
        }
        return getLastChunkDurationUs(list);
    }

    private static long[][] getSortedTrackBitrates(ExoTrackSelection.Definition[] definitionArr) {
        long[][] jArr = new long[definitionArr.length][];
        for (int i4 = 0; i4 < definitionArr.length; i4++) {
            ExoTrackSelection.Definition definition = definitionArr[i4];
            if (definition == null) {
                jArr[i4] = new long[0];
            } else {
                jArr[i4] = new long[definition.tracks.length];
                int i5 = 0;
                while (true) {
                    int[] iArr = definition.tracks;
                    if (i5 >= iArr.length) {
                        break;
                    }
                    long j4 = definition.group.getFormat(iArr[i5]).bitrate;
                    long[] jArr2 = jArr[i4];
                    if (j4 == -1) {
                        j4 = 0;
                    }
                    jArr2[i5] = j4;
                    i5++;
                }
                Arrays.sort(jArr[i4]);
            }
        }
        return jArr;
    }

    private static Y getSwitchOrder(long[][] jArr) {
        w0 w0Var = w0.f5525d;
        w0Var.getClass();
        AbstractC0374y.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(w0Var);
        t0 t0Var = new t0();
        u0 u0Var = new u0(treeMap);
        u0Var.f5523j = t0Var;
        for (int i4 = 0; i4 < jArr.length; i4++) {
            long[] jArr2 = jArr[i4];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i5 = 0;
                while (true) {
                    long[] jArr3 = jArr[i4];
                    double dLog = 0.0d;
                    if (i5 >= jArr3.length) {
                        break;
                    }
                    long j4 = jArr3[i5];
                    if (j4 != -1) {
                        dLog = Math.log(j4);
                    }
                    dArr[i5] = dLog;
                    i5++;
                }
                int i6 = length - 1;
                double d4 = dArr[i6] - dArr[0];
                int i7 = 0;
                while (i7 < i6) {
                    double d5 = dArr[i7];
                    i7++;
                    u0Var.put(Double.valueOf(d4 == 0.0d ? 1.0d : (((d5 + dArr[i7]) * 0.5d) - dArr[0]) / d4), Integer.valueOf(i4));
                }
            }
        }
        return Y.o(u0Var.values());
    }

    private long getTotalAllocatableBandwidth(long j4) {
        long bitrateEstimate = this.bandwidthMeter.getBitrateEstimate();
        this.latestBitrateEstimate = bitrateEstimate;
        long j5 = (long) (bitrateEstimate * this.bandwidthFraction);
        long timeToFirstByteEstimateUs = this.bandwidthMeter.getTimeToFirstByteEstimateUs();
        if (timeToFirstByteEstimateUs == C.TIME_UNSET || j4 == C.TIME_UNSET) {
            return (long) (j5 / this.playbackSpeed);
        }
        float f4 = j4;
        return (long) ((j5 * Math.max((f4 / this.playbackSpeed) - timeToFirstByteEstimateUs, 0.0f)) / f4);
    }

    private long minDurationForQualityIncreaseUs(long j4, long j5) {
        if (j4 == C.TIME_UNSET) {
            return this.minDurationForQualityIncreaseUs;
        }
        if (j5 != C.TIME_UNSET) {
            j4 -= j5;
        }
        return Math.min((long) (j4 * this.bufferedFractionToLiveEdgeForQualityIncrease), this.minDurationForQualityIncreaseUs);
    }

    public boolean canSelectFormat(Format format, int i4, long j4) {
        return ((long) i4) <= j4;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public void disable() {
        this.lastBufferEvaluationMediaChunk = null;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public void enable() {
        this.lastBufferEvaluationMs = C.TIME_UNSET;
        this.lastBufferEvaluationMediaChunk = null;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public int evaluateQueueSize(long j4, List<? extends MediaChunk> list) {
        int i4;
        int i5;
        long jElapsedRealtime = this.clock.elapsedRealtime();
        if (!shouldEvaluateQueueSize(jElapsedRealtime, list)) {
            return list.size();
        }
        this.lastBufferEvaluationMs = jElapsedRealtime;
        this.lastBufferEvaluationMediaChunk = list.isEmpty() ? null : (MediaChunk) AbstractC0374y.h(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long playoutDurationForMediaDuration = Util.getPlayoutDurationForMediaDuration(list.get(size - 1).startTimeUs - j4, this.playbackSpeed);
        long minDurationToRetainAfterDiscardUs = getMinDurationToRetainAfterDiscardUs();
        if (playoutDurationForMediaDuration < minDurationToRetainAfterDiscardUs) {
            return size;
        }
        Format format = getFormat(determineIdealSelectedIndex(jElapsedRealtime, getLastChunkDurationUs(list)));
        for (int i6 = 0; i6 < size; i6++) {
            MediaChunk mediaChunk = list.get(i6);
            Format format2 = mediaChunk.trackFormat;
            if (Util.getPlayoutDurationForMediaDuration(mediaChunk.startTimeUs - j4, this.playbackSpeed) >= minDurationToRetainAfterDiscardUs && format2.bitrate < format.bitrate && (i4 = format2.height) != -1 && i4 <= this.maxHeightToDiscard && (i5 = format2.width) != -1 && i5 <= this.maxWidthToDiscard && i4 < format.height) {
                return i6;
            }
        }
        return size;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public long getLatestBitrateEstimate() {
        return this.latestBitrateEstimate;
    }

    public long getMinDurationToRetainAfterDiscardUs() {
        return this.minDurationToRetainAfterDiscardUs;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public int getSelectedIndex() {
        return this.selectedIndex;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public Object getSelectionData() {
        return null;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public int getSelectionReason() {
        return this.reason;
    }

    @Override // androidx.media3.exoplayer.trackselection.BaseTrackSelection, androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public void onPlaybackSpeed(float f4) {
        this.playbackSpeed = f4;
    }

    public boolean shouldEvaluateQueueSize(long j4, List<? extends MediaChunk> list) {
        long j5 = this.lastBufferEvaluationMs;
        return j5 == C.TIME_UNSET || j4 - j5 >= 1000 || !(list.isEmpty() || ((MediaChunk) AbstractC0374y.h(list)).equals(this.lastBufferEvaluationMediaChunk));
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public void updateSelectedTrack(long j4, long j5, long j6, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr) {
        long jElapsedRealtime = this.clock.elapsedRealtime();
        long nextChunkDurationUs = getNextChunkDurationUs(mediaChunkIteratorArr, list);
        int i4 = this.reason;
        if (i4 == 0) {
            this.reason = 1;
            this.selectedIndex = determineIdealSelectedIndex(jElapsedRealtime, nextChunkDurationUs);
            return;
        }
        int i5 = this.selectedIndex;
        int iIndexOf = list.isEmpty() ? -1 : indexOf(((MediaChunk) AbstractC0374y.h(list)).trackFormat);
        if (iIndexOf != -1) {
            i4 = ((MediaChunk) AbstractC0374y.h(list)).trackSelectionReason;
            i5 = iIndexOf;
        }
        int iDetermineIdealSelectedIndex = determineIdealSelectedIndex(jElapsedRealtime, nextChunkDurationUs);
        if (iDetermineIdealSelectedIndex != i5 && !isTrackExcluded(i5, jElapsedRealtime)) {
            Format format = getFormat(i5);
            Format format2 = getFormat(iDetermineIdealSelectedIndex);
            long jMinDurationForQualityIncreaseUs = minDurationForQualityIncreaseUs(j6, nextChunkDurationUs);
            int i6 = format2.bitrate;
            int i7 = format.bitrate;
            if ((i6 > i7 && j5 < jMinDurationForQualityIncreaseUs) || (i6 < i7 && j5 >= this.maxDurationForQualityDecreaseUs)) {
                iDetermineIdealSelectedIndex = i5;
            }
        }
        if (iDetermineIdealSelectedIndex != i5) {
            i4 = 3;
        }
        this.reason = i4;
        this.selectedIndex = iDetermineIdealSelectedIndex;
    }

    public AdaptiveTrackSelection(TrackGroup trackGroup, int[] iArr, int i4, BandwidthMeter bandwidthMeter, long j4, long j5, long j6, int i5, int i6, float f4, float f5, List<AdaptationCheckpoint> list, Clock clock) {
        long j7;
        super(trackGroup, iArr, i4);
        if (j6 < j4) {
            Log.w(TAG, "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j7 = j4;
        } else {
            j7 = j6;
        }
        this.bandwidthMeter = bandwidthMeter;
        this.minDurationForQualityIncreaseUs = j4 * 1000;
        this.maxDurationForQualityDecreaseUs = j5 * 1000;
        this.minDurationToRetainAfterDiscardUs = j7 * 1000;
        this.maxWidthToDiscard = i5;
        this.maxHeightToDiscard = i6;
        this.bandwidthFraction = f4;
        this.bufferedFractionToLiveEdgeForQualityIncrease = f5;
        this.adaptationCheckpoints = Y.o(list);
        this.clock = clock;
        this.playbackSpeed = 1.0f;
        this.reason = 0;
        this.lastBufferEvaluationMs = C.TIME_UNSET;
        this.latestBitrateEstimate = -2147483647L;
    }
}
