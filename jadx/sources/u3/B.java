package u3;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class B extends OutputStream {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C f11443d;

    public B(C c4) {
        this.f11443d = c4;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.f11443d.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        C c4 = this.f11443d;
        if (c4.f11446f) {
            return;
        }
        c4.flush();
    }

    public final String toString() {
        return this.f11443d + ".outputStream()";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.OutputStream
    public final void write(int i4) throws IOException {
        C c4 = this.f11443d;
        if (c4.f11446f) {
            throw new IOException("closed");
        }
        c4.f11445e.Y((byte) i4);
        c4.b();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i4, int i5) throws IOException {
        E2.l.e("data", bArr);
        C c4 = this.f11443d;
        if (!c4.f11446f) {
            c4.f11445e.W(bArr, i4, i5);
            c4.b();
            return;
        }
        throw new IOException("closed");
    }
}
