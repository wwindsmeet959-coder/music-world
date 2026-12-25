package u3;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import p013d1.AbstractC0551d;

/* JADX INFO: loaded from: classes.dex */
public final class s implements J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f11512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D f11513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Inflater f11514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f11515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CRC32 f11516h;

    public s(J j4) {
        E2.l.e("source", j4);
        D d4 = new D(j4);
        this.f11513e = d4;
        Inflater inflater = new Inflater(true);
        this.f11514f = inflater;
        this.f11515g = new t(d4, inflater);
        this.f11516h = new CRC32();
    }

    public static void b(int i4, int i5, String str) throws IOException {
        if (i5 == i4) {
            return;
        }
        throw new IOException(str + ": actual 0x" + N2.o.L0(8, AbstractC0551d.q(i5)) + " != expected 0x" + N2.o.L0(8, AbstractC0551d.q(i4)));
    }

    @Override // u3.J
    public final L a() {
        return this.f11513e.f11447d.a();
    }

    public final void c(C0834h c0834h, long j4, long j5) {
        E e4 = c0834h.f11488d;
        E2.l.b(e4);
        while (true) {
            int i4 = e4.f11452c;
            int i5 = e4.f11451b;
            if (j4 < i4 - i5) {
                break;
            }
            j4 -= (long) (i4 - i5);
            e4 = e4.f11455f;
            E2.l.b(e4);
        }
        while (j5 > 0) {
            int i6 = (int) (((long) e4.f11451b) + j4);
            int iMin = (int) Math.min(e4.f11452c - i6, j5);
            this.f11516h.update(e4.f11450a, i6, iMin);
            j5 -= (long) iMin;
            e4 = e4.f11455f;
            E2.l.b(e4);
            j4 = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f11515g.close();
    }

    @Override // u3.J
    public final long m(C0834h c0834h, long j4) throws IOException {
        C0834h c0834h2;
        long j5;
        E2.l.e("sink", c0834h);
        if (j4 < 0) {
            throw new IllegalArgumentException(p046m0.a.e("byteCount < 0: ", j4).toString());
        }
        if (j4 == 0) {
            return 0L;
        }
        byte b4 = this.f11512d;
        CRC32 crc32 = this.f11516h;
        D d4 = this.f11513e;
        if (b4 == 0) {
            d4.C(10L);
            C0834h c0834h3 = d4.f11448e;
            byte bI = c0834h3.i(3L);
            boolean z3 = ((bI >> 1) & 1) == 1;
            if (z3) {
                c(c0834h3, 0L, 10L);
            }
            b(8075, d4.u(), "ID1ID2");
            d4.G(8L);
            if (((bI >> 2) & 1) == 1) {
                d4.C(2L);
                if (z3) {
                    c(c0834h3, 0L, 2L);
                }
                long jI = c0834h3.I() & 65535;
                d4.C(jI);
                if (z3) {
                    c(c0834h3, 0L, jI);
                    j5 = jI;
                } else {
                    j5 = jI;
                }
                d4.G(j5);
            }
            if (((bI >> 3) & 1) == 1) {
                c0834h2 = c0834h3;
                long jC = d4.c((byte) 0, 0L, Long.MAX_VALUE);
                if (jC == -1) {
                    throw new EOFException();
                }
                if (z3) {
                    c(c0834h2, 0L, jC + 1);
                }
                r4.G(jC + 1);
            } else {
                c0834h2 = c0834h3;
            }
            if (((bI >> 4) & 1) == 1) {
                long jC2 = d4.c((byte) 0, 0L, Long.MAX_VALUE);
                if (jC2 == -1) {
                    throw new EOFException();
                }
                if (z3) {
                    c(c0834h2, 0L, jC2 + 1);
                }
                d4.G(jC2 + 1);
            }
            if (z3) {
                b(d4.z(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            this.f11512d = (byte) 1;
        } else {
            d4 = d4;
        }
        if (this.f11512d == 1) {
            long j6 = c0834h.f11489e;
            long jM = this.f11515g.m(c0834h, j4);
            if (jM != -1) {
                c(c0834h, j6, jM);
                return jM;
            }
            this.f11512d = (byte) 2;
        }
        if (this.f11512d != 2) {
            return -1L;
        }
        b(d4.k(), (int) crc32.getValue(), "CRC");
        b(d4.k(), (int) this.f11514f.getBytesWritten(), "ISIZE");
        this.f11512d = (byte) 3;
        if (d4.b()) {
            return -1L;
        }
        throw new IOException("gzip finished without exhausting source");
    }
}
