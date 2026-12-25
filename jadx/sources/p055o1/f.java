package p055o1;

import androidx.media3.common.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class f extends b {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(byte[] bArr) {
        super(bArr);
        this.f9529d.mark(Log.LOG_LEVEL_OFF);
    }

    public final void c(long j4) throws IOException {
        int i4 = this.f9530e;
        if (i4 > j4) {
            this.f9530e = 0;
            this.f9529d.reset();
        } else {
            j4 -= (long) i4;
        }
        b((int) j4);
    }

    public f(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f9529d.mark(Log.LOG_LEVEL_OFF);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
