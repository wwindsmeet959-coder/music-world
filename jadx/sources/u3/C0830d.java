package u3;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: u3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0830d implements J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11475d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f11476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f11477f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0830d(InputStream inputStream, L l4) {
        E2.l.e("input", inputStream);
        this.f11476e = inputStream;
        this.f11477f = l4;
    }

    @Override // u3.J
    public final L a() {
        switch (this.f11475d) {
            case 0:
                return (I) this.f11476e;
            default:
                return (L) this.f11477f;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f11475d) {
            case 0:
                C0830d c0830d = (C0830d) this.f11477f;
                I i4 = (I) this.f11476e;
                i4.h();
                try {
                    try {
                        c0830d.close();
                        if (i4.i()) {
                            throw i4.k(null);
                        }
                        return;
                    } catch (IOException e4) {
                        if (!i4.i()) {
                            throw e4;
                        }
                        throw i4.k(e4);
                    }
                } catch (Throwable th) {
                    i4.i();
                    throw th;
                }
            default:
                ((InputStream) this.f11476e).close();
                return;
        }
    }

    @Override // u3.J
    public final long m(C0834h c0834h, long j4) throws IOException {
        switch (this.f11475d) {
            case 0:
                E2.l.e("sink", c0834h);
                C0830d c0830d = (C0830d) this.f11477f;
                I i4 = (I) this.f11476e;
                i4.h();
                try {
                    try {
                        long jM = c0830d.m(c0834h, j4);
                        if (i4.i()) {
                            throw i4.k(null);
                        }
                        return jM;
                    } catch (IOException e4) {
                        if (i4.i()) {
                            throw i4.k(e4);
                        }
                        throw e4;
                    }
                } catch (Throwable th) {
                    i4.i();
                    throw th;
                }
            default:
                E2.l.e("sink", c0834h);
                if (j4 == 0) {
                    return 0L;
                }
                if (j4 < 0) {
                    throw new IllegalArgumentException(p046m0.a.e("byteCount < 0: ", j4).toString());
                }
                try {
                    ((L) this.f11477f).f();
                    E eU = c0834h.U(1);
                    int i5 = ((InputStream) this.f11476e).read(eU.f11450a, eU.f11452c, (int) Math.min(j4, 8192 - eU.f11452c));
                    if (i5 == -1) {
                        if (eU.f11451b == eU.f11452c) {
                            c0834h.f11488d = eU.a();
                            F.a(eU);
                        }
                        return -1L;
                    }
                    eU.f11452c += i5;
                    long j5 = i5;
                    c0834h.f11489e += j5;
                    return j5;
                } catch (AssertionError e5) {
                    if (p013d1.r.j(e5)) {
                        throw new IOException(e5);
                    }
                    throw e5;
                }
        }
    }

    public final String toString() {
        switch (this.f11475d) {
            case 0:
                return "AsyncTimeout.source(" + ((C0830d) this.f11477f) + ')';
            default:
                return "source(" + ((InputStream) this.f11476e) + ')';
        }
    }

    public C0830d(I i4, C0830d c0830d) {
        this.f11476e = i4;
        this.f11477f = c0830d;
    }
}
