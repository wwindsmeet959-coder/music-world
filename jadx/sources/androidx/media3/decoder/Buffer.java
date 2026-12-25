package androidx.media3.decoder;

import androidx.media3.common.C;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public abstract class Buffer {
    private int flags;

    public final void addFlag(int i4) {
        this.flags = i4 | this.flags;
    }

    public void clear() {
        this.flags = 0;
    }

    public final void clearFlag(int i4) {
        this.flags = (~i4) & this.flags;
    }

    public final boolean getFlag(int i4) {
        return (this.flags & i4) == i4;
    }

    public final boolean hasSupplementalData() {
        return getFlag(268435456);
    }

    public final boolean isEndOfStream() {
        return getFlag(4);
    }

    public final boolean isFirstSample() {
        return getFlag(C.BUFFER_FLAG_FIRST_SAMPLE);
    }

    public final boolean isKeyFrame() {
        return getFlag(1);
    }

    public final boolean isLastSample() {
        return getFlag(C.BUFFER_FLAG_LAST_SAMPLE);
    }

    public final boolean notDependedOn() {
        return getFlag(C.BUFFER_FLAG_NOT_DEPENDED_ON);
    }

    public final void setFlags(int i4) {
        this.flags = i4;
    }
}
