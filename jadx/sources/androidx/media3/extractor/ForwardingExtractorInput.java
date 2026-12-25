package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class ForwardingExtractorInput implements ExtractorInput {
    private final ExtractorInput input;

    public ForwardingExtractorInput(ExtractorInput extractorInput) {
        this.input = extractorInput;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.extractor.ExtractorInput
    public boolean advancePeekPosition(int i4, boolean z3) {
        return this.input.advancePeekPosition(i4, z3);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getLength() {
        return this.input.getLength();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPeekPosition() {
        return this.input.getPeekPosition();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPosition() {
        return this.input.getPosition();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public int peek(byte[] bArr, int i4, int i5) {
        return this.input.peek(bArr, i4, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.extractor.ExtractorInput
    public boolean peekFully(byte[] bArr, int i4, int i5, boolean z3) {
        return this.input.peekFully(bArr, i4, i5, z3);
    }

    @Override // androidx.media3.extractor.ExtractorInput, androidx.media3.common.DataReader
    public int read(byte[] bArr, int i4, int i5) {
        return this.input.read(bArr, i4, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.extractor.ExtractorInput
    public boolean readFully(byte[] bArr, int i4, int i5, boolean z3) {
        return this.input.readFully(bArr, i4, i5, z3);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void resetPeekPosition() {
        this.input.resetPeekPosition();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public <E extends Throwable> void setRetryPosition(long j4, E e4) {
        this.input.setRetryPosition(j4, e4);
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public int skip(int i4) {
        return this.input.skip(i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.media3.extractor.ExtractorInput
    public boolean skipFully(int i4, boolean z3) {
        return this.input.skipFully(i4, z3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.extractor.ExtractorInput
    public void advancePeekPosition(int i4) {
        this.input.advancePeekPosition(i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.extractor.ExtractorInput
    public void peekFully(byte[] bArr, int i4, int i5) {
        this.input.peekFully(bArr, i4, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i4, int i5) {
        this.input.readFully(bArr, i4, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.media3.extractor.ExtractorInput
    public void skipFully(int i4) {
        this.input.skipFully(i4);
    }
}
