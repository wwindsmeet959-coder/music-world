package u3;

import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.session.legacy.PlaybackStateCompat;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import p013d1.AbstractC0551d;

/* JADX INFO: renamed from: u3.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0834h implements InterfaceC0836j, InterfaceC0835i, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E f11488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11489e;

    public final C0837k A(long j4) throws EOFException {
        if (j4 < 0 || j4 > 2147483647L) {
            throw new IllegalArgumentException(p046m0.a.e("byteCount: ", j4).toString());
        }
        if (this.f11489e < j4) {
            throw new EOFException();
        }
        if (j4 < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new C0837k(z(j4));
        }
        C0837k c0837kT = T((int) j4);
        S(j4);
        return c0837kT;
    }

    public final long B() throws EOFException {
        int i4;
        if (this.f11489e == 0) {
            throw new EOFException();
        }
        int i5 = 0;
        boolean z3 = false;
        long j4 = 0;
        do {
            E e4 = this.f11488d;
            E2.l.b(e4);
            int i6 = e4.f11451b;
            int i7 = e4.f11452c;
            while (i6 < i7) {
                byte b4 = e4.f11450a[i6];
                if (b4 >= 48 && b4 <= 57) {
                    i4 = b4 - 48;
                } else if (b4 >= 97 && b4 <= 102) {
                    i4 = b4 - 87;
                } else {
                    if (b4 < 65 || b4 > 70) {
                        if (i5 != 0) {
                            z3 = true;
                            break;
                        }
                        char[] cArr = v3.b.f12128a;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b4 >> 4) & 15], cArr[b4 & 15]})));
                    }
                    i4 = b4 - 55;
                }
                if ((j4 & (-1152921504606846976L)) != 0) {
                    C0834h c0834h = new C0834h();
                    c0834h.Z(j4);
                    c0834h.Y(b4);
                    throw new NumberFormatException("Number too large: ".concat(c0834h.R(c0834h.f11489e, N2.a.f2613a)));
                }
                j4 = (j4 << 4) | ((long) i4);
                i6++;
                i5++;
            }
            if (i6 == i7) {
                this.f11488d = e4.a();
                F.a(e4);
            } else {
                e4.f11451b = i6;
            }
            if (z3) {
                break;
            }
        } while (this.f11488d != null);
        this.f11489e -= (long) i5;
        return j4;
    }

    public final int C() throws EOFException {
        if (this.f11489e < 4) {
            throw new EOFException();
        }
        E e4 = this.f11488d;
        E2.l.b(e4);
        int i4 = e4.f11451b;
        int i5 = e4.f11452c;
        if (i5 - i4 < 4) {
            return ((u() & 255) << 24) | ((u() & 255) << 16) | ((u() & 255) << 8) | (u() & 255);
        }
        byte[] bArr = e4.f11450a;
        int i6 = i4 + 3;
        int i7 = ((bArr[i4 + 1] & 255) << 16) | ((bArr[i4] & 255) << 24) | ((bArr[i4 + 2] & 255) << 8);
        int i8 = i4 + 4;
        int i9 = i7 | (bArr[i6] & 255);
        this.f11489e -= 4;
        if (i8 == i5) {
            this.f11488d = e4.a();
            F.a(e4);
        } else {
            e4.f11451b = i8;
        }
        return i9;
    }

    public final short G() throws EOFException {
        if (this.f11489e < 2) {
            throw new EOFException();
        }
        E e4 = this.f11488d;
        E2.l.b(e4);
        int i4 = e4.f11451b;
        int i5 = e4.f11452c;
        if (i5 - i4 < 2) {
            return (short) (((u() & 255) << 8) | (u() & 255));
        }
        int i6 = i4 + 1;
        byte[] bArr = e4.f11450a;
        int i7 = (bArr[i4] & 255) << 8;
        int i8 = i4 + 2;
        int i9 = (bArr[i6] & 255) | i7;
        this.f11489e -= 2;
        if (i8 == i5) {
            this.f11488d = e4.a();
            F.a(e4);
        } else {
            e4.f11451b = i8;
        }
        return (short) i9;
    }

    public final short I() throws EOFException {
        short sG = G();
        return (short) (((sG & 255) << 8) | ((65280 & sG) >>> 8));
    }

    @Override // u3.InterfaceC0835i
    public final /* bridge */ /* synthetic */ InterfaceC0835i K(String str) {
        c0(str);
        return this;
    }

    @Override // u3.InterfaceC0836j
    public final int L(y yVar) throws EOFException {
        E2.l.e("options", yVar);
        int iB = v3.a.b(this, yVar, false);
        if (iB == -1) {
            return -1;
        }
        S(yVar.f11527d[iB].c());
        return iB;
    }

    @Override // u3.H
    public final void O(C0834h c0834h, long j4) {
        E eB;
        E2.l.e("source", c0834h);
        if (c0834h == this) {
            throw new IllegalArgumentException("source == this");
        }
        AbstractC0551d.f(c0834h.f11489e, 0L, j4);
        while (j4 > 0) {
            E e4 = c0834h.f11488d;
            E2.l.b(e4);
            int i4 = e4.f11452c;
            E e5 = c0834h.f11488d;
            E2.l.b(e5);
            long j5 = i4 - e5.f11451b;
            int i5 = 0;
            if (j4 < j5) {
                E e6 = this.f11488d;
                E e7 = e6 != null ? e6.f11456g : null;
                if (e7 != null && e7.f11454e) {
                    if ((((long) e7.f11452c) + j4) - ((long) (e7.f11453d ? 0 : e7.f11451b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        E e8 = c0834h.f11488d;
                        E2.l.b(e8);
                        e8.d(e7, (int) j4);
                        c0834h.f11489e -= j4;
                        this.f11489e += j4;
                        return;
                    }
                }
                E e9 = c0834h.f11488d;
                E2.l.b(e9);
                int i6 = (int) j4;
                if (i6 <= 0 || i6 > e9.f11452c - e9.f11451b) {
                    throw new IllegalArgumentException("byteCount out of range");
                }
                if (i6 >= 1024) {
                    eB = e9.c();
                } else {
                    eB = F.b();
                    int i7 = e9.f11451b;
                    p067r2.k.z(e9.f11450a, 0, i7, eB.f11450a, i7 + i6);
                }
                eB.f11452c = eB.f11451b + i6;
                e9.f11451b += i6;
                E e10 = e9.f11456g;
                E2.l.b(e10);
                e10.b(eB);
                c0834h.f11488d = eB;
            }
            E e11 = c0834h.f11488d;
            E2.l.b(e11);
            long j6 = e11.f11452c - e11.f11451b;
            c0834h.f11488d = e11.a();
            E e12 = this.f11488d;
            if (e12 == null) {
                this.f11488d = e11;
                e11.f11456g = e11;
                e11.f11455f = e11;
            } else {
                E e13 = e12.f11456g;
                E2.l.b(e13);
                e13.b(e11);
                E e14 = e11.f11456g;
                if (e14 == e11) {
                    throw new IllegalStateException("cannot compact");
                }
                E2.l.b(e14);
                if (e14.f11454e) {
                    int i8 = e11.f11452c - e11.f11451b;
                    E e15 = e11.f11456g;
                    E2.l.b(e15);
                    int i9 = 8192 - e15.f11452c;
                    E e16 = e11.f11456g;
                    E2.l.b(e16);
                    if (!e16.f11453d) {
                        E e17 = e11.f11456g;
                        E2.l.b(e17);
                        i5 = e17.f11451b;
                    }
                    if (i8 <= i9 + i5) {
                        E e18 = e11.f11456g;
                        E2.l.b(e18);
                        e11.d(e18, i8);
                        e11.a();
                        F.a(e11);
                    }
                }
            }
            c0834h.f11489e -= j6;
            this.f11489e += j6;
            j4 -= j6;
        }
    }

    @Override // u3.InterfaceC0836j
    public final String P(Charset charset) {
        return R(this.f11489e, charset);
    }

    @Override // u3.InterfaceC0836j
    public final InputStream Q() {
        return new C0833g(this, 0);
    }

    public final String R(long j4, Charset charset) throws EOFException {
        E2.l.e("charset", charset);
        if (j4 < 0 || j4 > 2147483647L) {
            throw new IllegalArgumentException(p046m0.a.e("byteCount: ", j4).toString());
        }
        if (this.f11489e < j4) {
            throw new EOFException();
        }
        if (j4 == 0) {
            return "";
        }
        E e4 = this.f11488d;
        E2.l.b(e4);
        int i4 = e4.f11451b;
        if (((long) i4) + j4 > e4.f11452c) {
            return new String(z(j4), charset);
        }
        int i5 = (int) j4;
        String str = new String(e4.f11450a, i4, i5, charset);
        int i6 = e4.f11451b + i5;
        e4.f11451b = i6;
        this.f11489e -= j4;
        if (i6 == e4.f11452c) {
            this.f11488d = e4.a();
            F.a(e4);
        }
        return str;
    }

    public final void S(long j4) throws EOFException {
        while (j4 > 0) {
            E e4 = this.f11488d;
            if (e4 == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j4, e4.f11452c - e4.f11451b);
            long j5 = iMin;
            this.f11489e -= j5;
            j4 -= j5;
            int i4 = e4.f11451b + iMin;
            e4.f11451b = i4;
            if (i4 == e4.f11452c) {
                this.f11488d = e4.a();
                F.a(e4);
            }
        }
    }

    public final C0837k T(int i4) {
        if (i4 == 0) {
            return C0837k.f11490g;
        }
        AbstractC0551d.f(this.f11489e, 0L, i4);
        E e4 = this.f11488d;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i6 < i4) {
            E2.l.b(e4);
            int i8 = e4.f11452c;
            int i9 = e4.f11451b;
            if (i8 == i9) {
                throw new AssertionError("s.limit == s.pos");
            }
            i6 += i8 - i9;
            i7++;
            e4 = e4.f11455f;
        }
        byte[][] bArr = new byte[i7][];
        int[] iArr = new int[i7 * 2];
        E e5 = this.f11488d;
        int i10 = 0;
        while (i5 < i4) {
            E2.l.b(e5);
            bArr[i10] = e5.f11450a;
            i5 += e5.f11452c - e5.f11451b;
            iArr[i10] = Math.min(i5, i4);
            iArr[i10 + i7] = e5.f11451b;
            e5.f11453d = true;
            i10++;
            e5 = e5.f11455f;
        }
        return new G(bArr, iArr);
    }

    public final E U(int i4) {
        if (i4 < 1 || i4 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        E e4 = this.f11488d;
        if (e4 == null) {
            E eB = F.b();
            this.f11488d = eB;
            eB.f11456g = eB;
            eB.f11455f = eB;
            return eB;
        }
        E e5 = e4.f11456g;
        E2.l.b(e5);
        if (e5.f11452c + i4 <= 8192 && e5.f11454e) {
            return e5;
        }
        E eB2 = F.b();
        e5.b(eB2);
        return eB2;
    }

    public final void V(C0837k c0837k) {
        E2.l.e("byteString", c0837k);
        c0837k.q(this, c0837k.c());
    }

    public final void W(byte[] bArr, int i4, int i5) {
        E2.l.e("source", bArr);
        long j4 = i5;
        AbstractC0551d.f(bArr.length, i4, j4);
        int i6 = i5 + i4;
        while (i4 < i6) {
            E eU = U(1);
            int iMin = Math.min(i6 - i4, 8192 - eU.f11452c);
            int i7 = i4 + iMin;
            p067r2.k.z(bArr, eU.f11452c, i4, eU.f11450a, i7);
            eU.f11452c += iMin;
            i4 = i7;
        }
        this.f11489e += j4;
    }

    public final void X(J j4) {
        E2.l.e("source", j4);
        while (j4.m(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
        }
    }

    public final void Y(int i4) {
        E eU = U(1);
        int i5 = eU.f11452c;
        eU.f11452c = i5 + 1;
        eU.f11450a[i5] = (byte) i4;
        this.f11489e++;
    }

    public final void Z(long j4) {
        if (j4 == 0) {
            Y(48);
            return;
        }
        long j5 = (j4 >>> 1) | j4;
        long j6 = j5 | (j5 >>> 2);
        long j7 = j6 | (j6 >>> 4);
        long j8 = j7 | (j7 >>> 8);
        long j9 = j8 | (j8 >>> 16);
        long j10 = j9 | (j9 >>> 32);
        long j11 = j10 - ((j10 >>> 1) & 6148914691236517205L);
        long j12 = ((j11 >>> 2) & 3689348814741910323L) + (j11 & 3689348814741910323L);
        long j13 = ((j12 >>> 4) + j12) & 1085102592571150095L;
        long j14 = j13 + (j13 >>> 8);
        long j15 = j14 + (j14 >>> 16);
        int i4 = (int) ((((j15 & 63) + ((j15 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        E eU = U(i4);
        int i5 = eU.f11452c;
        for (int i6 = (i5 + i4) - 1; i6 >= i5; i6--) {
            eU.f11450a[i6] = v3.a.f12127a[(int) (15 & j4)];
            j4 >>>= 4;
        }
        eU.f11452c += i4;
        this.f11489e += (long) i4;
    }

    @Override // u3.J
    public final L a() {
        return L.f11463d;
    }

    public final void a0(int i4) {
        E eU = U(4);
        int i5 = eU.f11452c;
        byte[] bArr = eU.f11450a;
        bArr[i5] = (byte) ((i4 >>> 24) & 255);
        bArr[i5 + 1] = (byte) ((i4 >>> 16) & 255);
        bArr[i5 + 2] = (byte) ((i4 >>> 8) & 255);
        bArr[i5 + 3] = (byte) (i4 & 255);
        eU.f11452c = i5 + 4;
        this.f11489e += 4;
    }

    public final long b() {
        long j4 = this.f11489e;
        if (j4 == 0) {
            return 0L;
        }
        E e4 = this.f11488d;
        E2.l.b(e4);
        E e5 = e4.f11456g;
        E2.l.b(e5);
        int i4 = e5.f11452c;
        if (i4 < 8192 && e5.f11454e) {
            j4 -= (long) (i4 - e5.f11451b);
        }
        return j4;
    }

    public final void b0(int i4, int i5, String str) {
        char cCharAt;
        E2.l.e("string", str);
        if (i4 < 0) {
            throw new IllegalArgumentException(B.j.g(i4, "beginIndex < 0: ").toString());
        }
        if (i5 < i4) {
            throw new IllegalArgumentException(p046m0.a.d(i5, i4, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i5 > str.length()) {
            StringBuilder sbP = B.j.p("endIndex > string.length: ", " > ", i5);
            sbP.append(str.length());
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        while (i4 < i5) {
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 < 128) {
                E eU = U(1);
                int i6 = eU.f11452c - i4;
                int iMin = Math.min(i5, 8192 - i6);
                int i7 = i4 + 1;
                byte[] bArr = eU.f11450a;
                bArr[i4 + i6] = (byte) cCharAt2;
                while (true) {
                    i4 = i7;
                    if (i4 >= iMin || (cCharAt = str.charAt(i4)) >= 128) {
                        break;
                    }
                    i7 = i4 + 1;
                    bArr[i4 + i6] = (byte) cCharAt;
                }
                int i8 = eU.f11452c;
                int i9 = (i6 + i4) - i8;
                eU.f11452c = i8 + i9;
                this.f11489e += (long) i9;
            } else {
                if (cCharAt2 < 2048) {
                    E eU2 = U(2);
                    int i10 = eU2.f11452c;
                    byte b4 = (byte) ((cCharAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                    byte[] bArr2 = eU2.f11450a;
                    bArr2[i10] = b4;
                    bArr2[i10 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    eU2.f11452c = i10 + 2;
                    this.f11489e += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    E eU3 = U(3);
                    int i11 = eU3.f11452c;
                    byte[] bArr3 = eU3.f11450a;
                    bArr3[i11] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i11 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i11 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    eU3.f11452c = i11 + 3;
                    this.f11489e += 3;
                } else {
                    int i12 = i4 + 1;
                    char cCharAt3 = i12 < i5 ? str.charAt(i12) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        Y(63);
                        i4 = i12;
                    } else {
                        int i13 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        E eU4 = U(4);
                        int i14 = eU4.f11452c;
                        byte b5 = (byte) ((i13 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        byte[] bArr4 = eU4.f11450a;
                        bArr4[i14] = b5;
                        bArr4[i14 + 1] = (byte) (((i13 >> 12) & 63) | 128);
                        bArr4[i14 + 2] = (byte) (((i13 >> 6) & 63) | 128);
                        bArr4[i14 + 3] = (byte) ((i13 & 63) | 128);
                        eU4.f11452c = i14 + 4;
                        this.f11489e += 4;
                        i4 += 2;
                    }
                }
                i4++;
            }
        }
    }

    public final void c(C0834h c0834h, long j4, long j5) {
        E2.l.e("out", c0834h);
        AbstractC0551d.f(this.f11489e, j4, j5);
        if (j5 == 0) {
            return;
        }
        c0834h.f11489e += j5;
        E e4 = this.f11488d;
        while (true) {
            E2.l.b(e4);
            long j6 = e4.f11452c - e4.f11451b;
            if (j4 < j6) {
                break;
            }
            j4 -= j6;
            e4 = e4.f11455f;
        }
        while (j5 > 0) {
            E2.l.b(e4);
            E eC = e4.c();
            int i4 = eC.f11451b + ((int) j4);
            eC.f11451b = i4;
            eC.f11452c = Math.min(i4 + ((int) j5), eC.f11452c);
            E e5 = c0834h.f11488d;
            if (e5 == null) {
                eC.f11456g = eC;
                eC.f11455f = eC;
                c0834h.f11488d = eC;
            } else {
                E e6 = e5.f11456g;
                E2.l.b(e6);
                e6.b(eC);
            }
            j5 -= (long) (eC.f11452c - eC.f11451b);
            e4 = e4.f11455f;
            j4 = 0;
        }
    }

    public final void c0(String str) {
        E2.l.e("string", str);
        b0(0, str.length(), str);
    }

    public final Object clone() {
        C0834h c0834h = new C0834h();
        if (this.f11489e != 0) {
            E e4 = this.f11488d;
            E2.l.b(e4);
            E eC = e4.c();
            c0834h.f11488d = eC;
            eC.f11456g = eC;
            eC.f11455f = eC;
            for (E e5 = e4.f11455f; e5 != e4; e5 = e5.f11455f) {
                E e6 = eC.f11456g;
                E2.l.b(e6);
                E2.l.b(e5);
                e6.b(e5.c());
            }
            c0834h.f11489e = this.f11489e;
        }
        return c0834h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, u3.H
    public final void close() {
    }

    public final void d0(int i4) {
        if (i4 < 128) {
            Y(i4);
            return;
        }
        if (i4 < 2048) {
            E eU = U(2);
            int i5 = eU.f11452c;
            byte b4 = (byte) ((i4 >> 6) | PsExtractor.AUDIO_STREAM);
            byte[] bArr = eU.f11450a;
            bArr[i5] = b4;
            bArr[i5 + 1] = (byte) ((i4 & 63) | 128);
            eU.f11452c = i5 + 2;
            this.f11489e += 2;
            return;
        }
        if (55296 <= i4 && i4 < 57344) {
            Y(63);
            return;
        }
        if (i4 < 65536) {
            E eU2 = U(3);
            int i6 = eU2.f11452c;
            byte[] bArr2 = eU2.f11450a;
            bArr2[i6] = (byte) ((i4 >> 12) | 224);
            bArr2[i6 + 1] = (byte) (((i4 >> 6) & 63) | 128);
            bArr2[i6 + 2] = (byte) ((i4 & 63) | 128);
            eU2.f11452c = i6 + 3;
            this.f11489e += 3;
            return;
        }
        if (i4 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x".concat(AbstractC0551d.q(i4)));
        }
        E eU3 = U(4);
        int i7 = eU3.f11452c;
        byte b5 = (byte) ((i4 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
        byte[] bArr3 = eU3.f11450a;
        bArr3[i7] = b5;
        bArr3[i7 + 1] = (byte) (((i4 >> 12) & 63) | 128);
        bArr3[i7 + 2] = (byte) (((i4 >> 6) & 63) | 128);
        bArr3[i7 + 3] = (byte) ((i4 & 63) | 128);
        eU3.f11452c = i7 + 4;
        this.f11489e += 4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0834h) {
                long j4 = this.f11489e;
                C0834h c0834h = (C0834h) obj;
                if (j4 == c0834h.f11489e) {
                    if (j4 != 0) {
                        E e4 = this.f11488d;
                        E2.l.b(e4);
                        E e5 = c0834h.f11488d;
                        E2.l.b(e5);
                        int i4 = e4.f11451b;
                        int i5 = e5.f11451b;
                        long j5 = 0;
                        while (j5 < this.f11489e) {
                            long jMin = Math.min(e4.f11452c - i4, e5.f11452c - i5);
                            long j6 = 0;
                            while (j6 < jMin) {
                                int i6 = i4 + 1;
                                byte b4 = e4.f11450a[i4];
                                int i7 = i5 + 1;
                                if (b4 == e5.f11450a[i5]) {
                                    j6++;
                                    i5 = i7;
                                    i4 = i6;
                                }
                            }
                            if (i4 == e4.f11452c) {
                                E e6 = e4.f11455f;
                                E2.l.b(e6);
                                i4 = e6.f11451b;
                                e4 = e6;
                            }
                            if (i5 == e5.f11452c) {
                                e5 = e5.f11455f;
                                E2.l.b(e5);
                                i5 = e5.f11451b;
                            }
                            j5 += jMin;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f() {
        return this.f11489e == 0;
    }

    @Override // u3.H, java.io.Flushable
    public final void flush() {
    }

    public final int hashCode() {
        E e4 = this.f11488d;
        if (e4 == null) {
            return 0;
        }
        int i4 = 1;
        do {
            int i5 = e4.f11452c;
            for (int i6 = e4.f11451b; i6 < i5; i6++) {
                i4 = (i4 * 31) + e4.f11450a[i6];
            }
            e4 = e4.f11455f;
            E2.l.b(e4);
        } while (e4 != this.f11488d);
        return i4;
    }

    public final byte i(long j4) {
        AbstractC0551d.f(this.f11489e, j4, 1L);
        E e4 = this.f11488d;
        if (e4 == null) {
            E2.l.b(null);
            throw null;
        }
        long j5 = this.f11489e;
        if (j5 - j4 < j4) {
            while (j5 > j4) {
                e4 = e4.f11456g;
                E2.l.b(e4);
                j5 -= (long) (e4.f11452c - e4.f11451b);
            }
            return e4.f11450a[(int) ((((long) e4.f11451b) + j4) - j5)];
        }
        long j6 = 0;
        while (true) {
            int i4 = e4.f11452c;
            int i5 = e4.f11451b;
            long j7 = ((long) (i4 - i5)) + j6;
            if (j7 > j4) {
                return e4.f11450a[(int) ((((long) i5) + j4) - j6)];
            }
            e4 = e4.f11455f;
            E2.l.b(e4);
            j6 = j7;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final long j(C0837k c0837k) {
        int i4;
        int i5;
        E2.l.e("targetBytes", c0837k);
        E e4 = this.f11488d;
        if (e4 == null) {
            return -1L;
        }
        long j4 = this.f11489e;
        long j5 = 0;
        byte[] bArr = c0837k.f11491d;
        if (j4 < 0) {
            while (j4 > 0) {
                e4 = e4.f11456g;
                E2.l.b(e4);
                j4 -= (long) (e4.f11452c - e4.f11451b);
            }
            if (bArr.length == 2) {
                byte b4 = bArr[0];
                byte b5 = bArr[1];
                while (j4 < this.f11489e) {
                    i4 = (int) ((((long) e4.f11451b) + j5) - j4);
                    int i6 = e4.f11452c;
                    while (true) {
                        if (i4 >= i6) {
                            j5 = ((long) (e4.f11452c - e4.f11451b)) + j4;
                            e4 = e4.f11455f;
                            E2.l.b(e4);
                            j4 = j5;
                        } else {
                            byte b6 = e4.f11450a[i4];
                            if (b6 == b4 || b6 == b5) {
                                i5 = e4.f11451b;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                return -1L;
            }
            while (j4 < this.f11489e) {
                i4 = (int) ((((long) e4.f11451b) + j5) - j4);
                int i7 = e4.f11452c;
                while (true) {
                    if (i4 < i7) {
                        byte b7 = e4.f11450a[i4];
                        int length = bArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= length) {
                                i4++;
                            } else if (b7 == bArr[i8]) {
                                i5 = e4.f11451b;
                            } else {
                                i8++;
                            }
                        }
                    } else {
                        j5 = ((long) (e4.f11452c - e4.f11451b)) + j4;
                        e4 = e4.f11455f;
                        E2.l.b(e4);
                        j4 = j5;
                    }
                }
            }
            return -1L;
        }
        j4 = 0;
        while (true) {
            long j6 = ((long) (e4.f11452c - e4.f11451b)) + j4;
            if (j6 > 0) {
                break;
            }
            e4 = e4.f11455f;
            E2.l.b(e4);
            j4 = j6;
        }
        if (bArr.length == 2) {
            byte b8 = bArr[0];
            byte b9 = bArr[1];
            while (j4 < this.f11489e) {
                i4 = (int) ((((long) e4.f11451b) + j5) - j4);
                int i9 = e4.f11452c;
                while (true) {
                    if (i4 >= i9) {
                        j5 = ((long) (e4.f11452c - e4.f11451b)) + j4;
                        e4 = e4.f11455f;
                        E2.l.b(e4);
                        j4 = j5;
                    } else {
                        byte b10 = e4.f11450a[i4];
                        if (b10 == b8 || b10 == b9) {
                            i5 = e4.f11451b;
                        } else {
                            i4++;
                        }
                    }
                }
            }
            return -1L;
        }
        while (j4 < this.f11489e) {
            i4 = (int) ((((long) e4.f11451b) + j5) - j4);
            int i10 = e4.f11452c;
            while (true) {
                if (i4 < i10) {
                    byte b11 = e4.f11450a[i4];
                    int length2 = bArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length2) {
                            i4++;
                        } else if (b11 == bArr[i11]) {
                            i5 = e4.f11451b;
                        } else {
                            i11++;
                        }
                    }
                } else {
                    j5 = ((long) (e4.f11452c - e4.f11451b)) + j4;
                    e4 = e4.f11455f;
                    E2.l.b(e4);
                    j4 = j5;
                }
            }
        }
        return -1L;
        return ((long) (i4 - i5)) + j4;
    }

    public final boolean k(C0837k c0837k) {
        E2.l.e("bytes", c0837k);
        byte[] bArr = c0837k.f11491d;
        int length = bArr.length;
        if (length < 0 || this.f11489e < length || bArr.length < length) {
            return false;
        }
        for (int i4 = 0; i4 < length; i4++) {
            if (i(i4) != bArr[i4]) {
                return false;
            }
        }
        return true;
    }

    @Override // u3.InterfaceC0836j
    public final boolean l(long j4) {
        return this.f11489e >= j4;
    }

    @Override // u3.J
    public final long m(C0834h c0834h, long j4) {
        E2.l.e("sink", c0834h);
        if (j4 < 0) {
            throw new IllegalArgumentException(p046m0.a.e("byteCount < 0: ", j4).toString());
        }
        long j5 = this.f11489e;
        if (j5 == 0) {
            return -1L;
        }
        if (j4 > j5) {
            j4 = j5;
        }
        c0834h.O(this, j4);
        return j4;
    }

    public final int n(byte[] bArr, int i4, int i5) {
        E2.l.e("sink", bArr);
        AbstractC0551d.f(bArr.length, i4, i5);
        E e4 = this.f11488d;
        if (e4 == null) {
            return -1;
        }
        int iMin = Math.min(i5, e4.f11452c - e4.f11451b);
        int i6 = e4.f11451b;
        p067r2.k.z(e4.f11450a, i4, i6, bArr, i6 + iMin);
        int i7 = e4.f11451b + iMin;
        e4.f11451b = i7;
        this.f11489e -= (long) iMin;
        if (i7 == e4.f11452c) {
            this.f11488d = e4.a();
            F.a(e4);
        }
        return iMin;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        E2.l.e("sink", byteBuffer);
        E e4 = this.f11488d;
        if (e4 == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), e4.f11452c - e4.f11451b);
        byteBuffer.put(e4.f11450a, e4.f11451b, iMin);
        int i4 = e4.f11451b + iMin;
        e4.f11451b = i4;
        this.f11489e -= (long) iMin;
        if (i4 == e4.f11452c) {
            this.f11488d = e4.a();
            F.a(e4);
        }
        return iMin;
    }

    public final String toString() {
        long j4 = this.f11489e;
        if (j4 <= 2147483647L) {
            return T((int) j4).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f11489e).toString());
    }

    public final byte u() throws EOFException {
        if (this.f11489e == 0) {
            throw new EOFException();
        }
        E e4 = this.f11488d;
        E2.l.b(e4);
        int i4 = e4.f11451b;
        int i5 = e4.f11452c;
        int i6 = i4 + 1;
        byte b4 = e4.f11450a[i4];
        this.f11489e--;
        if (i6 == i5) {
            this.f11488d = e4.a();
            F.a(e4);
        } else {
            e4.f11451b = i6;
        }
        return b4;
    }

    @Override // u3.InterfaceC0836j
    public final C0834h v() {
        return this;
    }

    @Override // u3.InterfaceC0835i
    public final /* bridge */ /* synthetic */ InterfaceC0835i w(int i4) {
        Y(i4);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        E2.l.e("source", byteBuffer);
        int iRemaining = byteBuffer.remaining();
        int i4 = iRemaining;
        while (i4 > 0) {
            E eU = U(1);
            int iMin = Math.min(i4, 8192 - eU.f11452c);
            byteBuffer.get(eU.f11450a, eU.f11452c, iMin);
            i4 -= iMin;
            eU.f11452c += iMin;
        }
        this.f11489e += (long) iRemaining;
        return iRemaining;
    }

    @Override // u3.InterfaceC0836j
    public final long x(C c4) {
        long j4 = this.f11489e;
        if (j4 > 0) {
            c4.O(this, j4);
        }
        return j4;
    }

    public final byte[] z(long j4) throws EOFException {
        if (j4 < 0 || j4 > 2147483647L) {
            throw new IllegalArgumentException(p046m0.a.e("byteCount: ", j4).toString());
        }
        if (this.f11489e < j4) {
            throw new EOFException();
        }
        int i4 = (int) j4;
        byte[] bArr = new byte[i4];
        int i5 = 0;
        while (i5 < i4) {
            int iN = n(bArr, i5, i4 - i5);
            if (iN == -1) {
                throw new EOFException();
            }
            i5 += iN;
        }
        return bArr;
    }
}
