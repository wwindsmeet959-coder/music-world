package H1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class i extends InputStream {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InputStream f1474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1475e = 1073741824;

    public i(InputStream inputStream) {
        this.f1474d = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f1475e;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f1474d.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i4 = this.f1474d.read();
        if (i4 == -1) {
            this.f1475e = 0;
        }
        return i4;
    }

    @Override // java.io.InputStream
    public final long skip(long j4) {
        return this.f1474d.skip(j4);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i4 = this.f1474d.read(bArr);
        if (i4 == -1) {
            this.f1475e = 0;
        }
        return i4;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i5) throws IOException {
        int i6 = this.f1474d.read(bArr, i4, i5);
        if (i6 == -1) {
            this.f1475e = 0;
        }
        return i6;
    }
}
