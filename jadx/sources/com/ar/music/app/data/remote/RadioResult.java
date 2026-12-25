package com.ar.music.app.data.remote;

import E2.l;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class RadioResult {
    public static final int $stable = 8;
    private final String mood;
    private final List<RawTrack> tracks;

    public RadioResult(String str, List<RawTrack> list) {
        l.e("mood", str);
        l.e("tracks", list);
        this.mood = str;
        this.tracks = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.remote.RadioResult */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RadioResult copy$default(RadioResult radioResult, String str, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = radioResult.mood;
        }
        if ((i4 & 2) != 0) {
            list = radioResult.tracks;
        }
        return radioResult.copy(str, list);
    }

    public final String component1() {
        return this.mood;
    }

    public final List<RawTrack> component2() {
        return this.tracks;
    }

    public final RadioResult copy(String str, List<RawTrack> list) {
        l.e("mood", str);
        l.e("tracks", list);
        return new RadioResult(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RadioResult)) {
            return false;
        }
        RadioResult radioResult = (RadioResult) obj;
        return l.a(this.mood, radioResult.mood) && l.a(this.tracks, radioResult.tracks);
    }

    public final String getMood() {
        return this.mood;
    }

    public final List<RawTrack> getTracks() {
        return this.tracks;
    }

    public int hashCode() {
        return this.tracks.hashCode() + (this.mood.hashCode() * 31);
    }

    public String toString() {
        return "RadioResult(mood=" + this.mood + ", tracks=" + this.tracks + ")";
    }
}
