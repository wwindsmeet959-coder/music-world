package com.ar.music.app.data.remote;

import E2.l;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class TrendingResult {
    public static final int $stable = 8;
    private final String chartTitle;
    private final List<RawTrack> tracks;

    public TrendingResult(String str, List<RawTrack> list) {
        l.e("chartTitle", str);
        l.e("tracks", list);
        this.chartTitle = str;
        this.tracks = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.remote.TrendingResult */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrendingResult copy$default(TrendingResult trendingResult, String str, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = trendingResult.chartTitle;
        }
        if ((i4 & 2) != 0) {
            list = trendingResult.tracks;
        }
        return trendingResult.copy(str, list);
    }

    public final String component1() {
        return this.chartTitle;
    }

    public final List<RawTrack> component2() {
        return this.tracks;
    }

    public final TrendingResult copy(String str, List<RawTrack> list) {
        l.e("chartTitle", str);
        l.e("tracks", list);
        return new TrendingResult(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrendingResult)) {
            return false;
        }
        TrendingResult trendingResult = (TrendingResult) obj;
        return l.a(this.chartTitle, trendingResult.chartTitle) && l.a(this.tracks, trendingResult.tracks);
    }

    public final String getChartTitle() {
        return this.chartTitle;
    }

    public final List<RawTrack> getTracks() {
        return this.tracks;
    }

    public int hashCode() {
        return this.tracks.hashCode() + (this.chartTitle.hashCode() * 31);
    }

    public String toString() {
        return "TrendingResult(chartTitle=" + this.chartTitle + ", tracks=" + this.tracks + ")";
    }
}
