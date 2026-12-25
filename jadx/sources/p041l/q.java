package p041l;

import B.j;
import E2.l;
import java.util.NoSuchElementException;
import p067r2.k;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f8770a = G.f8722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f8771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f8772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8775f;

    public q() {
        int[] iArr = l.f8755a;
        this.f8771b = iArr;
        this.f8772c = iArr;
        e(G.f(6));
    }

    public final void a() {
        this.f8774e = 0;
        long[] jArr = this.f8770a;
        if (jArr != G.f8722a) {
            k.G(jArr);
            long[] jArr2 = this.f8770a;
            int i4 = this.f8773d;
            int i5 = i4 >> 3;
            long j4 = 255 << ((i4 & 7) << 3);
            jArr2[i5] = (jArr2[i5] & (~j4)) | j4;
        }
        this.f8775f = G.c(this.f8773d) - this.f8774e;
    }

    public final int b(int i4) {
        int i5 = this.f8773d;
        int i6 = i4 & i5;
        int i7 = 0;
        while (true) {
            long[] jArr = this.f8770a;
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

    public final int c(int i4) {
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 & 127;
        int i7 = this.f8773d;
        int i8 = (i5 >>> 7) & i7;
        int i9 = 0;
        while (true) {
            long[] jArr = this.f8770a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = (((long) i6) * 72340172838076673L) ^ j4;
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i8) & i7;
                if (this.f8771b[iNumberOfTrailingZeros] == i4) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
        }
    }

    public final int d(int i4) {
        int iC = c(i4);
        if (iC >= 0) {
            return this.f8772c[iC];
        }
        throw new NoSuchElementException(j.g(i4, "Cannot find value for key "));
    }

    public final void e(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, G.e(i4)) : 0;
        this.f8773d = iMax;
        if (iMax == 0) {
            jArr = G.f8722a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.G(jArr);
        }
        this.f8770a = jArr;
        int i5 = iMax >> 3;
        long j4 = 255 << ((iMax & 7) << 3);
        jArr[i5] = (jArr[i5] & (~j4)) | j4;
        this.f8775f = G.c(this.f8773d) - this.f8774e;
        this.f8771b = new int[iMax];
        this.f8772c = new int[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e A[LOOP:0: B:14:0x0023->B:26:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (qVar.f8774e != this.f8774e) {
            return false;
        }
        int[] iArr = this.f8771b;
        int[] iArr2 = this.f8772c;
        long[] jArr = this.f8770a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j4) < 128) {
                            int i7 = (i4 << 3) + i6;
                            if (iArr2[i7] != qVar.d(iArr[i7])) {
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

    public final void f(int i4, int i5) {
        long j4;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        q qVar = this;
        int i9 = -862048943;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 >>> 7;
        int i12 = i10 & 127;
        int i13 = qVar.f8773d;
        int i14 = i11 & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = qVar.f8770a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            int i18 = i15;
            long j5 = (((-i17) >> 63) & (jArr[i16 + 1] << (64 - i17))) | (jArr[i16] >>> i17);
            long j6 = i12;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            for (long j8 = (j7 - 72340172838076673L) & (~j7) & (-9187201950435737472L); j8 != 0; j8 &= j8 - 1) {
                int iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j8) >> 3)) & i13;
                if (qVar.f8771b[iNumberOfTrailingZeros] == i4) {
                    qVar = qVar;
                    i7 = iNumberOfTrailingZeros;
                    break loop0;
                }
            }
            if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                int iB = qVar.b(i11);
                long j9 = 128;
                long j10 = 255;
                if (qVar.f8775f != 0 || ((qVar.f8770a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                    qVar = qVar;
                    j4 = j6;
                    i6 = 0;
                } else {
                    int i19 = qVar.f8773d;
                    if (i19 > 8) {
                        j4 = j6;
                        if (Long.compareUnsigned(((long) qVar.f8774e) * 32, ((long) i19) * 25) <= 0) {
                            long[] jArr2 = qVar.f8770a;
                            int i20 = qVar.f8773d;
                            int[] iArr2 = qVar.f8771b;
                            int[] iArr3 = qVar.f8772c;
                            G.a(jArr2, i20);
                            int i21 = -1;
                            int i22 = 0;
                            while (i22 != i20) {
                                int i23 = i22 >> 3;
                                int i24 = (i22 & 7) << 3;
                                long j11 = (jArr2[i23] >> i24) & 255;
                                if (j11 == j9) {
                                    int i25 = i22;
                                    i22++;
                                    i21 = i25;
                                } else if (j11 != 254) {
                                    i22++;
                                } else {
                                    int iHashCode2 = Integer.hashCode(iArr2[i22]) * i9;
                                    int i26 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i27 = i26 >>> 7;
                                    int iB2 = qVar.b(i27);
                                    int i28 = i27 & i20;
                                    if (((iB2 - i28) & i20) / 8 == ((i22 - i28) & i20) / 8) {
                                        jArr2[i23] = (jArr2[i23] & (~(255 << i24))) | (((long) (i26 & 127)) << i24);
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i22++;
                                        i21 = i21;
                                        i9 = -862048943;
                                    } else {
                                        int i29 = i21;
                                        int i30 = i22;
                                        int i31 = iB2 >> 3;
                                        long j12 = jArr2[i31];
                                        int i32 = (iB2 & 7) << 3;
                                        if (((j12 >> i32) & 255) == 128) {
                                            jArr2[i31] = (j12 & (~(255 << i32))) | (((long) (i26 & 127)) << i32);
                                            jArr2[i23] = (jArr2[i23] & (~(255 << i24))) | (128 << i24);
                                            iArr2[iB2] = iArr2[i30];
                                            iArr2[i30] = 0;
                                            iArr3[iB2] = iArr3[i30];
                                            iArr3[i30] = 0;
                                            i8 = i30;
                                            iArr = iArr3;
                                        } else {
                                            iArr = iArr3;
                                            jArr2[i31] = (((long) (i26 & 127)) << i32) | (j12 & (~(255 << i32)));
                                            int iB3 = i29 == -1 ? G.b(jArr2, i30 + 1, i20) : i29;
                                            iArr2[iB3] = iArr2[iB2];
                                            iArr2[iB2] = iArr2[i30];
                                            iArr2[i30] = iArr2[iB3];
                                            iArr[iB3] = iArr[iB2];
                                            iArr[iB2] = iArr[i30];
                                            iArr[i30] = iArr[iB3];
                                            i8 = i30 - 1;
                                            i30 = iB3;
                                        }
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i22 = i8 + 1;
                                        i9 = -862048943;
                                        qVar = this;
                                        i21 = i30;
                                        iArr3 = iArr;
                                    }
                                    j9 = 128;
                                }
                            }
                            qVar = qVar;
                            i6 = 0;
                            qVar.f8775f = G.c(qVar.f8773d) - qVar.f8774e;
                        }
                        iB = qVar.b(i11);
                    } else {
                        j4 = j6;
                    }
                    i6 = 0;
                    int iD = G.d(qVar.f8773d);
                    long[] jArr3 = qVar.f8770a;
                    int[] iArr4 = qVar.f8771b;
                    int[] iArr5 = qVar.f8772c;
                    int i33 = qVar.f8773d;
                    qVar.e(iD);
                    long[] jArr4 = qVar.f8770a;
                    int[] iArr6 = qVar.f8771b;
                    int[] iArr7 = qVar.f8772c;
                    int i34 = qVar.f8773d;
                    int i35 = 0;
                    while (i35 < i33) {
                        if (((jArr3[i35 >> 3] >> ((i35 & 7) << 3)) & j10) < 128) {
                            int i36 = iArr4[i35];
                            int iHashCode3 = Integer.hashCode(i36) * (-862048943);
                            int i37 = iHashCode3 ^ (iHashCode3 << 16);
                            int iB4 = qVar.b(i37 >>> 7);
                            long j13 = i37 & 127;
                            int i38 = iB4 >> 3;
                            int i39 = (iB4 & 7) << 3;
                            long j14 = (jArr4[i38] & (~(255 << i39))) | (j13 << i39);
                            jArr4[i38] = j14;
                            jArr4[(((iB4 - 7) & i34) + (i34 & 7)) >> 3] = j14;
                            iArr6[iB4] = i36;
                            iArr7[iB4] = iArr5[i35];
                        }
                        i35++;
                        jArr3 = jArr3;
                        iArr4 = iArr4;
                        j10 = 255;
                    }
                    iB = qVar.b(i11);
                }
                qVar.f8774e++;
                int i40 = qVar.f8775f;
                long[] jArr5 = qVar.f8770a;
                int i41 = iB >> 3;
                long j15 = jArr5[i41];
                int i42 = (iB & 7) << 3;
                qVar.f8775f = i40 - (((j15 >> i42) & 255) != 128 ? i6 : 1);
                int i43 = qVar.f8773d;
                long j16 = (j15 & (~(255 << i42))) | (j4 << i42);
                jArr5[i41] = j16;
                jArr5[(((iB - 7) & i43) + (i43 & 7)) >> 3] = j16;
                i7 = ~iB;
                break;
            }
            i15 = i18 + 8;
            i14 = (i14 + i15) & i13;
            qVar = qVar;
        }
        if (i7 < 0) {
            i7 = ~i7;
        }
        qVar.f8771b[i7] = i4;
        qVar.f8772c[i7] = i5;
    }

    public final int hashCode() {
        int[] iArr = this.f8771b;
        int[] iArr2 = this.f8772c;
        long[] jArr = this.f8770a;
        int length = jArr.length - 2;
        int i4 = 0;
        if (length >= 0) {
            int i5 = 0;
            int iHashCode = 0;
            while (true) {
                long j4 = jArr[i5];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j4) < 128) {
                            int i8 = (i5 << 3) + i7;
                            int i9 = iArr[i8];
                            iHashCode += Integer.hashCode(iArr2[i8]) ^ Integer.hashCode(i9);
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

    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[DONT_INVERT, PHI: r8
      0x0066: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:19:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0068 A[LOOP:0: B:9:0x001e->B:21:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[EDGE_INSN: B:25:0x006b->B:22:0x006b BREAK  A[LOOP:0: B:9:0x001e->B:21:0x0068], SYNTHETIC] */
    public final String toString() {
        if (this.f8774e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.f8771b;
        int[] iArr2 = this.f8772c;
        long[] jArr = this.f8770a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                long j4 = jArr[i4];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i6 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j4) < 128) {
                            int i8 = (i4 << 3) + i7;
                            int i9 = iArr[i8];
                            int i10 = iArr2[i8];
                            sb.append(i9);
                            sb.append("=");
                            sb.append(i10);
                            i5++;
                            if (i5 < this.f8774e) {
                                sb.append(", ");
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    }
                    if (i4 != length) {
                        break;
                    }
                    i4++;
                }
            }
        }
        sb.append('}');
        String string = sb.toString();
        l.d("s.append('}').toString()", string);
        return string;
    }
}
