package androidx.datastore.preferences.protobuf;

import androidx.media3.common.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0390i extends AbstractC0391j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InputStream f6085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f6086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6091i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6092j = Log.LOG_LEVEL_OFF;

    public C0390i(InputStream inputStream) {
        Charset charset = AbstractC0403w.f6139a;
        this.f6085c = inputStream;
        this.f6086d = new byte[4096];
        this.f6087e = 0;
        this.f6089g = 0;
        this.f6091i = 0;
    }

    public final ArrayList A(int i4) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i4 > 0) {
            int iMin = Math.min(i4, 4096);
            byte[] bArr = new byte[iMin];
            int i5 = 0;
            while (i5 < iMin) {
                int i6 = this.f6085c.read(bArr, i5, iMin - i5);
                if (i6 == -1) {
                    throw C0405y.e();
                }
                this.f6091i += i6;
                i5 += i6;
            }
            i4 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int B() throws C0405y {
        int i4 = this.f6089g;
        if (this.f6087e - i4 < 4) {
            H(4);
            i4 = this.f6089g;
        }
        this.f6089g = i4 + 4;
        byte[] bArr = this.f6086d;
        return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
    }

    public final long C() throws C0405y {
        int i4 = this.f6089g;
        if (this.f6087e - i4 < 8) {
            H(8);
            i4 = this.f6089g;
        }
        this.f6089g = i4 + 8;
        byte[] bArr = this.f6086d;
        return ((((long) bArr[i4 + 7]) & 255) << 56) | (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
    }

    public final int D() {
        int i4;
        int i5 = this.f6089g;
        int i6 = this.f6087e;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f6086d;
            byte b4 = bArr[i5];
            if (b4 >= 0) {
                this.f6089g = i7;
                return b4;
            }
            if (i6 - i7 >= 9) {
                int i8 = i5 + 2;
                int i9 = (bArr[i7] << 7) ^ b4;
                if (i9 < 0) {
                    i4 = i9 ^ (-128);
                } else {
                    int i10 = i5 + 3;
                    int i11 = (bArr[i8] << 14) ^ i9;
                    if (i11 >= 0) {
                        i4 = i11 ^ 16256;
                    } else {
                        int i12 = i5 + 4;
                        int i13 = i11 ^ (bArr[i10] << 21);
                        if (i13 < 0) {
                            i4 = (-2080896) ^ i13;
                        } else {
                            i10 = i5 + 5;
                            byte b5 = bArr[i12];
                            int i14 = (i13 ^ (b5 << 28)) ^ 266354560;
                            if (b5 < 0) {
                                i12 = i5 + 6;
                                if (bArr[i10] < 0) {
                                    i10 = i5 + 7;
                                    if (bArr[i12] < 0) {
                                        i12 = i5 + 8;
                                        if (bArr[i10] < 0) {
                                            i10 = i5 + 9;
                                            if (bArr[i12] < 0) {
                                                int i15 = i5 + 10;
                                                if (bArr[i10] >= 0) {
                                                    i8 = i15;
                                                    i4 = i14;
                                                }
                                            }
                                        }
                                    }
                                }
                                i4 = i14;
                            }
                            i4 = i14;
                        }
                        i8 = i12;
                    }
                    i8 = i10;
                }
                this.f6089g = i8;
                return i4;
            }
        }
        return (int) F();
    }

    public final long E() {
        long j4;
        long j5;
        long j6;
        long j7;
        int i4 = this.f6089g;
        int i5 = this.f6087e;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f6086d;
            byte b4 = bArr[i4];
            if (b4 >= 0) {
                this.f6089g = i6;
                return b4;
            }
            if (i5 - i6 >= 9) {
                int i7 = i4 + 2;
                int i8 = (bArr[i6] << 7) ^ b4;
                if (i8 < 0) {
                    j4 = i8 ^ (-128);
                } else {
                    int i9 = i4 + 3;
                    int i10 = (bArr[i7] << 14) ^ i8;
                    if (i10 >= 0) {
                        j4 = i10 ^ 16256;
                        i7 = i9;
                    } else {
                        int i11 = i4 + 4;
                        int i12 = i10 ^ (bArr[i9] << 21);
                        if (i12 < 0) {
                            j7 = (-2080896) ^ i12;
                        } else {
                            long j8 = i12;
                            i7 = i4 + 5;
                            long j9 = j8 ^ (((long) bArr[i11]) << 28);
                            if (j9 >= 0) {
                                j6 = 266354560;
                            } else {
                                i11 = i4 + 6;
                                long j10 = j9 ^ (((long) bArr[i7]) << 35);
                                if (j10 < 0) {
                                    j5 = -34093383808L;
                                } else {
                                    i7 = i4 + 7;
                                    j9 = j10 ^ (((long) bArr[i11]) << 42);
                                    if (j9 >= 0) {
                                        j6 = 4363953127296L;
                                    } else {
                                        i11 = i4 + 8;
                                        j10 = j9 ^ (((long) bArr[i7]) << 49);
                                        if (j10 < 0) {
                                            j5 = -558586000294016L;
                                        } else {
                                            i7 = i4 + 9;
                                            long j11 = (j10 ^ (((long) bArr[i11]) << 56)) ^ 71499008037633920L;
                                            if (j11 < 0) {
                                                int i13 = i4 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i7 = i13;
                                                }
                                            }
                                            j4 = j11;
                                        }
                                    }
                                }
                                j7 = j5 ^ j10;
                            }
                            j4 = j6 ^ j9;
                        }
                        i7 = i11;
                        j4 = j7;
                    }
                }
                this.f6089g = i7;
                return j4;
            }
        }
        return F();
    }

    public final long F() throws C0405y {
        long j4 = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            if (this.f6089g == this.f6087e) {
                H(1);
            }
            int i5 = this.f6089g;
            this.f6089g = i5 + 1;
            byte b4 = this.f6086d[i5];
            j4 |= ((long) (b4 & 127)) << i4;
            if ((b4 & 128) == 0) {
                return j4;
            }
        }
        throw C0405y.c();
    }

    public final void G() {
        int i4 = this.f6087e + this.f6088f;
        this.f6087e = i4;
        int i5 = this.f6091i + i4;
        int i6 = this.f6092j;
        if (i5 <= i6) {
            this.f6088f = 0;
            return;
        }
        int i7 = i5 - i6;
        this.f6088f = i7;
        this.f6087e = i4 - i7;
    }

    public final void H(int i4) throws C0405y {
        if (J(i4)) {
            return;
        }
        if (i4 <= (Log.LOG_LEVEL_OFF - this.f6091i) - this.f6089g) {
            throw C0405y.e();
        }
        throw new C0405y("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void I(int i4) throws C0405y {
        int i5 = this.f6087e;
        int i6 = this.f6089g;
        if (i4 <= i5 - i6 && i4 >= 0) {
            this.f6089g = i6 + i4;
            return;
        }
        InputStream inputStream = this.f6085c;
        if (i4 < 0) {
            throw C0405y.d();
        }
        int i7 = this.f6091i;
        int i8 = i7 + i6;
        int i9 = i8 + i4;
        int i10 = this.f6092j;
        if (i9 > i10) {
            I((i10 - i7) - i6);
            throw C0405y.e();
        }
        this.f6091i = i8;
        int i11 = i5 - i6;
        this.f6087e = 0;
        this.f6089g = 0;
        while (i11 < i4) {
            long j4 = i4 - i11;
            try {
                try {
                    long jSkip = inputStream.skip(j4);
                    if (jSkip < 0 || jSkip > j4) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i11 += (int) jSkip;
                    }
                } catch (C0405y e4) {
                    e4.f6141d = true;
                    throw e4;
                }
            } catch (Throwable th) {
                this.f6091i += i11;
                G();
                throw th;
            }
        }
        this.f6091i += i11;
        G();
        if (i11 >= i4) {
            return;
        }
        int i12 = this.f6087e;
        int i13 = i12 - this.f6089g;
        this.f6089g = i12;
        H(1);
        while (true) {
            int i14 = i4 - i13;
            int i15 = this.f6087e;
            if (i14 <= i15) {
                this.f6089g = i14;
                return;
            } else {
                i13 += i15;
                this.f6089g = i15;
                H(1);
            }
        }
    }

    public final boolean J(int i4) throws IOException {
        int i5 = this.f6089g;
        int i6 = i5 + i4;
        int i7 = this.f6087e;
        if (i6 <= i7) {
            throw new IllegalStateException(B.j.j("refillBuffer() called when ", " bytes were already available in buffer", i4));
        }
        int i8 = this.f6091i;
        if (i4 > (Log.LOG_LEVEL_OFF - i8) - i5 || i8 + i5 + i4 > this.f6092j) {
            return false;
        }
        byte[] bArr = this.f6086d;
        if (i5 > 0) {
            if (i7 > i5) {
                System.arraycopy(bArr, i5, bArr, 0, i7 - i5);
            }
            this.f6091i += i5;
            this.f6087e -= i5;
            this.f6089g = 0;
        }
        int i9 = this.f6087e;
        int iMin = Math.min(bArr.length - i9, (Log.LOG_LEVEL_OFF - this.f6091i) - i9);
        InputStream inputStream = this.f6085c;
        try {
            int i10 = inputStream.read(bArr, i9, iMin);
            if (i10 == 0 || i10 < -1 || i10 > bArr.length) {
                throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i10 + "\nThe InputStream implementation is buggy.");
            }
            if (i10 <= 0) {
                return false;
            }
            this.f6087e += i10;
            G();
            if (this.f6087e >= i4) {
                return true;
            }
            return J(i4);
        } catch (C0405y e4) {
            e4.f6141d = true;
            throw e4;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final void a(int i4) throws C0405y {
        if (this.f6090h != i4) {
            throw new C0405y("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int b() {
        return this.f6091i + this.f6089g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final boolean c() {
        return this.f6089g == this.f6087e && !J(1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final void d(int i4) {
        this.f6092j = i4;
        G();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int e(int i4) throws C0405y {
        if (i4 < 0) {
            throw C0405y.d();
        }
        int i5 = this.f6091i + this.f6089g + i4;
        int i6 = this.f6092j;
        if (i5 > i6) {
            throw C0405y.e();
        }
        this.f6092j = i5;
        G();
        return i6;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final boolean f() {
        return E() != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final C0388g g() throws IOException {
        int iD = D();
        int i4 = this.f6087e;
        int i5 = this.f6089g;
        int i6 = i4 - i5;
        byte[] bArr = this.f6086d;
        if (iD <= i6 && iD > 0) {
            C0388g c0388gH = C0388g.h(bArr, i5, iD);
            this.f6089g += iD;
            return c0388gH;
        }
        if (iD == 0) {
            return C0388g.f6072f;
        }
        byte[] bArrZ = z(iD);
        if (bArrZ != null) {
            return C0388g.h(bArrZ, 0, bArrZ.length);
        }
        int i7 = this.f6089g;
        int i8 = this.f6087e;
        int length = i8 - i7;
        this.f6091i += i8;
        this.f6089g = 0;
        this.f6087e = 0;
        ArrayList<byte[]> arrayListA = A(iD - length);
        byte[] bArr2 = new byte[iD];
        System.arraycopy(bArr, i7, bArr2, 0, length);
        for (byte[] bArr3 : arrayListA) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        C0388g c0388g = C0388g.f6072f;
        return new C0388g(bArr2);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final double h() {
        return Double.longBitsToDouble(C());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int i() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int j() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final long k() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final float l() {
        return Float.intBitsToFloat(B());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int m() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final long n() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int o() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final long p() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int q() {
        int iD = D();
        return (-(iD & 1)) ^ (iD >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final long r() {
        long jE = E();
        return (-(jE & 1)) ^ (jE >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final String s() throws C0405y {
        int iD = D();
        byte[] bArr = this.f6086d;
        if (iD > 0) {
            int i4 = this.f6087e;
            int i5 = this.f6089g;
            if (iD <= i4 - i5) {
                String str = new String(bArr, i5, iD, AbstractC0403w.f6139a);
                this.f6089g += iD;
                return str;
            }
        }
        if (iD == 0) {
            return "";
        }
        if (iD > this.f6087e) {
            return new String(y(iD), AbstractC0403w.f6139a);
        }
        H(iD);
        String str2 = new String(bArr, this.f6089g, iD, AbstractC0403w.f6139a);
        this.f6089g += iD;
        return str2;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final String t() throws IOException {
        int iD = D();
        int i4 = this.f6089g;
        int i5 = this.f6087e;
        int i6 = i5 - i4;
        byte[] bArrY = this.f6086d;
        if (iD <= i6 && iD > 0) {
            this.f6089g = i4 + iD;
        } else {
            if (iD == 0) {
                return "";
            }
            i4 = 0;
            if (iD <= i5) {
                H(iD);
                this.f6089g = iD;
            } else {
                bArrY = y(iD);
            }
        }
        return u0.f6138a.a(bArrY, i4, iD);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int u() throws C0405y {
        if (c()) {
            this.f6090h = 0;
            return 0;
        }
        int iD = D();
        this.f6090h = iD;
        if ((iD >>> 3) != 0) {
            return iD;
        }
        throw new C0405y("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int v() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final long w() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final boolean x(int i4) throws C0405y {
        int iU;
        int i5 = i4 & 7;
        int i6 = 0;
        if (i5 == 0) {
            int i7 = this.f6087e - this.f6089g;
            byte[] bArr = this.f6086d;
            if (i7 >= 10) {
                while (i6 < 10) {
                    int i8 = this.f6089g;
                    this.f6089g = i8 + 1;
                    if (bArr[i8] < 0) {
                        i6++;
                    }
                }
                throw C0405y.c();
            }
            while (i6 < 10) {
                if (this.f6089g == this.f6087e) {
                    H(1);
                }
                int i9 = this.f6089g;
                this.f6089g = i9 + 1;
                if (bArr[i9] < 0) {
                    i6++;
                }
            }
            throw C0405y.c();
            return true;
        }
        if (i5 == 1) {
            I(8);
            return true;
        }
        if (i5 == 2) {
            I(D());
            return true;
        }
        if (i5 != 3) {
            if (i5 == 4) {
                return false;
            }
            if (i5 != 5) {
                throw C0405y.b();
            }
            I(4);
            return true;
        }
        do {
            iU = u();
            if (iU == 0) {
                break;
            }
        } while (x(iU));
        a(((i4 >>> 3) << 3) | 4);
        return true;
    }

    public final byte[] y(int i4) throws IOException {
        byte[] bArrZ = z(i4);
        if (bArrZ != null) {
            return bArrZ;
        }
        int i5 = this.f6089g;
        int i6 = this.f6087e;
        int length = i6 - i5;
        this.f6091i += i6;
        this.f6089g = 0;
        this.f6087e = 0;
        ArrayList<byte[]> arrayListA = A(i4 - length);
        byte[] bArr = new byte[i4];
        System.arraycopy(this.f6086d, i5, bArr, 0, length);
        for (byte[] bArr2 : arrayListA) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] z(int i4) throws IOException {
        if (i4 == 0) {
            return AbstractC0403w.f6140b;
        }
        if (i4 < 0) {
            throw C0405y.d();
        }
        int i5 = this.f6091i;
        int i6 = this.f6089g;
        int i7 = i5 + i6 + i4;
        if (i7 - Log.LOG_LEVEL_OFF > 0) {
            throw new C0405y("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i8 = this.f6092j;
        if (i7 > i8) {
            I((i8 - i5) - i6);
            throw C0405y.e();
        }
        int i9 = this.f6087e - i6;
        int i10 = i4 - i9;
        InputStream inputStream = this.f6085c;
        if (i10 >= 4096) {
            try {
                if (i10 > inputStream.available()) {
                    return null;
                }
            } catch (C0405y e4) {
                e4.f6141d = true;
                throw e4;
            }
        }
        byte[] bArr = new byte[i4];
        System.arraycopy(this.f6086d, this.f6089g, bArr, 0, i9);
        this.f6091i += this.f6087e;
        this.f6089g = 0;
        this.f6087e = 0;
        while (i9 < i4) {
            try {
                int i11 = inputStream.read(bArr, i9, i4 - i9);
                if (i11 == -1) {
                    throw C0405y.e();
                }
                this.f6091i += i11;
                i9 += i11;
            } catch (C0405y e5) {
                e5.f6141d = true;
                throw e5;
            }
        }
        return bArr;
    }
}
