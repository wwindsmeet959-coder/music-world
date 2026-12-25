package androidx.media3.exoplayer.text;

import Z1.Y;
import androidx.media3.extractor.text.CuesWithTiming;

/* JADX INFO: loaded from: classes.dex */
interface CuesResolver {
    boolean addCues(CuesWithTiming cuesWithTiming, long j4);

    void clear();

    void discardCuesBeforeTimeUs(long j4);

    Y getCuesAtTimeUs(long j4);

    long getNextCueChangeTimeUs(long j4);

    long getPreviousCueChangeTimeUs(long j4);
}
