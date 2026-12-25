package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.Player;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class SessionPositionInfo {
    public static final SessionPositionInfo DEFAULT;
    public static final Player.PositionInfo DEFAULT_POSITION_INFO;
    private static final String FIELD_BUFFERED_PERCENTAGE;
    static final String FIELD_BUFFERED_POSITION_MS;
    static final String FIELD_CONTENT_BUFFERED_POSITION_MS;
    private static final String FIELD_CONTENT_DURATION_MS;
    private static final String FIELD_CURRENT_LIVE_OFFSET_MS;
    private static final String FIELD_DURATION_MS;
    private static final String FIELD_EVENT_TIME_MS;
    private static final String FIELD_IS_PLAYING_AD;
    static final String FIELD_POSITION_INFO;
    private static final String FIELD_TOTAL_BUFFERED_DURATION_MS;
    public final int bufferedPercentage;
    public final long bufferedPositionMs;
    public final long contentBufferedPositionMs;
    public final long contentDurationMs;
    public final long currentLiveOffsetMs;
    public final long durationMs;
    public final long eventTimeMs;
    public final boolean isPlayingAd;
    public final Player.PositionInfo positionInfo;
    public final long totalBufferedDurationMs;

    static {
        Player.PositionInfo positionInfo = new Player.PositionInfo(null, 0, null, null, 0, 0L, 0L, -1, -1);
        DEFAULT_POSITION_INFO = positionInfo;
        DEFAULT = new SessionPositionInfo(positionInfo, false, androidx.media3.common.C.TIME_UNSET, androidx.media3.common.C.TIME_UNSET, 0L, 0, 0L, androidx.media3.common.C.TIME_UNSET, androidx.media3.common.C.TIME_UNSET, 0L);
        FIELD_POSITION_INFO = Util.intToStringMaxRadix(0);
        FIELD_IS_PLAYING_AD = Util.intToStringMaxRadix(1);
        FIELD_EVENT_TIME_MS = Util.intToStringMaxRadix(2);
        FIELD_DURATION_MS = Util.intToStringMaxRadix(3);
        FIELD_BUFFERED_POSITION_MS = Util.intToStringMaxRadix(4);
        FIELD_BUFFERED_PERCENTAGE = Util.intToStringMaxRadix(5);
        FIELD_TOTAL_BUFFERED_DURATION_MS = Util.intToStringMaxRadix(6);
        FIELD_CURRENT_LIVE_OFFSET_MS = Util.intToStringMaxRadix(7);
        FIELD_CONTENT_DURATION_MS = Util.intToStringMaxRadix(8);
        FIELD_CONTENT_BUFFERED_POSITION_MS = Util.intToStringMaxRadix(9);
    }

    public SessionPositionInfo(Player.PositionInfo positionInfo, boolean z3, long j4, long j5, long j6, int i4, long j7, long j8, long j9, long j10) {
        Assertions.checkArgument(z3 == (positionInfo.adGroupIndex != -1));
        this.positionInfo = positionInfo;
        this.isPlayingAd = z3;
        this.eventTimeMs = j4;
        this.durationMs = j5;
        this.bufferedPositionMs = j6;
        this.bufferedPercentage = i4;
        this.totalBufferedDurationMs = j7;
        this.currentLiveOffsetMs = j8;
        this.contentDurationMs = j9;
        this.contentBufferedPositionMs = j10;
    }

    public static SessionPositionInfo fromBundle(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(FIELD_POSITION_INFO);
        return new SessionPositionInfo(bundle2 == null ? DEFAULT_POSITION_INFO : Player.PositionInfo.fromBundle(bundle2), bundle.getBoolean(FIELD_IS_PLAYING_AD, false), bundle.getLong(FIELD_EVENT_TIME_MS, androidx.media3.common.C.TIME_UNSET), bundle.getLong(FIELD_DURATION_MS, androidx.media3.common.C.TIME_UNSET), bundle.getLong(FIELD_BUFFERED_POSITION_MS, 0L), bundle.getInt(FIELD_BUFFERED_PERCENTAGE, 0), bundle.getLong(FIELD_TOTAL_BUFFERED_DURATION_MS, 0L), bundle.getLong(FIELD_CURRENT_LIVE_OFFSET_MS, androidx.media3.common.C.TIME_UNSET), bundle.getLong(FIELD_CONTENT_DURATION_MS, androidx.media3.common.C.TIME_UNSET), bundle.getLong(FIELD_CONTENT_BUFFERED_POSITION_MS, 0L));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SessionPositionInfo.class != obj.getClass()) {
            return false;
        }
        SessionPositionInfo sessionPositionInfo = (SessionPositionInfo) obj;
        return this.eventTimeMs == sessionPositionInfo.eventTimeMs && this.positionInfo.equals(sessionPositionInfo.positionInfo) && this.isPlayingAd == sessionPositionInfo.isPlayingAd && this.durationMs == sessionPositionInfo.durationMs && this.bufferedPositionMs == sessionPositionInfo.bufferedPositionMs && this.bufferedPercentage == sessionPositionInfo.bufferedPercentage && this.totalBufferedDurationMs == sessionPositionInfo.totalBufferedDurationMs && this.currentLiveOffsetMs == sessionPositionInfo.currentLiveOffsetMs && this.contentDurationMs == sessionPositionInfo.contentDurationMs && this.contentBufferedPositionMs == sessionPositionInfo.contentBufferedPositionMs;
    }

    public SessionPositionInfo filterByAvailableCommands(boolean z3, boolean z4) {
        if (z3 && z4) {
            return this;
        }
        return new SessionPositionInfo(this.positionInfo.filterByAvailableCommands(z3, z4), z3 && this.isPlayingAd, this.eventTimeMs, z3 ? this.durationMs : androidx.media3.common.C.TIME_UNSET, z3 ? this.bufferedPositionMs : 0L, z3 ? this.bufferedPercentage : 0, z3 ? this.totalBufferedDurationMs : 0L, z3 ? this.currentLiveOffsetMs : androidx.media3.common.C.TIME_UNSET, z3 ? this.contentDurationMs : androidx.media3.common.C.TIME_UNSET, z3 ? this.contentBufferedPositionMs : 0L);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.positionInfo, Boolean.valueOf(this.isPlayingAd)});
    }

    public Bundle toBundle(int i4) {
        Bundle bundle = new Bundle();
        if (i4 < 3 || !DEFAULT_POSITION_INFO.equalsForBundling(this.positionInfo)) {
            bundle.putBundle(FIELD_POSITION_INFO, this.positionInfo.toBundle(i4));
        }
        boolean z3 = this.isPlayingAd;
        if (z3) {
            bundle.putBoolean(FIELD_IS_PLAYING_AD, z3);
        }
        long j4 = this.eventTimeMs;
        if (j4 != androidx.media3.common.C.TIME_UNSET) {
            bundle.putLong(FIELD_EVENT_TIME_MS, j4);
        }
        long j5 = this.durationMs;
        if (j5 != androidx.media3.common.C.TIME_UNSET) {
            bundle.putLong(FIELD_DURATION_MS, j5);
        }
        if (i4 < 3 || this.bufferedPositionMs != 0) {
            bundle.putLong(FIELD_BUFFERED_POSITION_MS, this.bufferedPositionMs);
        }
        int i5 = this.bufferedPercentage;
        if (i5 != 0) {
            bundle.putInt(FIELD_BUFFERED_PERCENTAGE, i5);
        }
        long j6 = this.totalBufferedDurationMs;
        if (j6 != 0) {
            bundle.putLong(FIELD_TOTAL_BUFFERED_DURATION_MS, j6);
        }
        long j7 = this.currentLiveOffsetMs;
        if (j7 != androidx.media3.common.C.TIME_UNSET) {
            bundle.putLong(FIELD_CURRENT_LIVE_OFFSET_MS, j7);
        }
        long j8 = this.contentDurationMs;
        if (j8 != androidx.media3.common.C.TIME_UNSET) {
            bundle.putLong(FIELD_CONTENT_DURATION_MS, j8);
        }
        if (i4 < 3 || this.contentBufferedPositionMs != 0) {
            bundle.putLong(FIELD_CONTENT_BUFFERED_POSITION_MS, this.contentBufferedPositionMs);
        }
        return bundle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SessionPositionInfo {PositionInfo {mediaItemIndex=");
        sb.append(this.positionInfo.mediaItemIndex);
        sb.append(", periodIndex=");
        sb.append(this.positionInfo.periodIndex);
        sb.append(", positionMs=");
        sb.append(this.positionInfo.positionMs);
        sb.append(", contentPositionMs=");
        sb.append(this.positionInfo.contentPositionMs);
        sb.append(", adGroupIndex=");
        sb.append(this.positionInfo.adGroupIndex);
        sb.append(", adIndexInAdGroup=");
        sb.append(this.positionInfo.adIndexInAdGroup);
        sb.append("}, isPlayingAd=");
        sb.append(this.isPlayingAd);
        sb.append(", eventTimeMs=");
        sb.append(this.eventTimeMs);
        sb.append(", durationMs=");
        sb.append(this.durationMs);
        sb.append(", bufferedPositionMs=");
        sb.append(this.bufferedPositionMs);
        sb.append(", bufferedPercentage=");
        sb.append(this.bufferedPercentage);
        sb.append(", totalBufferedDurationMs=");
        sb.append(this.totalBufferedDurationMs);
        sb.append(", currentLiveOffsetMs=");
        sb.append(this.currentLiveOffsetMs);
        sb.append(", contentDurationMs=");
        sb.append(this.contentDurationMs);
        sb.append(", contentBufferedPositionMs=");
        return B.j.h(this.contentBufferedPositionMs, "}", sb);
    }
}
