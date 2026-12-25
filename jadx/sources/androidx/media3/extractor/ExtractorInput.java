package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface ExtractorInput extends DataReader {
    void advancePeekPosition(int i4);

    boolean advancePeekPosition(int i4, boolean z3);

    long getLength();

    long getPeekPosition();

    long getPosition();

    int peek(byte[] bArr, int i4, int i5);

    void peekFully(byte[] bArr, int i4, int i5);

    boolean peekFully(byte[] bArr, int i4, int i5, boolean z3);

    @Override // androidx.media3.common.DataReader
    int read(byte[] bArr, int i4, int i5);

    void readFully(byte[] bArr, int i4, int i5);

    boolean readFully(byte[] bArr, int i4, int i5, boolean z3);

    void resetPeekPosition();

    <E extends Throwable> void setRetryPosition(long j4, E e4);

    int skip(int i4);

    void skipFully(int i4);

    boolean skipFully(int i4, boolean z3);
}
