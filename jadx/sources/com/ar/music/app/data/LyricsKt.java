package com.ar.music.app.data;

import E2.l;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.List;
import p064q2.o;
import p067r2.m;

/* JADX INFO: loaded from: classes.dex */
public final class LyricsKt {
    private static final List<o> LYRIC_STYLES = m.u(new o("karaoke", "Karaoke", "Word-by-word fill sweeps across each line in sync with the song."), new o("apple", "Apple", "Bold focus line blooms and sharpens while neighbours soften away."), new o("holo", "Holo", "Iridescent chrome gradient with a travelling glass shimmer on the active words."), new o("classic", "Classic", "Editorial serif lyric sheet with a warm ink highlight — quiet and refined."), new o("minimal", "Minimal", "Monospaced centre column with a single accent marker on the current line."));

    public static final List<o> getLYRIC_STYLES() {
        return LYRIC_STYLES;
    }

    public static final String lyricStyleLabel(String str) {
        Object next;
        String str2;
        l.e(TtmlNode.ATTR_ID, str);
        Iterator<T> it = LYRIC_STYLES.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!l.a(((o) next).f10138d, str));
        o oVar = (o) next;
        return (oVar == null || (str2 = (String) oVar.f10139e) == null) ? "Karaoke" : str2;
    }
}
