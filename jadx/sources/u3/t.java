package u3;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class t implements J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D f11517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Inflater f11518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11520g;

    public t(D d4, Inflater inflater) {
        this.f11517d = d4;
        this.f11518e = inflater;
    }

    @Override // u3.J
    public final L a() {
        return this.f11517d.f11447d.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f11520g) {
            return;
        }
        this.f11518e.end();
        this.f11520g = true;
        this.f11517d.close();
    }

    @Override // u3.J
    public final long m(C0834h c0834h, long j4) throws IOException {
        long j5;
        E2.l.e("sink", c0834h);
        while (j4 >= 0) {
            if (this.f11520g) {
                throw new IllegalStateException("closed");
            }
            D d4 = this.f11517d;
            Inflater inflater = this.f11518e;
            if (j4 == 0) {
                j5 = 0;
            } else {
                try {
                    E eU = c0834h.U(1);
                    int iMin = (int) Math.min(j4, 8192 - eU.f11452c);
                    if (inflater.needsInput() && !d4.b()) {
                        E e4 = d4.f11448e.f11488d;
                        E2.l.b(e4);
                        int i4 = e4.f11452c;
                        int i5 = e4.f11451b;
                        int i6 = i4 - i5;
                        this.f11519f = i6;
                        inflater.setInput(e4.f11450a, i5, i6);
                    }
                    int iInflate = inflater.inflate(eU.f11450a, eU.f11452c, iMin);
                    int i7 = this.f11519f;
                    if (i7 != 0) {
                        int remaining = i7 - inflater.getRemaining();
                        this.f11519f -= remaining;
                        d4.G(remaining);
                    }
                    if (iInflate > 0) {
                        eU.f11452c += iInflate;
                        j5 = iInflate;
                        c0834h.f11489e += j5;
                    } else {
                        if (eU.f11451b == eU.f11452c) {
                            c0834h.f11488d = eU.a();
                            F.a(eU);
                        }
                        j5 = 0;
                    }
                } catch (DataFormatException e5) {
                    throw new IOException(e5);
                }
            }
            if (j5 > 0) {
                return j5;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
            if (d4.b()) {
                throw new EOFException("source exhausted prematurely");
            }
        }
        throw new IllegalArgumentException(p046m0.a.e("byteCount < 0: ", j4).toString());
    }
}
