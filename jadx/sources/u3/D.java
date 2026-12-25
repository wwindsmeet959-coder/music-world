package u3;

import androidx.media3.session.legacy.PlaybackStateCompat;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class D implements InterfaceC0836j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J f11447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0834h f11448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11449f;

    public D(J j4) {
        E2.l.e("source", j4);
        this.f11447d = j4;
        this.f11448e = new C0834h();
    }

    public final String A(long j4) {
        C(j4);
        C0834h c0834h = this.f11448e;
        c0834h.getClass();
        return c0834h.R(j4, N2.a.f2613a);
    }

    public final String B(long j4) throws EOFException {
        if (j4 < 0) {
            throw new IllegalArgumentException(p046m0.a.e("limit < 0: ", j4).toString());
        }
        long j5 = j4 == Long.MAX_VALUE ? Long.MAX_VALUE : j4 + 1;
        long jC = c((byte) 10, 0L, j5);
        C0834h c0834h = this.f11448e;
        if (jC != -1) {
            return v3.a.a(c0834h, jC);
        }
        if (j5 < Long.MAX_VALUE && l(j5) && c0834h.i(j5 - 1) == 13 && l(1 + j5) && c0834h.i(j5) == 10) {
            return v3.a.a(c0834h, j5);
        }
        C0834h c0834h2 = new C0834h();
        c0834h.c(c0834h2, 0L, Math.min(32, c0834h.f11489e));
        throw new EOFException("\\n not found: limit=" + Math.min(c0834h.f11489e, j4) + " content=" + c0834h2.A(c0834h2.f11489e).d() + (char) 8230);
    }

    public final void C(long j4) {
        if (!l(j4)) {
            throw new EOFException();
        }
    }

    public final void G(long j4) {
        if (this.f11449f) {
            throw new IllegalStateException("closed");
        }
        while (j4 > 0) {
            C0834h c0834h = this.f11448e;
            if (c0834h.f11489e == 0 && this.f11447d.m(c0834h, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j4, c0834h.f11489e);
            c0834h.S(jMin);
            j4 -= jMin;
        }
    }

    @Override // u3.InterfaceC0836j
    public final int L(y yVar) throws EOFException {
        C0834h c0834h;
        E2.l.e("options", yVar);
        if (this.f11449f) {
            throw new IllegalStateException("closed");
        }
        do {
            c0834h = this.f11448e;
            int iB = v3.a.b(c0834h, yVar, true);
            if (iB != -2) {
                if (iB == -1) {
                    break;
                }
                c0834h.S(yVar.f11527d[iB].c());
                return iB;
            }
        } while (this.f11447d.m(c0834h, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return -1;
    }

    @Override // u3.InterfaceC0836j
    public final String P(Charset charset) {
        C0834h c0834h = this.f11448e;
        c0834h.X(this.f11447d);
        return c0834h.R(c0834h.f11489e, charset);
    }

    @Override // u3.InterfaceC0836j
    public final InputStream Q() {
        return new C0833g(this, 1);
    }

    @Override // u3.J
    public final L a() {
        return this.f11447d.a();
    }

    public final boolean b() {
        if (this.f11449f) {
            throw new IllegalStateException("closed");
        }
        C0834h c0834h = this.f11448e;
        return c0834h.f() && this.f11447d.m(c0834h, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    public final long c(byte b4, long j4, long j5) {
        long j6;
        E e4;
        D d4 = this;
        long j7 = j5;
        if (d4.f11449f) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        if (0 > j7) {
            throw new IllegalArgumentException(p046m0.a.e("fromIndex=0 toIndex=", j7).toString());
        }
        while (jMax < j7) {
            C0834h c0834h = d4.f11448e;
            c0834h.getClass();
            long j8 = 0;
            if (0 > jMax || jMax > j7) {
                throw new IllegalArgumentException(("size=" + c0834h.f11489e + " fromIndex=" + jMax + " toIndex=" + j7).toString());
            }
            long j9 = c0834h.f11489e;
            long j10 = j7 > j9 ? j9 : j7;
            long j11 = -1;
            if (jMax != j10 && (e4 = c0834h.f11488d) != null) {
                if (j9 - jMax < jMax) {
                    while (j9 > jMax) {
                        e4 = e4.f11456g;
                        E2.l.b(e4);
                        j9 -= (long) (e4.f11452c - e4.f11451b);
                    }
                    long j12 = jMax;
                    while (j9 < j10) {
                        int iMin = (int) Math.min(e4.f11452c, (((long) e4.f11451b) + j10) - j9);
                        for (int i4 = (int) ((((long) e4.f11451b) + j12) - j9); i4 < iMin; i4++) {
                            if (e4.f11450a[i4] == b4) {
                                j11 = ((long) (i4 - e4.f11451b)) + j9;
                                break;
                            }
                        }
                        j12 = j9 + ((long) (e4.f11452c - e4.f11451b));
                        e4 = e4.f11455f;
                        E2.l.b(e4);
                        j9 = j12;
                    }
                } else {
                    while (true) {
                        long j13 = ((long) (e4.f11452c - e4.f11451b)) + j8;
                        if (j13 > jMax) {
                            break;
                        }
                        e4 = e4.f11455f;
                        E2.l.b(e4);
                        j8 = j13;
                    }
                    long j14 = jMax;
                    while (j8 < j10) {
                        int iMin2 = (int) Math.min(e4.f11452c, (((long) e4.f11451b) + j10) - j8);
                        for (int i5 = (int) ((((long) e4.f11451b) + j14) - j8); i5 < iMin2; i5++) {
                            if (e4.f11450a[i5] == b4) {
                                j11 = ((long) (i5 - e4.f11451b)) + j8;
                                break;
                            }
                        }
                        j14 = ((long) (e4.f11452c - e4.f11451b)) + j8;
                        e4 = e4.f11455f;
                        E2.l.b(e4);
                        j8 = j14;
                    }
                }
            }
            j6 = -1;
            if (j11 != -1) {
                return j11;
            }
            long j15 = c0834h.f11489e;
            if (j15 < j5) {
                d4 = this;
                if (d4.f11447d.m(c0834h, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                    jMax = Math.max(jMax, j15);
                    j7 = j5;
                }
            }
            return j6;
        }
        j6 = -1;
        return j6;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f11449f) {
            return;
        }
        this.f11449f = true;
        this.f11447d.close();
        C0834h c0834h = this.f11448e;
        c0834h.S(c0834h.f11489e);
    }

    public final byte f() {
        C(1L);
        return this.f11448e.u();
    }

    public final C0837k i(long j4) {
        C(j4);
        return this.f11448e.A(j4);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f11449f;
    }

    public final int j() {
        C(4L);
        return this.f11448e.C();
    }

    public final int k() {
        C(4L);
        int iC = this.f11448e.C();
        return ((iC & 255) << 24) | (((-16777216) & iC) >>> 24) | ((16711680 & iC) >>> 8) | ((65280 & iC) << 8);
    }

    @Override // u3.InterfaceC0836j
    public final boolean l(long j4) {
        C0834h c0834h;
        if (j4 < 0) {
            throw new IllegalArgumentException(p046m0.a.e("byteCount < 0: ", j4).toString());
        }
        if (this.f11449f) {
            throw new IllegalStateException("closed");
        }
        do {
            c0834h = this.f11448e;
            if (c0834h.f11489e >= j4) {
                return true;
            }
        } while (this.f11447d.m(c0834h, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return false;
    }

    @Override // u3.J
    public final long m(C0834h c0834h, long j4) {
        E2.l.e("sink", c0834h);
        if (j4 < 0) {
            throw new IllegalArgumentException(p046m0.a.e("byteCount < 0: ", j4).toString());
        }
        if (this.f11449f) {
            throw new IllegalStateException("closed");
        }
        C0834h c0834h2 = this.f11448e;
        if (c0834h2.f11489e == 0 && this.f11447d.m(c0834h2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return c0834h2.m(c0834h, Math.min(j4, c0834h2.f11489e));
    }

    public final long n() throws EOFException {
        long jC;
        C(8L);
        C0834h c0834h = this.f11448e;
        if (c0834h.f11489e < 8) {
            throw new EOFException();
        }
        E e4 = c0834h.f11488d;
        E2.l.b(e4);
        int i4 = e4.f11451b;
        int i5 = e4.f11452c;
        if (i5 - i4 < 8) {
            jC = ((((long) c0834h.C()) & 4294967295L) << 32) | (4294967295L & ((long) c0834h.C()));
        } else {
            byte[] bArr = e4.f11450a;
            int i6 = i4 + 7;
            long j4 = ((((long) bArr[i4]) & 255) << 56) | ((((long) bArr[i4 + 1]) & 255) << 48) | ((((long) bArr[i4 + 2]) & 255) << 40) | ((((long) bArr[i4 + 3]) & 255) << 32) | ((((long) bArr[i4 + 4]) & 255) << 24) | ((((long) bArr[i4 + 5]) & 255) << 16) | ((((long) bArr[i4 + 6]) & 255) << 8);
            int i7 = i4 + 8;
            long j5 = j4 | (((long) bArr[i6]) & 255);
            c0834h.f11489e -= 8;
            if (i7 == i5) {
                c0834h.f11488d = e4.a();
                F.a(e4);
            } else {
                e4.f11451b = i7;
            }
            jC = j5;
        }
        return ((jC & 255) << 56) | (((-72057594037927936L) & jC) >>> 56) | ((71776119061217280L & jC) >>> 40) | ((280375465082880L & jC) >>> 24) | ((1095216660480L & jC) >>> 8) | ((4278190080L & jC) << 8) | ((16711680 & jC) << 24) | ((65280 & jC) << 40);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        E2.l.e("sink", byteBuffer);
        C0834h c0834h = this.f11448e;
        if (c0834h.f11489e == 0 && this.f11447d.m(c0834h, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return c0834h.read(byteBuffer);
    }

    public final String toString() {
        return "buffer(" + this.f11447d + ')';
    }

    public final short u() {
        C(2L);
        return this.f11448e.G();
    }

    @Override // u3.InterfaceC0836j
    public final C0834h v() {
        return this.f11448e;
    }

    @Override // u3.InterfaceC0836j
    public final long x(C c4) {
        C0834h c0834h;
        long j4 = 0;
        while (true) {
            c0834h = this.f11448e;
            if (this.f11447d.m(c0834h, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            long jB = c0834h.b();
            if (jB > 0) {
                j4 += jB;
                c4.O(c0834h, jB);
            }
        }
        long j5 = c0834h.f11489e;
        if (j5 <= 0) {
            return j4;
        }
        long j6 = j4 + j5;
        c4.O(c0834h, j5);
        return j6;
    }

    public final short z() {
        C(2L);
        return this.f11448e.I();
    }
}
