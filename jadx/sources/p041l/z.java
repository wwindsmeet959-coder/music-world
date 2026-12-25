package p041l;

import E2.l;
import java.util.NoSuchElementException;
import p045m.a;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f8814a = G.f8722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f8815b = a.f8928c;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f8816c = m.f8756a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8819f;

    public z(int i4) {
        if (i4 >= 0) {
            d(G.f(i4));
        } else {
            a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final int a(int i4) {
        int i5 = this.f8817d;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8814a;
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

    public final int b(Object obj) {
        int i4 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8817d;
        int i8 = i5 >>> 7;
        while (true) {
            int i9 = i8 & i7;
            long[] jArr = this.f8814a;
            int i10 = i9 >> 3;
            int i11 = (i9 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i9) & i7;
                if (l.a(this.f8815b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i4 += 8;
            i8 = i9 + i4;
        }
    }

    public final long c(Object obj) {
        int iB = b(obj);
        if (iB >= 0) {
            return this.f8816c[iB];
        }
        throw new NoSuchElementException("There is no key " + obj + " in the map");
    }

    public final void d(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, G.e(i4)) : 0;
        this.f8817d = iMax;
        if (iMax == 0) {
            jArr = G.f8722a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.G(jArr);
        }
        this.f8814a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8819f = G.c(this.f8817d) - this.f8818e;
        this.f8815b = new Object[iMax];
        this.f8816c = new long[iMax];
    }

    public final void e(long j4, Object obj) {
        long j5;
        int i4;
        int i5;
        long[] jArr;
        int i6;
        z zVar = this;
        int i7 = -862048943;
        int iHashCode = obj.hashCode() * (-862048943);
        int i8 = iHashCode ^ (iHashCode << 16);
        int i9 = i8 >>> 7;
        int i10 = i8 & 127;
        int i11 = zVar.f8817d;
        int i12 = i9 & i11;
        int i13 = 0;
        loop0: while (true) {
            long[] jArr2 = zVar.f8814a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            int i16 = i13;
            long j6 = (((-i15) >> 63) & (jArr2[i14 + 1] << (64 - i15))) | (jArr2[i14] >>> i15);
            long j7 = i10;
            long j8 = j6 ^ (j7 * 72340172838076673L);
            for (long j9 = (j8 - 72340172838076673L) & (~j8) & (-9187201950435737472L); j9 != 0; j9 &= j9 - 1) {
                int iNumberOfTrailingZeros = (i12 + (Long.numberOfTrailingZeros(j9) >> 3)) & i11;
                if (l.a(zVar.f8815b[iNumberOfTrailingZeros], obj)) {
                    zVar = zVar;
                    i5 = iNumberOfTrailingZeros;
                    break loop0;
                }
            }
            if ((j6 & ((~j6) << 6) & (-9187201950435737472L)) != 0) {
                int iA = zVar.a(i9);
                long j10 = 128;
                long j11 = 255;
                if (zVar.f8819f != 0 || ((zVar.f8814a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                    zVar = zVar;
                    j5 = j7;
                    i4 = 0;
                } else {
                    int i17 = zVar.f8817d;
                    if (i17 > 8) {
                        j5 = j7;
                        if (Long.compareUnsigned(((long) zVar.f8818e) * 32, ((long) i17) * 25) <= 0) {
                            long[] jArr3 = zVar.f8814a;
                            int i18 = zVar.f8817d;
                            Object[] objArr = zVar.f8815b;
                            long[] jArr4 = zVar.f8816c;
                            G.a(jArr3, i18);
                            int i19 = -1;
                            int i20 = 0;
                            while (i20 != i18) {
                                int i21 = i20 >> 3;
                                int i22 = (i20 & 7) << 3;
                                long j12 = (jArr3[i21] >> i22) & 255;
                                if (j12 == j10) {
                                    int i23 = i20;
                                    i20++;
                                    i19 = i23;
                                } else if (j12 != 254) {
                                    i20++;
                                } else {
                                    Object obj2 = objArr[i20];
                                    int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i7;
                                    int i24 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i25 = i24 >>> 7;
                                    int iA2 = zVar.a(i25);
                                    int i26 = i25 & i18;
                                    if (((iA2 - i26) & i18) / 8 == ((i20 - i26) & i18) / 8) {
                                        jArr3[i21] = (jArr3[i21] & (~(255 << i22))) | (((long) (i24 & 127)) << i22);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i20++;
                                        i19 = i19;
                                        i7 = -862048943;
                                    } else {
                                        int i27 = i19;
                                        int i28 = i20;
                                        int i29 = iA2 >> 3;
                                        long j13 = jArr3[i29];
                                        int i30 = (iA2 & 7) << 3;
                                        if (((j13 >> i30) & 255) == 128) {
                                            jArr3[i29] = (j13 & (~(255 << i30))) | (((long) (i24 & 127)) << i30);
                                            jArr3[i21] = (jArr3[i21] & (~(255 << i22))) | (128 << i22);
                                            objArr[iA2] = objArr[i28];
                                            objArr[i28] = null;
                                            jArr4[iA2] = jArr4[i28];
                                            jArr4[i28] = 0;
                                            i6 = i28;
                                            jArr = jArr4;
                                        } else {
                                            jArr = jArr4;
                                            jArr3[i29] = (((long) (i24 & 127)) << i30) | (j13 & (~(255 << i30)));
                                            int iB = i27 == -1 ? G.b(jArr3, i28 + 1, i18) : i27;
                                            objArr[iB] = objArr[iA2];
                                            objArr[iA2] = objArr[i28];
                                            objArr[i28] = objArr[iB];
                                            jArr[iB] = jArr[iA2];
                                            jArr[iA2] = jArr[i28];
                                            jArr[i28] = jArr[iB];
                                            i6 = i28 - 1;
                                            i28 = iB;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i20 = i6 + 1;
                                        i7 = -862048943;
                                        zVar = this;
                                        i19 = i28;
                                        jArr4 = jArr;
                                    }
                                    j10 = 128;
                                }
                            }
                            zVar = zVar;
                            i4 = 0;
                            zVar.f8819f = G.c(zVar.f8817d) - zVar.f8818e;
                        }
                        iA = zVar.a(i9);
                    } else {
                        j5 = j7;
                    }
                    i4 = 0;
                    int iD = G.d(zVar.f8817d);
                    long[] jArr5 = zVar.f8814a;
                    Object[] objArr2 = zVar.f8815b;
                    long[] jArr6 = zVar.f8816c;
                    int i31 = zVar.f8817d;
                    zVar.d(iD);
                    long[] jArr7 = zVar.f8814a;
                    Object[] objArr3 = zVar.f8815b;
                    long[] jArr8 = zVar.f8816c;
                    int i32 = zVar.f8817d;
                    int i33 = 0;
                    while (i33 < i31) {
                        if (((jArr5[i33 >> 3] >> ((i33 & 7) << 3)) & j11) < 128) {
                            Object obj3 = objArr2[i33];
                            int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * (-862048943);
                            int i34 = iHashCode3 ^ (iHashCode3 << 16);
                            int iA3 = zVar.a(i34 >>> 7);
                            long j14 = i34 & 127;
                            int i35 = iA3 >> 3;
                            int i36 = (iA3 & 7) << 3;
                            long j15 = (jArr7[i35] & (~(255 << i36))) | (j14 << i36);
                            jArr7[i35] = j15;
                            jArr7[(((iA3 - 7) & i32) + (i32 & 7)) >> 3] = j15;
                            objArr3[iA3] = obj3;
                            jArr8[iA3] = jArr6[i33];
                        }
                        i33++;
                        jArr5 = jArr5;
                        objArr2 = objArr2;
                        j11 = 255;
                    }
                    iA = zVar.a(i9);
                }
                zVar.f8818e++;
                int i37 = zVar.f8819f;
                long[] jArr9 = zVar.f8814a;
                int i38 = iA >> 3;
                long j16 = jArr9[i38];
                int i39 = (iA & 7) << 3;
                zVar.f8819f = i37 - (((j16 >> i39) & 255) != 128 ? i4 : 1);
                int i40 = zVar.f8817d;
                long j17 = (j16 & (~(255 << i39))) | (j5 << i39);
                jArr9[i38] = j17;
                jArr9[(((iA - 7) & i40) + (i40 & 7)) >> 3] = j17;
                i5 = ~iA;
                break;
            }
            i13 = i16 + 8;
            i12 = (i12 + i13) & i11;
            zVar = zVar;
        }
        if (i5 < 0) {
            i5 = ~i5;
        }
        zVar.f8815b[i5] = obj;
        zVar.f8816c[i5] = j4;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0060 A[LOOP:0: B:14:0x0023->B:26:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        if (zVar.f8818e != this.f8818e) {
            return false;
        }
        Object[] objArr = this.f8815b;
        long[] jArr = this.f8816c;
        long[] jArr2 = this.f8814a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr2[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            int i7 = (i4 << 3) + i6;
                            if (jArr[i7] != zVar.c(objArr[i7])) {
                                return false;
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i5 == 8) {
                        if (i4 != length) {
                            i4++;
                        }
                    }
                } else if (i4 != length) {
                    i4++;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        Object[] objArr = this.f8815b;
        long[] jArr = this.f8816c;
        long[] jArr2 = this.f8814a;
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
                            Object obj = objArr[i8];
                            iHashCode += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(jArr[i8]);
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
        if (this.f8818e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f8815b;
        long[] jArr = this.f8816c;
        long[] jArr2 = this.f8814a;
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
                            Object obj = objArr[i10];
                            i5 = i6;
                            long j5 = jArr[i10];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(j5);
                            i7++;
                            if (i7 < this.f8818e) {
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
