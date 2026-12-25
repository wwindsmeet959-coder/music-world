package u3;

import androidx.media3.common.util.Log;
import androidx.media3.session.legacy.PlaybackStateCompat;
import java.io.IOException;
import java.io.InputStream;
import p013d1.AbstractC0551d;

/* JADX INFO: renamed from: u3.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0833g extends InputStream {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0836j f11487e;

    public /* synthetic */ C0833g(InterfaceC0836j interfaceC0836j, int i4) {
        this.f11486d = i4;
        this.f11487e = interfaceC0836j;
    }

    private final void b() {
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        switch (this.f11486d) {
            case 0:
                return (int) Math.min(((C0834h) this.f11487e).f11489e, Log.LOG_LEVEL_OFF);
            default:
                D d4 = (D) this.f11487e;
                if (d4.f11449f) {
                    throw new IOException("closed");
                }
                return (int) Math.min(d4.f11448e.f11489e, Log.LOG_LEVEL_OFF);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.f11486d) {
            case 0:
                break;
            default:
                ((D) this.f11487e).close();
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.InputStream
    public final int read() throws IOException {
        switch (this.f11486d) {
            case 0:
                C0834h c0834h = (C0834h) this.f11487e;
                if (c0834h.f11489e > 0) {
                    return c0834h.u() & 255;
                }
                return -1;
            default:
                D d4 = (D) this.f11487e;
                if (d4.f11449f) {
                    throw new IOException("closed");
                }
                C0834h c0834h2 = d4.f11448e;
                if (c0834h2.f11489e == 0 && d4.f11447d.m(c0834h2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1;
                }
                return c0834h2.u() & 255;
        }
    }

    public final String toString() {
        switch (this.f11486d) {
            case 0:
                return ((C0834h) this.f11487e) + ".inputStream()";
            default:
                return ((D) this.f11487e) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i5) throws IOException {
        switch (this.f11486d) {
            case 0:
                E2.l.e("sink", bArr);
                return ((C0834h) this.f11487e).n(bArr, i4, i5);
            default:
                E2.l.e("data", bArr);
                D d4 = (D) this.f11487e;
                if (!d4.f11449f) {
                    AbstractC0551d.f(bArr.length, i4, i5);
                    C0834h c0834h = d4.f11448e;
                    if (c0834h.f11489e == 0 && d4.f11447d.m(c0834h, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return -1;
                    }
                    return c0834h.n(bArr, i4, i5);
                }
                throw new IOException("closed");
        }
    }
}
