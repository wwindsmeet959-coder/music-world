package n3;

import E2.l;
import java.io.IOException;
import u3.C0834h;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9154g;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f9140e) {
            return;
        }
        if (!this.f9154g) {
            b();
        }
        this.f9140e = true;
    }

    @Override // n3.b, u3.J
    public final long m(C0834h c0834h, long j4) throws IOException {
        l.e("sink", c0834h);
        if (j4 < 0) {
            throw new IllegalArgumentException(p046m0.a.e("byteCount < 0: ", j4).toString());
        }
        if (this.f9140e) {
            throw new IllegalStateException("closed");
        }
        if (this.f9154g) {
            return -1L;
        }
        long jM = super.m(c0834h, j4);
        if (jM != -1) {
            return jM;
        }
        this.f9154g = true;
        b();
        return -1L;
    }
}
