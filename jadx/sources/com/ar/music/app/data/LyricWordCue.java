package com.ar.music.app.data;

import B.j;
import E2.l;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class LyricWordCue {
    public static final int $stable = 0;
    private final int endMs;
    private final int startMs;
    private final String text;

    public LyricWordCue(int i4, int i5, String str) {
        l.e("text", str);
        this.startMs = i4;
        this.endMs = i5;
        this.text = str;
    }

    public static /* synthetic */ LyricWordCue copy$default(LyricWordCue lyricWordCue, int i4, int i5, String str, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i4 = lyricWordCue.startMs;
        }
        if ((i6 & 2) != 0) {
            i5 = lyricWordCue.endMs;
        }
        if ((i6 & 4) != 0) {
            str = lyricWordCue.text;
        }
        return lyricWordCue.copy(i4, i5, str);
    }

    public final int component1() {
        return this.startMs;
    }

    public final int component2() {
        return this.endMs;
    }

    public final String component3() {
        return this.text;
    }

    public final LyricWordCue copy(int i4, int i5, String str) {
        l.e("text", str);
        return new LyricWordCue(i4, i5, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LyricWordCue)) {
            return false;
        }
        LyricWordCue lyricWordCue = (LyricWordCue) obj;
        return this.startMs == lyricWordCue.startMs && this.endMs == lyricWordCue.endMs && l.a(this.text, lyricWordCue.text);
    }

    public final int getEndMs() {
        return this.endMs;
    }

    public final int getStartMs() {
        return this.startMs;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return this.text.hashCode() + AbstractC0649j.a(this.endMs, Integer.hashCode(this.startMs) * 31, 31);
    }

    public String toString() {
        int i4 = this.startMs;
        int i5 = this.endMs;
        String str = this.text;
        StringBuilder sb = new StringBuilder("LyricWordCue(startMs=");
        sb.append(i4);
        sb.append(", endMs=");
        sb.append(i5);
        sb.append(", text=");
        return j.n(sb, str, ")");
    }
}
