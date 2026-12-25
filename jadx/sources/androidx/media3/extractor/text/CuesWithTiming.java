package androidx.media3.extractor.text;

import Z1.Y;
import androidx.media3.common.C;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.UnstableApi;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class CuesWithTiming {
    public final Y cues;
    public final long durationUs;
    public final long endTimeUs;
    public final long startTimeUs;

    public CuesWithTiming(List<Cue> list, long j4, long j5) {
        this.cues = Y.o(list);
        this.startTimeUs = j4;
        this.durationUs = j5;
        long j6 = C.TIME_UNSET;
        if (j4 != C.TIME_UNSET && j5 != C.TIME_UNSET) {
            j6 = j4 + j5;
        }
        this.endTimeUs = j6;
    }
}
