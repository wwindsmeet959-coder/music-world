package com.ar.music.app.data.remote;

import E2.l;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class LatestResult {
    public static final int $stable = 8;
    private final List<RawTrack> tracks;
    private final int year;

    public LatestResult(List<RawTrack> list, int i4) {
        l.e("tracks", list);
        this.tracks = list;
        this.year = i4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.remote.LatestResult */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LatestResult copy$default(LatestResult latestResult, List list, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            list = latestResult.tracks;
        }
        if ((i5 & 2) != 0) {
            i4 = latestResult.year;
        }
        return latestResult.copy(list, i4);
    }

    public final List<RawTrack> component1() {
        return this.tracks;
    }

    public final int component2() {
        return this.year;
    }

    public final LatestResult copy(List<RawTrack> list, int i4) {
        l.e("tracks", list);
        return new LatestResult(list, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatestResult)) {
            return false;
        }
        LatestResult latestResult = (LatestResult) obj;
        return l.a(this.tracks, latestResult.tracks) && this.year == latestResult.year;
    }

    public final List<RawTrack> getTracks() {
        return this.tracks;
    }

    public final int getYear() {
        return this.year;
    }

    public int hashCode() {
        return Integer.hashCode(this.year) + (this.tracks.hashCode() * 31);
    }

    public String toString() {
        return "LatestResult(tracks=" + this.tracks + ", year=" + this.year + ")";
    }
}
