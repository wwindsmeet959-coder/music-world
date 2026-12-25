package androidx.datastore.preferences.protobuf;

import androidx.media3.common.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0389h extends AbstractC0391j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f6078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6084i = Log.LOG_LEVEL_OFF;

    public C0389h(byte[] bArr, int i4, int i5, boolean z3) {
        this.f6078c = bArr;
        this.f6079d = i5 + i4;
        this.f6081f = i4;
        this.f6082g = i4;
    }

    public final int A() {
        int i4;
        int i5 = this.f6081f;
        int i6 = this.f6079d;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f6078c;
            byte b4 = bArr[i5];
            if (b4 >= 0) {
                this.f6081f = i7;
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
                this.f6081f = i8;
                return i4;
            }
        }
        return (int) C();
    }

    public final long B() {
        long j4;
        long j5;
        long j6;
        long j7;
        int i4 = this.f6081f;
        int i5 = this.f6079d;
        if (i5 != i4) {
            int i6 = i4 + 1;
            byte[] bArr = this.f6078c;
            byte b4 = bArr[i4];
            if (b4 >= 0) {
                this.f6081f = i6;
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
                this.f6081f = i7;
                return j4;
            }
        }
        return C();
    }

    public final long C() throws C0405y {
        long j4 = 0;
        for (int i4 = 0; i4 < 64; i4 += 7) {
            int i5 = this.f6081f;
            if (i5 == this.f6079d) {
                throw C0405y.e();
            }
            this.f6081f = i5 + 1;
            byte b4 = this.f6078c[i5];
            j4 |= ((long) (b4 & 127)) << i4;
            if ((b4 & 128) == 0) {
                return j4;
            }
        }
        throw C0405y.c();
    }

    public final void D() {
        int i4 = this.f6079d + this.f6080e;
        this.f6079d = i4;
        int i5 = i4 - this.f6082g;
        int i6 = this.f6084i;
        if (i5 <= i6) {
            this.f6080e = 0;
            return;
        }
        int i7 = i5 - i6;
        this.f6080e = i7;
        this.f6079d = i4 - i7;
    }

    public final void E(int i4) throws C0405y {
        if (i4 >= 0) {
            int i5 = this.f6079d;
            int i6 = this.f6081f;
            if (i4 <= i5 - i6) {
                this.f6081f = i6 + i4;
                return;
            }
        }
        if (i4 >= 0) {
            throw C0405y.e();
        }
        throw C0405y.d();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final void a(int i4) throws C0405y {
        if (this.f6083h != i4) {
            throw new C0405y("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int b() {
        return this.f6081f - this.f6082g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final boolean c() {
        return this.f6081f == this.f6079d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final void d(int i4) {
        this.f6084i = i4;
        D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int e(int i4) throws C0405y {
        if (i4 < 0) {
            throw C0405y.d();
        }
        int iB = b() + i4;
        if (iB < 0) {
            throw new C0405y("Failed to parse the message.");
        }
        int i5 = this.f6084i;
        if (iB > i5) {
            throw C0405y.e();
        }
        this.f6084i = iB;
        D();
        return i5;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final boolean f() {
        return B() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final C0388g g() throws C0405y {
        byte[] bArrCopyOfRange;
        int iA = A();
        byte[] bArr = this.f6078c;
        if (iA > 0) {
            int i4 = this.f6079d;
            int i5 = this.f6081f;
            if (iA <= i4 - i5) {
                C0388g c0388gH = C0388g.h(bArr, i5, iA);
                this.f6081f += iA;
                return c0388gH;
            }
        }
        if (iA == 0) {
            return C0388g.f6072f;
        }
        if (iA > 0) {
            int i6 = this.f6079d;
            int i7 = this.f6081f;
            if (iA <= i6 - i7) {
                int i8 = iA + i7;
                this.f6081f = i8;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i7, i8);
            } else {
                if (iA <= 0) {
                    throw C0405y.e();
                }
                if (iA == 0) {
                    throw C0405y.d();
                }
                bArrCopyOfRange = AbstractC0403w.f6140b;
            }
        } else {
            if (iA <= 0) {
                throw C0405y.e();
            }
            if (iA == 0) {
                throw C0405y.d();
            }
            bArrCopyOfRange = AbstractC0403w.f6140b;
        }
        C0388g c0388g = C0388g.f6072f;
        return new C0388g(bArrCopyOfRange);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final double h() {
        return Double.longBitsToDouble(z());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int i() {
        return A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int j() {
        return y();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final long k() {
        return z();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final float l() {
        return Float.intBitsToFloat(y());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int m() {
        return A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final long n() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int o() {
        return y();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final long p() {
        return z();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int q() {
        int iA = A();
        return (-(iA & 1)) ^ (iA >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final long r() {
        long jB = B();
        return (-(jB & 1)) ^ (jB >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final String s() throws C0405y {
        int iA = A();
        if (iA > 0) {
            int i4 = this.f6079d;
            int i5 = this.f6081f;
            if (iA <= i4 - i5) {
                String str = new String(this.f6078c, i5, iA, AbstractC0403w.f6139a);
                this.f6081f += iA;
                return str;
            }
        }
        if (iA == 0) {
            return "";
        }
        if (iA < 0) {
            throw C0405y.d();
        }
        throw C0405y.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final String t() throws C0405y {
        int iA = A();
        if (iA > 0) {
            int i4 = this.f6079d;
            int i5 = this.f6081f;
            if (iA <= i4 - i5) {
                String strA = u0.f6138a.a(this.f6078c, i5, iA);
                this.f6081f += iA;
                return strA;
            }
        }
        if (iA == 0) {
            return "";
        }
        if (iA <= 0) {
            throw C0405y.d();
        }
        throw C0405y.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int u() throws C0405y {
        if (c()) {
            this.f6083h = 0;
            return 0;
        }
        int iA = A();
        this.f6083h = iA;
        if ((iA >>> 3) != 0) {
            return iA;
        }
        throw new C0405y("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final int v() {
        return A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final long w() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0391j
    public final boolean x(int i4) throws C0405y {
        int iU;
        int i5 = i4 & 7;
        int i6 = 0;
        if (i5 == 0) {
            int i7 = this.f6079d - this.f6081f;
            byte[] bArr = this.f6078c;
            if (i7 >= 10) {
                while (i6 < 10) {
                    int i8 = this.f6081f;
                    this.f6081f = i8 + 1;
                    if (bArr[i8] < 0) {
                        i6++;
                    }
                }
                throw C0405y.c();
            }
            while (i6 < 10) {
                int i9 = this.f6081f;
                if (i9 == this.f6079d) {
                    throw C0405y.e();
                }
                this.f6081f = i9 + 1;
                if (bArr[i9] < 0) {
                    i6++;
                }
            }
            throw C0405y.c();
            return true;
        }
        if (i5 == 1) {
            E(8);
            return true;
        }
        if (i5 == 2) {
            E(A());
            return true;
        }
        if (i5 != 3) {
            if (i5 == 4) {
                return false;
            }
            if (i5 != 5) {
                throw C0405y.b();
            }
            E(4);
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

    public final int y() throws C0405y {
        int i4 = this.f6081f;
        if (this.f6079d - i4 < 4) {
            throw C0405y.e();
        }
        this.f6081f = i4 + 4;
        byte[] bArr = this.f6078c;
        return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
    }

    public final long z() throws C0405y {
        int i4 = this.f6081f;
        if (this.f6079d - i4 < 8) {
            throw C0405y.e();
        }
        this.f6081f = i4 + 8;
        byte[] bArr = this.f6078c;
        return ((((long) bArr[i4 + 7]) & 255) << 56) | (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
    }
}
