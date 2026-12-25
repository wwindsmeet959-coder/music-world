package androidx.media3.exoplayer.source;

import androidx.media3.common.C;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class MediaLoadData {
    public final int dataType;
    public final long mediaEndTimeMs;
    public final long mediaStartTimeMs;
    public final Format trackFormat;
    public final Object trackSelectionData;
    public final int trackSelectionReason;
    public final int trackType;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MediaLoadData(int i4) {
        this(i4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public MediaLoadData(int i4, int i5, Format format, int i6, Object obj, long j4, long j5) {
        this.dataType = i4;
        this.trackType = i5;
        this.trackFormat = format;
        this.trackSelectionReason = i6;
        this.trackSelectionData = obj;
        this.mediaStartTimeMs = j4;
        this.mediaEndTimeMs = j5;
    }
}
