package com.ar.music.app.data;

import B.j;
import E2.l;
import java.util.List;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class LyricCue {
    public static final int $stable = 8;
    private final int endMs;
    private final int startMs;
    private final String text;
    private final List<LyricWordCue> words;

    public LyricCue(int i4, int i5, String str, List<LyricWordCue> list) {
        l.e("text", str);
        l.e("words", list);
        this.startMs = i4;
        this.endMs = i5;
        this.text = str;
        this.words = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.ar.music.app.data.LyricCue */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LyricCue copy$default(LyricCue lyricCue, int i4, int i5, String str, List list, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i4 = lyricCue.startMs;
        }
        if ((i6 & 2) != 0) {
            i5 = lyricCue.endMs;
        }
        if ((i6 & 4) != 0) {
            str = lyricCue.text;
        }
        if ((i6 & 8) != 0) {
            list = lyricCue.words;
        }
        return lyricCue.copy(i4, i5, str, list);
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

    public final List<LyricWordCue> component4() {
        return this.words;
    }

    public final LyricCue copy(int i4, int i5, String str, List<LyricWordCue> list) {
        l.e("text", str);
        l.e("words", list);
        return new LyricCue(i4, i5, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LyricCue)) {
            return false;
        }
        LyricCue lyricCue = (LyricCue) obj;
        return this.startMs == lyricCue.startMs && this.endMs == lyricCue.endMs && l.a(this.text, lyricCue.text) && l.a(this.words, lyricCue.words);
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

    public final List<LyricWordCue> getWords() {
        return this.words;
    }

    public int hashCode() {
        return this.words.hashCode() + j.b(AbstractC0649j.a(this.endMs, Integer.hashCode(this.startMs) * 31, 31), 31, this.text);
    }

    public String toString() {
        return "LyricCue(startMs=" + this.startMs + ", endMs=" + this.endMs + ", text=" + this.text + ", words=" + this.words + ")";
    }
}
