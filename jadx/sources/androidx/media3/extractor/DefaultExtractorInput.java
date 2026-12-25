package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class DefaultExtractorInput implements ExtractorInput {
    private static final int PEEK_MAX_FREE_SPACE = 524288;
    private static final int PEEK_MIN_FREE_SPACE_AFTER_RESIZE = 65536;
    private static final int SCRATCH_SPACE_SIZE = 4096;
    private final DataReader dataReader;
    private int peekBufferLength;
    private int peekBufferPosition;
    private long position;
    private final long streamLength;
    private byte[] peekBuffer = new byte[65536];
    private final byte[] scratchSpace = new byte[4096];

    static {
        MediaLibraryInfo.registerModule("media3.extractor");
    }

    public DefaultExtractorInput(DataReader dataReader, long j4, long j5) {
        this.dataReader = dataReader;
        this.position = j4;
        this.streamLength = j5;
    }

    private void commitBytesRead(int i4) {
        if (i4 != -1) {
            this.position += (long) i4;
        }
    }

    private void ensureSpaceForPeek(int i4) {
        int i5 = this.peekBufferPosition + i4;
        byte[] bArr = this.peekBuffer;
        if (i5 > bArr.length) {
            this.peekBuffer = Arrays.copyOf(this.peekBuffer, Util.constrainValue(bArr.length * 2, 65536 + i5, i5 + PEEK_MAX_FREE_SPACE));
        }
    }

    private int readFromPeekBuffer(byte[] bArr, int i4, int i5) {
        int i6 = this.peekBufferLength;
        if (i6 == 0) {
            return 0;
        }
        int iMin = Math.min(i6, i5);
        System.arraycopy(this.peekBuffer, 0, bArr, i4, iMin);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private int readFromUpstream(byte[] bArr, int i4, int i5, int i6, boolean z3) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i7 = this.dataReader.read(bArr, i4 + i6, i5 - i6);
        if (i7 != -1) {
            return i6 + i7;
        }
        if (i6 == 0 && z3) {
            return -1;
        }
        throw new EOFException();
    }

    private int skipFromPeekBuffer(int i4) {
        int iMin = Math.min(this.peekBufferLength, i4);
        updatePeekBuffer(iMin);
        return iMin;
    }

    private void updatePeekBuffer(int i4) {
        int i5 = this.peekBufferLength - i4;
        this.peekBufferLength = i5;
        this.peekBufferPosition = 0;
        byte[] bArr = this.peekBuffer;
        byte[] bArr2 = i5 < bArr.length - PEEK_MAX_FREE_SPACE ? new byte[65536 + i5] : bArr;
        System.arraycopy(bArr, i4, bArr2, 0, i5);
        this.peekBuffer = bArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.extractor.ExtractorInput
    public boolean advancePeekPosition(int i4, boolean z3) throws EOFException, InterruptedIOException {
        ensureSpaceForPeek(i4);
        int fromUpstream = this.peekBufferLength - this.peekBufferPosition;
        while (fromUpstream < i4) {
            fromUpstream = readFromUpstream(this.peekBuffer, this.peekBufferPosition, i4, fromUpstream, z3);
            if (fromUpstream == -1) {
                return false;
            }
            this.peekBufferLength = this.peekBufferPosition + fromUpstream;
        }
        this.peekBufferPosition += i4;
        return true;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getLength() {
        return this.streamLength;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPeekPosition() {
        return this.position + ((long) this.peekBufferPosition);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPosition() {
        return this.position;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public int peek(byte[] bArr, int i4, int i5) throws EOFException, InterruptedIOException {
        int iMin;
        ensureSpaceForPeek(i5);
        int i6 = this.peekBufferLength;
        int i7 = this.peekBufferPosition;
        int i8 = i6 - i7;
        if (i8 == 0) {
            iMin = readFromUpstream(this.peekBuffer, i7, i5, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.peekBufferLength += iMin;
        } else {
            iMin = Math.min(i5, i8);
        }
        System.arraycopy(this.peekBuffer, this.peekBufferPosition, bArr, i4, iMin);
        this.peekBufferPosition += iMin;
        return iMin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.extractor.ExtractorInput
    public boolean peekFully(byte[] bArr, int i4, int i5, boolean z3) {
        if (!advancePeekPosition(i5, z3)) {
            return false;
        }
        System.arraycopy(this.peekBuffer, this.peekBufferPosition - i5, bArr, i4, i5);
        return true;
    }

    @Override // androidx.media3.extractor.ExtractorInput, androidx.media3.common.DataReader
    public int read(byte[] bArr, int i4, int i5) throws EOFException, InterruptedIOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i4, i5);
        if (fromPeekBuffer == 0) {
            fromPeekBuffer = readFromUpstream(bArr, i4, i5, 0, true);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.extractor.ExtractorInput
    public boolean readFully(byte[] bArr, int i4, int i5, boolean z3) throws EOFException, InterruptedIOException {
        int fromPeekBuffer = readFromPeekBuffer(bArr, i4, i5);
        while (fromPeekBuffer < i5 && fromPeekBuffer != -1) {
            fromPeekBuffer = readFromUpstream(bArr, i4, i5, fromPeekBuffer, z3);
        }
        commitBytesRead(fromPeekBuffer);
        return fromPeekBuffer != -1;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void resetPeekPosition() {
        this.peekBufferPosition = 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Throwable */
    @Override // androidx.media3.extractor.ExtractorInput
    public <E extends Throwable> void setRetryPosition(long j4, E e4) throws E {
        Assertions.checkArgument(j4 >= 0);
        this.position = j4;
        throw e4;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public int skip(int i4) throws EOFException, InterruptedIOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i4);
        if (iSkipFromPeekBuffer == 0) {
            byte[] bArr = this.scratchSpace;
            iSkipFromPeekBuffer = readFromUpstream(bArr, 0, Math.min(i4, bArr.length), 0, true);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.extractor.ExtractorInput
    public boolean skipFully(int i4, boolean z3) throws EOFException, InterruptedIOException {
        int iSkipFromPeekBuffer = skipFromPeekBuffer(i4);
        while (iSkipFromPeekBuffer < i4 && iSkipFromPeekBuffer != -1) {
            iSkipFromPeekBuffer = readFromUpstream(this.scratchSpace, -iSkipFromPeekBuffer, Math.min(i4, this.scratchSpace.length + iSkipFromPeekBuffer), iSkipFromPeekBuffer, z3);
        }
        commitBytesRead(iSkipFromPeekBuffer);
        return iSkipFromPeekBuffer != -1;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void peekFully(byte[] bArr, int i4, int i5) {
        peekFully(bArr, i4, i5, false);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i4, int i5) throws EOFException, InterruptedIOException {
        readFully(bArr, i4, i5, false);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void skipFully(int i4) throws EOFException, InterruptedIOException {
        skipFully(i4, false);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void advancePeekPosition(int i4) throws EOFException, InterruptedIOException {
        advancePeekPosition(i4, false);
    }
}
