package o3;

import androidx.media3.common.util.Log;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import u3.C0834h;
import u3.C0837k;
import u3.D;
import u3.J;
import u3.L;

/* JADX INFO: loaded from: classes.dex */
public final class r implements J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D f9678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9683i;

    public r(D d4) {
        E2.l.e("source", d4);
        this.f9678d = d4;
    }

    @Override // u3.J
    public final L a() {
        return this.f9678d.f11447d.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // u3.J
    public final long m(C0834h c0834h, long j4) throws IOException {
        int i4;
        int iJ;
        E2.l.e("sink", c0834h);
        do {
            int i5 = this.f9682h;
            D d4 = this.f9678d;
            if (i5 != 0) {
                long jM = d4.m(c0834h, Math.min(j4, i5));
                if (jM == -1) {
                    return -1L;
                }
                this.f9682h -= (int) jM;
                return jM;
            }
            d4.G(this.f9683i);
            this.f9683i = 0;
            if ((this.f9680f & 4) != 0) {
                return -1L;
            }
            i4 = this.f9681g;
            int iT = i3.b.t(d4);
            this.f9682h = iT;
            this.f9679e = iT;
            int iF = d4.f() & 255;
            this.f9680f = d4.f() & 255;
            Logger logger = s.f9684g;
            if (logger.isLoggable(Level.FINE)) {
                C0837k c0837k = f.f9616a;
                logger.fine(f.a(true, this.f9681g, this.f9679e, iF, this.f9680f));
            }
            iJ = d4.j() & Log.LOG_LEVEL_OFF;
            this.f9681g = iJ;
            if (iF != 9) {
                throw new IOException(iF + " != TYPE_CONTINUATION");
            }
        } while (iJ == i4);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }
}
