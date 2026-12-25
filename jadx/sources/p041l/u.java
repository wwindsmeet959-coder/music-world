package p041l;

import E2.l;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f8789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f8790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f8791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8794f;

    public final int a(int i4) {
        int i5 = this.f8792d;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8789a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j4 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j5 = j4 & ((~j4) << 7) & (-9187201950435737472L);
            if (j5 != 0) {
                return (i6 + (Long.numberOfTrailingZeros(j5) >> 3)) & i5;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
    }

    public final Object b(long j4) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j4) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this.f8792d;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.f8789a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j5 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j6 = (((long) i5) * 72340172838076673L) ^ j5;
            for (long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L); j7 != 0; j7 &= j7 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j7) >> 3) + i7) & i6;
                if (this.f8790b[iNumberOfTrailingZeros] == j4) {
                    break loop0;
                }
            }
            if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f8791c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final void c(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, G.e(i4)) : 0;
        this.f8792d = iMax;
        if (iMax == 0) {
            jArr = G.f8722a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.G(jArr);
        }
        this.f8789a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8794f = G.c(this.f8792d) - this.f8793e;
        this.f8790b = new long[iMax];
        this.f8791c = new Object[iMax];
    }

    public final void d(long j4, y yVar) {
        long j5;
        int i4;
        int iNumberOfTrailingZeros;
        int i5;
        byte b4 = -862048943;
        int iHashCode = Long.hashCode(j4) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.f8792d;
        int i10 = i7 & i9;
        int i11 = 0;
        loop0: while (true) {
            long[] jArr = this.f8789a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            long j6 = ((jArr[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr[i12] >>> i13);
            long j7 = i8;
            int i14 = i11;
            long j8 = j6 ^ (j7 * 72340172838076673L);
            for (long j9 = (~j8) & (j8 - 72340172838076673L) & (-9187201950435737472L); j9 != 0; j9 &= j9 - 1) {
                iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j9) >> 3)) & i9;
                if (this.f8790b[iNumberOfTrailingZeros] == j4) {
                    break loop0;
                }
            }
            int i15 = 8;
            if ((((~j6) << 6) & j6 & (-9187201950435737472L)) != 0) {
                int iA = a(i7);
                long j10 = 128;
                long j11 = 255;
                if (this.f8794f != 0 || ((this.f8789a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                    j5 = j7;
                    i4 = 0;
                } else {
                    int i16 = this.f8792d;
                    if (i16 > 8) {
                        i5 = i7;
                        if (Long.compareUnsigned(((long) this.f8793e) * 32, ((long) i16) * 25) <= 0) {
                            long[] jArr2 = this.f8789a;
                            int i17 = this.f8792d;
                            long[] jArr3 = this.f8790b;
                            Object[] objArr = this.f8791c;
                            G.a(jArr2, i17);
                            int iB = -1;
                            int i18 = 0;
                            while (i18 != i17) {
                                int i19 = i18 >> 3;
                                int i20 = (i18 & 7) << 3;
                                long j12 = (jArr2[i19] >> i20) & 255;
                                if (j12 == j10) {
                                    int i21 = i18;
                                    i18++;
                                    iB = i21;
                                } else if (j12 != 254) {
                                    i18++;
                                } else {
                                    int iHashCode2 = Long.hashCode(jArr3[i18]) * (-862048943);
                                    int i22 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i23 = i22 >>> 7;
                                    int iA2 = a(i23);
                                    int i24 = i23 & i17;
                                    if (((iA2 - i24) & i17) / 8 == ((i18 - i24) & i17) / i15) {
                                        jArr2[i19] = (((long) (i22 & 127)) << i20) | (jArr2[i19] & (~(255 << i20)));
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i18++;
                                        j10 = 128;
                                    } else {
                                        int i25 = iB;
                                        int i26 = iA2 >> 3;
                                        long j13 = jArr2[i26];
                                        int i27 = (iA2 & 7) << 3;
                                        if (((j13 >> i27) & 255) == 128) {
                                            jArr2[i26] = (j13 & (~(255 << i27))) | (((long) (i22 & 127)) << i27);
                                            jArr2[i19] = (jArr2[i19] & (~(255 << i20))) | (128 << i20);
                                            jArr3[iA2] = jArr3[i18];
                                            jArr3[i18] = 0;
                                            objArr[iA2] = objArr[i18];
                                            objArr[i18] = null;
                                            iB = i18;
                                        } else {
                                            int i28 = i18;
                                            jArr2[i26] = (((long) (i22 & 127)) << i27) | (j13 & (~(255 << i27)));
                                            iB = i25 == -1 ? G.b(jArr2, i28 + 1, i17) : i25;
                                            jArr3[iB] = jArr3[iA2];
                                            jArr3[iA2] = jArr3[i28];
                                            jArr3[i28] = jArr3[iB];
                                            objArr[iB] = objArr[iA2];
                                            objArr[iA2] = objArr[i28];
                                            objArr[i28] = objArr[iB];
                                            i18 = i28 - 1;
                                        }
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i18++;
                                        j10 = 128;
                                        i15 = 8;
                                    }
                                }
                            }
                            i4 = 0;
                            this.f8794f = G.c(this.f8792d) - this.f8793e;
                        }
                        j5 = j7;
                        iA = a(i5);
                    } else {
                        i5 = i7;
                    }
                    i4 = 0;
                    int iD = G.d(this.f8792d);
                    long[] jArr4 = this.f8789a;
                    long[] jArr5 = this.f8790b;
                    Object[] objArr2 = this.f8791c;
                    int i29 = this.f8792d;
                    c(iD);
                    long[] jArr6 = this.f8789a;
                    long[] jArr7 = this.f8790b;
                    Object[] objArr3 = this.f8791c;
                    int i30 = this.f8792d;
                    int i31 = 0;
                    while (i31 < i29) {
                        if (((jArr4[i31 >> 3] >> ((i31 & 7) << 3)) & j11) < 128) {
                            long j14 = jArr5[i31];
                            int iHashCode3 = Long.hashCode(j14) * (-862048943);
                            int i32 = iHashCode3 ^ (iHashCode3 << 16);
                            int iA3 = a(i32 >>> 7);
                            int i33 = iA3 >> 3;
                            int i34 = (iA3 & 7) << 3;
                            long j15 = (((long) (i32 & 127)) << i34) | (jArr6[i33] & (~(255 << i34)));
                            jArr6[i33] = j15;
                            jArr6[(((iA3 - 7) & i30) + (i30 & 7)) >> 3] = j15;
                            jArr7[iA3] = j14;
                            objArr3[iA3] = objArr2[i31];
                        }
                        i31++;
                        jArr4 = jArr4;
                        jArr5 = jArr5;
                        j7 = j7;
                        j11 = 255;
                    }
                    j5 = j7;
                    iA = a(i5);
                }
                iNumberOfTrailingZeros = iA;
                this.f8793e++;
                int i35 = this.f8794f;
                long[] jArr8 = this.f8789a;
                int i36 = iNumberOfTrailingZeros >> 3;
                long j16 = jArr8[i36];
                int i37 = (iNumberOfTrailingZeros & 7) << 3;
                this.f8794f = i35 - (((j16 >> i37) & 255) != 128 ? i4 : 1);
                int i38 = this.f8792d;
                long j17 = (j16 & (~(255 << i37))) | (j5 << i37);
                jArr8[i36] = j17;
                jArr8[(((iNumberOfTrailingZeros - 7) & i38) + (i38 & 7)) >> 3] = j17;
                break;
            }
            i11 = i14 + 8;
            i10 = (i10 + i11) & i9;
            i7 = i7;
            b4 = b4;
        }
        this.f8790b[iNumberOfTrailingZeros] = j4;
        this.f8791c[iNumberOfTrailingZeros] = yVar;
    }

    public final boolean equals(Object obj) {
        long[] jArr;
        int i4;
        Object[] objArr;
        long[] jArr2;
        int i5;
        int i6;
        long[] jArr3;
        Object[] objArr2;
        long[] jArr4;
        int i7;
        int i8;
        long j4;
        int i9;
        int iNumberOfTrailingZeros;
        if (obj == this) {
            return true;
        }
        int i10 = 0;
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (uVar.f8793e != this.f8793e) {
            return false;
        }
        long[] jArr5 = this.f8790b;
        Object[] objArr3 = this.f8791c;
        long[] jArr6 = this.f8789a;
        int length = jArr6.length - 2;
        if (length < 0) {
            return true;
        }
        int i11 = 0;
        while (true) {
            long j5 = jArr6[i11];
            int i12 = 7;
            long j6 = -9187201950435737472L;
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8;
                int i14 = 8 - ((~(i11 - length)) >>> 31);
                while (i10 < i14) {
                    if ((j5 & 255) < 128) {
                        int i15 = (i11 << 3) + i10;
                        long j7 = jArr5[i15];
                        Object obj2 = objArr3[i15];
                        if (obj2 != null) {
                            jArr3 = jArr5;
                            objArr2 = objArr3;
                            jArr4 = jArr6;
                            i7 = length;
                            i8 = i11;
                            j4 = -9187201950435737472L;
                            if (!obj2.equals(uVar.b(j7))) {
                                return false;
                            }
                        } else {
                            if (uVar.b(j7) != null) {
                                return false;
                            }
                            int iHashCode = Long.hashCode(j7) * (-862048943);
                            int i16 = iHashCode ^ (iHashCode << 16);
                            int i17 = i16 & 127;
                            int i18 = uVar.f8792d;
                            int i19 = (i16 >>> i12) & i18;
                            int i20 = 0;
                            while (true) {
                                long[] jArr7 = uVar.f8789a;
                                int i21 = i19 >> 3;
                                jArr3 = jArr5;
                                int i22 = (i19 & 7) << 3;
                                long j8 = jArr7[i21] >>> i22;
                                long j9 = jArr7[i21 + 1] << (64 - i22);
                                objArr2 = objArr3;
                                jArr4 = jArr6;
                                long j10 = j8 | (j9 & ((-i22) >> 63));
                                i7 = length;
                                i8 = i11;
                                long j11 = (((long) i17) * 72340172838076673L) ^ j10;
                                long j12 = (j11 - 72340172838076673L) & (~j11) & (-9187201950435737472L);
                                while (j12 != 0) {
                                    iNumberOfTrailingZeros = (i19 + (Long.numberOfTrailingZeros(j12) >> 3)) & i18;
                                    int i23 = i17;
                                    if (uVar.f8790b[iNumberOfTrailingZeros] == j7) {
                                        j4 = -9187201950435737472L;
                                        break;
                                    }
                                    j12 &= j12 - 1;
                                    i17 = i23;
                                }
                                int i24 = i17;
                                j4 = -9187201950435737472L;
                                if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i20 += 8;
                                i19 = (i19 + i20) & i18;
                                length = i7;
                                objArr3 = objArr2;
                                i11 = i8;
                                jArr5 = jArr3;
                                jArr6 = jArr4;
                                i17 = i24;
                            }
                            if (!(iNumberOfTrailingZeros >= 0)) {
                                return false;
                            }
                        }
                        i9 = 8;
                    } else {
                        jArr3 = jArr5;
                        objArr2 = objArr3;
                        jArr4 = jArr6;
                        i7 = length;
                        i8 = i11;
                        j4 = j6;
                        i9 = i13;
                    }
                    j5 >>= i9;
                    i10++;
                    i13 = i9;
                    j6 = j4;
                    objArr3 = objArr2;
                    i11 = i8;
                    jArr6 = jArr4;
                    i12 = 7;
                    length = i7;
                    jArr5 = jArr3;
                }
                jArr = jArr5;
                objArr = objArr3;
                jArr2 = jArr6;
                i5 = length;
                int i25 = i11;
                i4 = 0;
                if (i14 != i13) {
                    return true;
                }
                i6 = i25;
            } else {
                jArr = jArr5;
                i4 = i10;
                objArr = objArr3;
                jArr2 = jArr6;
                i5 = length;
                i6 = i11;
            }
            if (i6 == i5) {
                return true;
            }
            i11 = i6 + 1;
            i10 = i4;
            length = i5;
            objArr3 = objArr;
            jArr5 = jArr;
            jArr6 = jArr2;
        }
    }

    public final int hashCode() {
        long[] jArr = this.f8790b;
        Object[] objArr = this.f8791c;
        long[] jArr2 = this.f8789a;
        int length = jArr2.length - 2;
        int i4 = 0;
        if (length >= 0) {
            int i5 = 0;
            int iHashCode = 0;
            while (true) {
                long j4 = jArr2[i5];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j4) < 128) {
                            int i8 = (i5 << 3) + i7;
                            long j5 = jArr[i8];
                            Object obj = objArr[i8];
                            iHashCode += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(j5);
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        return iHashCode;
                    }
                }
                if (i5 != length) {
                    i5++;
                } else {
                    i4 = iHashCode;
                }
            }
        }
        return i4;
    }

    public final String toString() {
        int i4;
        int i5;
        if (this.f8793e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.f8790b;
        Object[] objArr = this.f8791c;
        long[] jArr2 = this.f8789a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i6 = 0;
            int i7 = 0;
            while (true) {
                long j4 = jArr2[i6];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((255 & j4) < 128) {
                            int i10 = (i6 << 3) + i9;
                            i5 = i6;
                            long j5 = jArr[i10];
                            Object obj = objArr[i10];
                            sb.append(j5);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i7++;
                            if (i7 < this.f8793e) {
                                sb.append(", ");
                            }
                        } else {
                            i5 = i6;
                        }
                        j4 >>= 8;
                        i9++;
                        i6 = i5;
                    }
                    int i11 = i6;
                    if (i8 != 8) {
                        break;
                    }
                    i4 = i11;
                } else {
                    i4 = i6;
                }
                if (i4 == length) {
                    break;
                }
                i6 = i4 + 1;
            }
        }
        sb.append('}');
        String string = sb.toString();
        l.d("s.append('}').toString()", string);
        return string;
    }
}
