package androidx.media3.common;

import Z1.V;
import Z1.W;
import Z1.Y;
import Z1.z0;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.InlineMe;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class Timeline {
    public static final Timeline EMPTY = new Timeline() { // from class: androidx.media3.common.Timeline.1
        @Override // androidx.media3.common.Timeline
        public int getIndexOfPeriod(Object obj) {
            return -1;
        }

        @Override // androidx.media3.common.Timeline
        public Period getPeriod(int i4, Period period, boolean z3) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.Timeline
        public int getPeriodCount() {
            return 0;
        }

        @Override // androidx.media3.common.Timeline
        public Object getUidOfPeriod(int i4) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.Timeline
        public Window getWindow(int i4, Window window, long j4) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.Timeline
        public int getWindowCount() {
            return 0;
        }
    };
    private static final String FIELD_WINDOWS = Util.intToStringMaxRadix(0);
    private static final String FIELD_PERIODS = Util.intToStringMaxRadix(1);
    private static final String FIELD_SHUFFLED_WINDOW_INDICES = Util.intToStringMaxRadix(2);

    public static final class Period {

        @UnstableApi
        public AdPlaybackState adPlaybackState = AdPlaybackState.NONE;

        @UnstableApi
        public long durationUs;
        public Object id;
        public boolean isPlaceholder;

        @UnstableApi
        public long positionInWindowUs;
        public Object uid;
        public int windowIndex;
        private static final String FIELD_WINDOW_INDEX = Util.intToStringMaxRadix(0);
        private static final String FIELD_DURATION_US = Util.intToStringMaxRadix(1);
        private static final String FIELD_POSITION_IN_WINDOW_US = Util.intToStringMaxRadix(2);
        private static final String FIELD_PLACEHOLDER = Util.intToStringMaxRadix(3);
        private static final String FIELD_AD_PLAYBACK_STATE = Util.intToStringMaxRadix(4);

        @UnstableApi
        public static Period fromBundle(Bundle bundle) {
            int i4 = bundle.getInt(FIELD_WINDOW_INDEX, 0);
            long j4 = bundle.getLong(FIELD_DURATION_US, C.TIME_UNSET);
            long j5 = bundle.getLong(FIELD_POSITION_IN_WINDOW_US, 0L);
            boolean z3 = bundle.getBoolean(FIELD_PLACEHOLDER, false);
            Bundle bundle2 = bundle.getBundle(FIELD_AD_PLAYBACK_STATE);
            AdPlaybackState adPlaybackStateFromBundle = bundle2 != null ? AdPlaybackState.fromBundle(bundle2) : AdPlaybackState.NONE;
            Period period = new Period();
            period.set(null, null, i4, j4, j5, adPlaybackStateFromBundle, z3);
            return period;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Period.class.equals(obj.getClass())) {
                return false;
            }
            Period period = (Period) obj;
            return Util.areEqual(this.id, period.id) && Util.areEqual(this.uid, period.uid) && this.windowIndex == period.windowIndex && this.durationUs == period.durationUs && this.positionInWindowUs == period.positionInWindowUs && this.isPlaceholder == period.isPlaceholder && Util.areEqual(this.adPlaybackState, period.adPlaybackState);
        }

        public int getAdCountInAdGroup(int i4) {
            return this.adPlaybackState.getAdGroup(i4).count;
        }

        public long getAdDurationUs(int i4, int i5) {
            AdPlaybackState.AdGroup adGroup = this.adPlaybackState.getAdGroup(i4);
            return adGroup.count != -1 ? adGroup.durationsUs[i5] : C.TIME_UNSET;
        }

        public int getAdGroupCount() {
            return this.adPlaybackState.adGroupCount;
        }

        public int getAdGroupIndexAfterPositionUs(long j4) {
            return this.adPlaybackState.getAdGroupIndexAfterPositionUs(j4, this.durationUs);
        }

        public int getAdGroupIndexForPositionUs(long j4) {
            return this.adPlaybackState.getAdGroupIndexForPositionUs(j4, this.durationUs);
        }

        public long getAdGroupTimeUs(int i4) {
            return this.adPlaybackState.getAdGroup(i4).timeUs;
        }

        public long getAdResumePositionUs() {
            return this.adPlaybackState.adResumePositionUs;
        }

        @UnstableApi
        public int getAdState(int i4, int i5) {
            AdPlaybackState.AdGroup adGroup = this.adPlaybackState.getAdGroup(i4);
            if (adGroup.count != -1) {
                return adGroup.states[i5];
            }
            return 0;
        }

        public Object getAdsId() {
            return this.adPlaybackState.adsId;
        }

        @UnstableApi
        public long getContentResumeOffsetUs(int i4) {
            return this.adPlaybackState.getAdGroup(i4).contentResumeOffsetUs;
        }

        public long getDurationMs() {
            return Util.usToMs(this.durationUs);
        }

        public long getDurationUs() {
            return this.durationUs;
        }

        public int getFirstAdIndexToPlay(int i4) {
            return this.adPlaybackState.getAdGroup(i4).getFirstAdIndexToPlay();
        }

        public int getNextAdIndexToPlay(int i4, int i5) {
            return this.adPlaybackState.getAdGroup(i4).getNextAdIndexToPlay(i5);
        }

        public long getPositionInWindowMs() {
            return Util.usToMs(this.positionInWindowUs);
        }

        public long getPositionInWindowUs() {
            return this.positionInWindowUs;
        }

        public int getRemovedAdGroupCount() {
            return this.adPlaybackState.removedAdGroupCount;
        }

        public boolean hasPlayedAdGroup(int i4) {
            return !this.adPlaybackState.getAdGroup(i4).hasUnplayedAds();
        }

        public int hashCode() {
            Object obj = this.id;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.uid;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.windowIndex) * 31;
            long j4 = this.durationUs;
            int i4 = (iHashCode2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.positionInWindowUs;
            return this.adPlaybackState.hashCode() + ((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.isPlaceholder ? 1 : 0)) * 31);
        }

        @UnstableApi
        public boolean isLivePostrollPlaceholder(int i4) {
            return i4 == getAdGroupCount() - 1 && this.adPlaybackState.isLivePostrollPlaceholder(i4);
        }

        @UnstableApi
        public boolean isServerSideInsertedAdGroup(int i4) {
            return this.adPlaybackState.getAdGroup(i4).isServerSideInserted;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @CanIgnoreReturnValue
        @UnstableApi
        public Period set(Object obj, Object obj2, int i4, long j4, long j5) {
            return set(obj, obj2, i4, j4, j5, AdPlaybackState.NONE, false);
        }

        @UnstableApi
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            int i4 = this.windowIndex;
            if (i4 != 0) {
                bundle.putInt(FIELD_WINDOW_INDEX, i4);
            }
            long j4 = this.durationUs;
            if (j4 != C.TIME_UNSET) {
                bundle.putLong(FIELD_DURATION_US, j4);
            }
            long j5 = this.positionInWindowUs;
            if (j5 != 0) {
                bundle.putLong(FIELD_POSITION_IN_WINDOW_US, j5);
            }
            boolean z3 = this.isPlaceholder;
            if (z3) {
                bundle.putBoolean(FIELD_PLACEHOLDER, z3);
            }
            if (!this.adPlaybackState.equals(AdPlaybackState.NONE)) {
                bundle.putBundle(FIELD_AD_PLAYBACK_STATE, this.adPlaybackState.toBundle());
            }
            return bundle;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @CanIgnoreReturnValue
        @UnstableApi
        public Period set(Object obj, Object obj2, int i4, long j4, long j5, AdPlaybackState adPlaybackState, boolean z3) {
            this.id = obj;
            this.uid = obj2;
            this.windowIndex = i4;
            this.durationUs = j4;
            this.positionInWindowUs = j5;
            this.adPlaybackState = adPlaybackState;
            this.isPlaceholder = z3;
            return this;
        }
    }

    @UnstableApi
    public static final class RemotableTimeline extends Timeline {
        private final Y periods;
        private final int[] shuffledWindowIndices;
        private final int[] windowIndicesInShuffled;
        private final Y windows;

        public RemotableTimeline(Y y3, Y y4, int[] iArr) {
            Assertions.checkArgument(y3.size() == iArr.length);
            this.windows = y3;
            this.periods = y4;
            this.shuffledWindowIndices = iArr;
            this.windowIndicesInShuffled = new int[iArr.length];
            for (int i4 = 0; i4 < iArr.length; i4++) {
                this.windowIndicesInShuffled[iArr[i4]] = i4;
            }
        }

        @Override // androidx.media3.common.Timeline
        public int getFirstWindowIndex(boolean z3) {
            if (isEmpty()) {
                return -1;
            }
            if (z3) {
                return this.shuffledWindowIndices[0];
            }
            return 0;
        }

        @Override // androidx.media3.common.Timeline
        public int getIndexOfPeriod(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.common.Timeline
        public int getLastWindowIndex(boolean z3) {
            if (isEmpty()) {
                return -1;
            }
            return z3 ? this.shuffledWindowIndices[getWindowCount() - 1] : getWindowCount() - 1;
        }

        @Override // androidx.media3.common.Timeline
        public int getNextWindowIndex(int i4, int i5, boolean z3) {
            if (i5 == 1) {
                return i4;
            }
            if (i4 != getLastWindowIndex(z3)) {
                return z3 ? this.shuffledWindowIndices[this.windowIndicesInShuffled[i4] + 1] : i4 + 1;
            }
            if (i5 == 2) {
                return getFirstWindowIndex(z3);
            }
            return -1;
        }

        @Override // androidx.media3.common.Timeline
        public Period getPeriod(int i4, Period period, boolean z3) {
            Period period2 = (Period) this.periods.get(i4);
            period.set(period2.id, period2.uid, period2.windowIndex, period2.durationUs, period2.positionInWindowUs, period2.adPlaybackState, period2.isPlaceholder);
            return period;
        }

        @Override // androidx.media3.common.Timeline
        public int getPeriodCount() {
            return this.periods.size();
        }

        @Override // androidx.media3.common.Timeline
        public int getPreviousWindowIndex(int i4, int i5, boolean z3) {
            if (i5 == 1) {
                return i4;
            }
            if (i4 != getFirstWindowIndex(z3)) {
                return z3 ? this.shuffledWindowIndices[this.windowIndicesInShuffled[i4] - 1] : i4 - 1;
            }
            if (i5 == 2) {
                return getLastWindowIndex(z3);
            }
            return -1;
        }

        @Override // androidx.media3.common.Timeline
        public Object getUidOfPeriod(int i4) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.common.Timeline
        public Window getWindow(int i4, Window window, long j4) {
            Window window2 = (Window) this.windows.get(i4);
            window.set(window2.uid, window2.mediaItem, window2.manifest, window2.presentationStartTimeMs, window2.windowStartTimeMs, window2.elapsedRealtimeEpochOffsetMs, window2.isSeekable, window2.isDynamic, window2.liveConfiguration, window2.defaultPositionUs, window2.durationUs, window2.firstPeriodIndex, window2.lastPeriodIndex, window2.positionInFirstPeriodUs);
            window.isPlaceholder = window2.isPlaceholder;
            return window;
        }

        @Override // androidx.media3.common.Timeline
        public int getWindowCount() {
            return this.windows.size();
        }
    }

    public static final class Window {

        @UnstableApi
        public long defaultPositionUs;

        @UnstableApi
        public long durationUs;
        public long elapsedRealtimeEpochOffsetMs;
        public int firstPeriodIndex;
        public boolean isDynamic;
        public boolean isPlaceholder;
        public boolean isSeekable;
        public int lastPeriodIndex;
        public MediaItem.LiveConfiguration liveConfiguration;
        public Object manifest;

        @UnstableApi
        public long positionInFirstPeriodUs;
        public long presentationStartTimeMs;

        @UnstableApi
        @Deprecated
        public Object tag;
        public long windowStartTimeMs;
        public static final Object SINGLE_WINDOW_UID = new Object();
        private static final Object FAKE_WINDOW_UID = new Object();
        private static final MediaItem PLACEHOLDER_MEDIA_ITEM = new MediaItem.Builder().setMediaId("androidx.media3.common.Timeline").setUri(Uri.EMPTY).build();
        private static final String FIELD_MEDIA_ITEM = Util.intToStringMaxRadix(1);
        private static final String FIELD_PRESENTATION_START_TIME_MS = Util.intToStringMaxRadix(2);
        private static final String FIELD_WINDOW_START_TIME_MS = Util.intToStringMaxRadix(3);
        private static final String FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS = Util.intToStringMaxRadix(4);
        private static final String FIELD_IS_SEEKABLE = Util.intToStringMaxRadix(5);
        private static final String FIELD_IS_DYNAMIC = Util.intToStringMaxRadix(6);
        private static final String FIELD_LIVE_CONFIGURATION = Util.intToStringMaxRadix(7);
        private static final String FIELD_IS_PLACEHOLDER = Util.intToStringMaxRadix(8);
        private static final String FIELD_DEFAULT_POSITION_US = Util.intToStringMaxRadix(9);
        private static final String FIELD_DURATION_US = Util.intToStringMaxRadix(10);
        private static final String FIELD_FIRST_PERIOD_INDEX = Util.intToStringMaxRadix(11);
        private static final String FIELD_LAST_PERIOD_INDEX = Util.intToStringMaxRadix(12);
        private static final String FIELD_POSITION_IN_FIRST_PERIOD_US = Util.intToStringMaxRadix(13);
        public Object uid = SINGLE_WINDOW_UID;
        public MediaItem mediaItem = PLACEHOLDER_MEDIA_ITEM;

        @UnstableApi
        public static Window fromBundle(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(FIELD_MEDIA_ITEM);
            MediaItem mediaItemFromBundle = bundle2 != null ? MediaItem.fromBundle(bundle2) : MediaItem.EMPTY;
            long j4 = bundle.getLong(FIELD_PRESENTATION_START_TIME_MS, C.TIME_UNSET);
            long j5 = bundle.getLong(FIELD_WINDOW_START_TIME_MS, C.TIME_UNSET);
            long j6 = bundle.getLong(FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS, C.TIME_UNSET);
            boolean z3 = bundle.getBoolean(FIELD_IS_SEEKABLE, false);
            boolean z4 = bundle.getBoolean(FIELD_IS_DYNAMIC, false);
            Bundle bundle3 = bundle.getBundle(FIELD_LIVE_CONFIGURATION);
            MediaItem.LiveConfiguration liveConfigurationFromBundle = bundle3 != null ? MediaItem.LiveConfiguration.fromBundle(bundle3) : null;
            boolean z5 = bundle.getBoolean(FIELD_IS_PLACEHOLDER, false);
            long j7 = bundle.getLong(FIELD_DEFAULT_POSITION_US, 0L);
            long j8 = bundle.getLong(FIELD_DURATION_US, C.TIME_UNSET);
            int i4 = bundle.getInt(FIELD_FIRST_PERIOD_INDEX, 0);
            int i5 = bundle.getInt(FIELD_LAST_PERIOD_INDEX, 0);
            long j9 = bundle.getLong(FIELD_POSITION_IN_FIRST_PERIOD_US, 0L);
            Window window = new Window();
            window.set(FAKE_WINDOW_UID, mediaItemFromBundle, null, j4, j5, j6, z3, z4, liveConfigurationFromBundle, j7, j8, i4, i5, j9);
            window.isPlaceholder = z5;
            return window;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Window.class.equals(obj.getClass())) {
                return false;
            }
            Window window = (Window) obj;
            return Util.areEqual(this.uid, window.uid) && Util.areEqual(this.mediaItem, window.mediaItem) && Util.areEqual(this.manifest, window.manifest) && Util.areEqual(this.liveConfiguration, window.liveConfiguration) && this.presentationStartTimeMs == window.presentationStartTimeMs && this.windowStartTimeMs == window.windowStartTimeMs && this.elapsedRealtimeEpochOffsetMs == window.elapsedRealtimeEpochOffsetMs && this.isSeekable == window.isSeekable && this.isDynamic == window.isDynamic && this.isPlaceholder == window.isPlaceholder && this.defaultPositionUs == window.defaultPositionUs && this.durationUs == window.durationUs && this.firstPeriodIndex == window.firstPeriodIndex && this.lastPeriodIndex == window.lastPeriodIndex && this.positionInFirstPeriodUs == window.positionInFirstPeriodUs;
        }

        public long getCurrentUnixTimeMs() {
            return Util.getNowUnixTimeMs(this.elapsedRealtimeEpochOffsetMs);
        }

        public long getDefaultPositionMs() {
            return Util.usToMs(this.defaultPositionUs);
        }

        public long getDefaultPositionUs() {
            return this.defaultPositionUs;
        }

        public long getDurationMs() {
            return Util.usToMs(this.durationUs);
        }

        public long getDurationUs() {
            return this.durationUs;
        }

        public long getPositionInFirstPeriodMs() {
            return Util.usToMs(this.positionInFirstPeriodUs);
        }

        public long getPositionInFirstPeriodUs() {
            return this.positionInFirstPeriodUs;
        }

        public int hashCode() {
            int iHashCode = (this.mediaItem.hashCode() + ((this.uid.hashCode() + 217) * 31)) * 31;
            Object obj = this.manifest;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            MediaItem.LiveConfiguration liveConfiguration = this.liveConfiguration;
            int iHashCode3 = (iHashCode2 + (liveConfiguration != null ? liveConfiguration.hashCode() : 0)) * 31;
            long j4 = this.presentationStartTimeMs;
            int i4 = (iHashCode3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.windowStartTimeMs;
            int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            long j6 = this.elapsedRealtimeEpochOffsetMs;
            int i6 = (((((((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + (this.isSeekable ? 1 : 0)) * 31) + (this.isDynamic ? 1 : 0)) * 31) + (this.isPlaceholder ? 1 : 0)) * 31;
            long j7 = this.defaultPositionUs;
            int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
            long j8 = this.durationUs;
            int i8 = (((((i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.firstPeriodIndex) * 31) + this.lastPeriodIndex) * 31;
            long j9 = this.positionInFirstPeriodUs;
            return i8 + ((int) (j9 ^ (j9 >>> 32)));
        }

        public boolean isLive() {
            return this.liveConfiguration != null;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        public Window set(Object obj, MediaItem mediaItem, Object obj2, long j4, long j5, long j6, boolean z3, boolean z4, MediaItem.LiveConfiguration liveConfiguration, long j7, long j8, int i4, int i5, long j9) {
            MediaItem.LocalConfiguration localConfiguration;
            this.uid = obj;
            this.mediaItem = mediaItem != null ? mediaItem : PLACEHOLDER_MEDIA_ITEM;
            this.tag = (mediaItem == null || (localConfiguration = mediaItem.localConfiguration) == null) ? null : localConfiguration.tag;
            this.manifest = obj2;
            this.presentationStartTimeMs = j4;
            this.windowStartTimeMs = j5;
            this.elapsedRealtimeEpochOffsetMs = j6;
            this.isSeekable = z3;
            this.isDynamic = z4;
            this.liveConfiguration = liveConfiguration;
            this.defaultPositionUs = j7;
            this.durationUs = j8;
            this.firstPeriodIndex = i4;
            this.lastPeriodIndex = i5;
            this.positionInFirstPeriodUs = j9;
            this.isPlaceholder = false;
            return this;
        }

        @UnstableApi
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            if (!MediaItem.EMPTY.equals(this.mediaItem)) {
                bundle.putBundle(FIELD_MEDIA_ITEM, this.mediaItem.toBundle());
            }
            long j4 = this.presentationStartTimeMs;
            if (j4 != C.TIME_UNSET) {
                bundle.putLong(FIELD_PRESENTATION_START_TIME_MS, j4);
            }
            long j5 = this.windowStartTimeMs;
            if (j5 != C.TIME_UNSET) {
                bundle.putLong(FIELD_WINDOW_START_TIME_MS, j5);
            }
            long j6 = this.elapsedRealtimeEpochOffsetMs;
            if (j6 != C.TIME_UNSET) {
                bundle.putLong(FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS, j6);
            }
            boolean z3 = this.isSeekable;
            if (z3) {
                bundle.putBoolean(FIELD_IS_SEEKABLE, z3);
            }
            boolean z4 = this.isDynamic;
            if (z4) {
                bundle.putBoolean(FIELD_IS_DYNAMIC, z4);
            }
            MediaItem.LiveConfiguration liveConfiguration = this.liveConfiguration;
            if (liveConfiguration != null) {
                bundle.putBundle(FIELD_LIVE_CONFIGURATION, liveConfiguration.toBundle());
            }
            boolean z5 = this.isPlaceholder;
            if (z5) {
                bundle.putBoolean(FIELD_IS_PLACEHOLDER, z5);
            }
            long j7 = this.defaultPositionUs;
            if (j7 != 0) {
                bundle.putLong(FIELD_DEFAULT_POSITION_US, j7);
            }
            long j8 = this.durationUs;
            if (j8 != C.TIME_UNSET) {
                bundle.putLong(FIELD_DURATION_US, j8);
            }
            int i4 = this.firstPeriodIndex;
            if (i4 != 0) {
                bundle.putInt(FIELD_FIRST_PERIOD_INDEX, i4);
            }
            int i5 = this.lastPeriodIndex;
            if (i5 != 0) {
                bundle.putInt(FIELD_LAST_PERIOD_INDEX, i5);
            }
            long j9 = this.positionInFirstPeriodUs;
            if (j9 != 0) {
                bundle.putLong(FIELD_POSITION_IN_FIRST_PERIOD_US, j9);
            }
            return bundle;
        }
    }

    @UnstableApi
    public Timeline() {
    }

    @UnstableApi
    public static Timeline fromBundle(Bundle bundle) {
        Y yFromBundleListRetriever = fromBundleListRetriever(new C.r(16), bundle.getBinder(FIELD_WINDOWS));
        Y yFromBundleListRetriever2 = fromBundleListRetriever(new C.r(17), bundle.getBinder(FIELD_PERIODS));
        int[] intArray = bundle.getIntArray(FIELD_SHUFFLED_WINDOW_INDICES);
        if (intArray == null) {
            intArray = generateUnshuffledIndices(yFromBundleListRetriever.size());
        }
        return new RemotableTimeline(yFromBundleListRetriever, yFromBundleListRetriever2, intArray);
    }

    private static <T> Y fromBundleListRetriever(Y1.d dVar, IBinder iBinder) {
        if (iBinder != null) {
            return BundleCollectionUtil.fromBundleList(dVar, BundleListRetriever.getList(iBinder));
        }
        W w3 = Y.f5444e;
        return z0.f5540h;
    }

    private static int[] generateUnshuffledIndices(int i4) {
        int[] iArr = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            iArr[i5] = i5;
        }
        return iArr;
    }

    @UnstableApi
    public final Timeline copyWithSingleWindow(int i4) {
        if (getWindowCount() == 1) {
            return this;
        }
        Window window = getWindow(i4, new Window(), 0L);
        V vN = Y.n();
        int i5 = window.firstPeriodIndex;
        while (true) {
            int i6 = window.lastPeriodIndex;
            if (i5 > i6) {
                window.lastPeriodIndex = i6 - window.firstPeriodIndex;
                window.firstPeriodIndex = 0;
                return new RemotableTimeline(Y.t(window), vN.h(), new int[]{0});
            }
            Period period = getPeriod(i5, new Period(), true);
            period.windowIndex = 0;
            vN.a(period);
            i5++;
        }
    }

    public boolean equals(Object obj) {
        int lastWindowIndex;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timeline)) {
            return false;
        }
        Timeline timeline = (Timeline) obj;
        if (timeline.getWindowCount() != getWindowCount() || timeline.getPeriodCount() != getPeriodCount()) {
            return false;
        }
        Window window = new Window();
        Period period = new Period();
        Window window2 = new Window();
        Period period2 = new Period();
        for (int i4 = 0; i4 < getWindowCount(); i4++) {
            if (!getWindow(i4, window).equals(timeline.getWindow(i4, window2))) {
                return false;
            }
        }
        for (int i5 = 0; i5 < getPeriodCount(); i5++) {
            if (!getPeriod(i5, period, true).equals(timeline.getPeriod(i5, period2, true))) {
                return false;
            }
        }
        int firstWindowIndex = getFirstWindowIndex(true);
        if (firstWindowIndex != timeline.getFirstWindowIndex(true) || (lastWindowIndex = getLastWindowIndex(true)) != timeline.getLastWindowIndex(true)) {
            return false;
        }
        while (firstWindowIndex != lastWindowIndex) {
            int nextWindowIndex = getNextWindowIndex(firstWindowIndex, 0, true);
            if (nextWindowIndex != timeline.getNextWindowIndex(firstWindowIndex, 0, true)) {
                return false;
            }
            firstWindowIndex = nextWindowIndex;
        }
        return true;
    }

    public int getFirstWindowIndex(boolean z3) {
        return isEmpty() ? -1 : 0;
    }

    public abstract int getIndexOfPeriod(Object obj);

    public int getLastWindowIndex(boolean z3) {
        if (isEmpty()) {
            return -1;
        }
        return getWindowCount() - 1;
    }

    public final int getNextPeriodIndex(int i4, Period period, Window window, int i5, boolean z3) {
        int i6 = getPeriod(i4, period).windowIndex;
        if (getWindow(i6, window).lastPeriodIndex != i4) {
            return i4 + 1;
        }
        int nextWindowIndex = getNextWindowIndex(i6, i5, z3);
        if (nextWindowIndex == -1) {
            return -1;
        }
        return getWindow(nextWindowIndex, window).firstPeriodIndex;
    }

    public int getNextWindowIndex(int i4, int i5, boolean z3) {
        if (i5 == 0) {
            if (i4 == getLastWindowIndex(z3)) {
                return -1;
            }
            return i4 + 1;
        }
        if (i5 == 1) {
            return i4;
        }
        if (i5 == 2) {
            return i4 == getLastWindowIndex(z3) ? getFirstWindowIndex(z3) : i4 + 1;
        }
        throw new IllegalStateException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Period getPeriod(int i4, Period period) {
        return getPeriod(i4, period, false);
    }

    public abstract Period getPeriod(int i4, Period period, boolean z3);

    public Period getPeriodByUid(Object obj, Period period) {
        return getPeriod(getIndexOfPeriod(obj), period, true);
    }

    public abstract int getPeriodCount();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @InlineMe(replacement = "this.getPeriodPositionUs(window, period, windowIndex, windowPositionUs)")
    @UnstableApi
    @Deprecated
    public final Pair<Object, Long> getPeriodPosition(Window window, Period period, int i4, long j4) {
        return getPeriodPositionUs(window, period, i4, j4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Pair<Object, Long> getPeriodPositionUs(Window window, Period period, int i4, long j4) {
        return (Pair) Assertions.checkNotNull(getPeriodPositionUs(window, period, i4, j4, 0L));
    }

    public int getPreviousWindowIndex(int i4, int i5, boolean z3) {
        if (i5 == 0) {
            if (i4 == getFirstWindowIndex(z3)) {
                return -1;
            }
            return i4 - 1;
        }
        if (i5 == 1) {
            return i4;
        }
        if (i5 == 2) {
            return i4 == getFirstWindowIndex(z3) ? getLastWindowIndex(z3) : i4 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object getUidOfPeriod(int i4);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Window getWindow(int i4, Window window) {
        return getWindow(i4, window, 0L);
    }

    public abstract Window getWindow(int i4, Window window, long j4);

    public abstract int getWindowCount();

    public int hashCode() {
        Window window = new Window();
        Period period = new Period();
        int windowCount = getWindowCount() + 217;
        for (int i4 = 0; i4 < getWindowCount(); i4++) {
            windowCount = (windowCount * 31) + getWindow(i4, window).hashCode();
        }
        int periodCount = getPeriodCount() + (windowCount * 31);
        for (int i5 = 0; i5 < getPeriodCount(); i5++) {
            periodCount = (periodCount * 31) + getPeriod(i5, period, true).hashCode();
        }
        int firstWindowIndex = getFirstWindowIndex(true);
        while (firstWindowIndex != -1) {
            periodCount = (periodCount * 31) + firstWindowIndex;
            firstWindowIndex = getNextWindowIndex(firstWindowIndex, 0, true);
        }
        return periodCount;
    }

    public final boolean isEmpty() {
        return getWindowCount() == 0;
    }

    public final boolean isLastPeriod(int i4, Period period, Window window, int i5, boolean z3) {
        return getNextPeriodIndex(i4, period, window, i5, z3) == -1;
    }

    @UnstableApi
    public final Bundle toBundle() {
        ArrayList arrayList = new ArrayList();
        int windowCount = getWindowCount();
        Window window = new Window();
        for (int i4 = 0; i4 < windowCount; i4++) {
            arrayList.add(getWindow(i4, window, 0L).toBundle());
        }
        ArrayList arrayList2 = new ArrayList();
        int periodCount = getPeriodCount();
        Period period = new Period();
        for (int i5 = 0; i5 < periodCount; i5++) {
            arrayList2.add(getPeriod(i5, period, false).toBundle());
        }
        int[] iArr = new int[windowCount];
        if (windowCount > 0) {
            iArr[0] = getFirstWindowIndex(true);
        }
        for (int i6 = 1; i6 < windowCount; i6++) {
            iArr[i6] = getNextWindowIndex(iArr[i6 - 1], 0, true);
        }
        Bundle bundle = new Bundle();
        bundle.putBinder(FIELD_WINDOWS, new BundleListRetriever(arrayList));
        bundle.putBinder(FIELD_PERIODS, new BundleListRetriever(arrayList2));
        bundle.putIntArray(FIELD_SHUFFLED_WINDOW_INDICES, iArr);
        return bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @InlineMe(replacement = "this.getPeriodPositionUs(window, period, windowIndex, windowPositionUs, defaultPositionProjectionUs)")
    @UnstableApi
    @Deprecated
    public final Pair<Object, Long> getPeriodPosition(Window window, Period period, int i4, long j4, long j5) {
        return getPeriodPositionUs(window, period, i4, j4, j5);
    }

    public final Pair<Object, Long> getPeriodPositionUs(Window window, Period period, int i4, long j4, long j5) {
        Assertions.checkIndex(i4, 0, getWindowCount());
        getWindow(i4, window, j5);
        if (j4 == C.TIME_UNSET) {
            j4 = window.getDefaultPositionUs();
            if (j4 == C.TIME_UNSET) {
                return null;
            }
        }
        int i5 = window.firstPeriodIndex;
        getPeriod(i5, period);
        while (i5 < window.lastPeriodIndex && period.positionInWindowUs != j4) {
            int i6 = i5 + 1;
            if (getPeriod(i6, period).positionInWindowUs > j4) {
                break;
            }
            i5 = i6;
        }
        getPeriod(i5, period, true);
        long jMin = j4 - period.positionInWindowUs;
        long j6 = period.durationUs;
        if (j6 != C.TIME_UNSET) {
            jMin = Math.min(jMin, j6 - 1);
        }
        return Pair.create(Assertions.checkNotNull(period.uid), Long.valueOf(Math.max(0L, jMin)));
    }
}
