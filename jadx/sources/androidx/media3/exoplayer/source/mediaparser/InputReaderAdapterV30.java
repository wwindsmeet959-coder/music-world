package androidx.media3.exoplayer.source.mediaparser;

import android.annotation.SuppressLint;
import android.media.MediaParser$SeekableInputReader;
import androidx.media3.common.DataReader;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"Override"})
@UnstableApi
public final class InputReaderAdapterV30 implements MediaParser$SeekableInputReader {
    private long currentPosition;
    private DataReader dataReader;
    private long lastSeekPosition;
    private long resourceLength;

    public long getAndResetSeekPosition() {
        long j4 = this.lastSeekPosition;
        this.lastSeekPosition = -1L;
        return j4;
    }

    public long getLength() {
        return this.resourceLength;
    }

    public long getPosition() {
        return this.currentPosition;
    }

    public int read(byte[] bArr, int i4, int i5) {
        int i6 = ((DataReader) Util.castNonNull(this.dataReader)).read(bArr, i4, i5);
        this.currentPosition += (long) i6;
        return i6;
    }

    public void seekToPosition(long j4) {
        this.lastSeekPosition = j4;
    }

    public void setCurrentPosition(long j4) {
        this.currentPosition = j4;
    }

    public void setDataReader(DataReader dataReader, long j4) {
        this.dataReader = dataReader;
        this.resourceLength = j4;
        this.lastSeekPosition = -1L;
    }
}
